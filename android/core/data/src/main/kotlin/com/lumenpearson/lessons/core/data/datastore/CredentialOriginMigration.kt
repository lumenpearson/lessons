package com.lumenpearson.lessons.core.data.datastore

import androidx.datastore.core.DataMigration
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences

/** Disables credentials whose issuing server predates origin binding. */
internal class CredentialOriginMigration : DataMigration<Preferences> {
    override suspend fun shouldMigrate(currentData: Preferences): Boolean =
        runCatching { currentData.needsCredentialOrigins() }.getOrDefault(false)

    override suspend fun migrate(currentData: Preferences): Preferences =
        runCatching { currentData.toMutablePreferences().apply { disableUnboundCredentials() }.toPreferences() }
            .getOrDefault(currentData)

    override suspend fun cleanUp() = Unit
}

private fun Preferences.needsCredentialOrigins(): Boolean {
    val legacyClass = MembershipKeys.TOKEN in this && MembershipKeys.ISSUER !in this
    val listedClass = this[MembershipKeys.SESSIONS]?.let(::membershipListNeedsIssuer) == true
    val diary = DiaryKeys.TOKEN in this && DiaryKeys.ISSUER !in this
    return legacyClass || listedClass || diary
}

private fun MutablePreferences.disableUnboundCredentials() {
    val legacyClass = MembershipKeys.TOKEN in this && MembershipKeys.ISSUER !in this
    val listedClass = this[MembershipKeys.SESSIONS]?.let(::membershipListNeedsIssuer) == true
    if (legacyClass || listedClass) {
        // No historical value can establish whether settings still names the
        // issuing server, so carrying these tokens forward would preserve the
        // vulnerable state after an address change made before this upgrade.
        this[PreferenceKeys.KEY_ONBOARDING_DONE] = true
        clearMemberships()
        removeKeysStartingWith { name ->
            name.startsWith(PreferenceKeys.ROLE_PREFIX) ||
                name.startsWith(PreferenceKeys.BUNDLE_TAG_PREFIX) ||
                name.startsWith(PreferenceKeys.V2_BUNDLE_TAG_PREFIX)
        }
        remove(PreferenceKeys.KEY_SCHEDULE_FINGERPRINT)
    }
    if (DiaryKeys.TOKEN in this && DiaryKeys.ISSUER !in this) {
        // Keep the target and login so the user can authenticate to the same
        // diary again without trusting the unbound bearer.
        dropDiaryToken()
    }
}
