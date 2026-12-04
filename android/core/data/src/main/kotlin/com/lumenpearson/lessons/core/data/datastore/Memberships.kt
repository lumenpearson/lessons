// One concern — how the memberships are written down — in small functions over the
// stored keys; splitting them by count would scatter one format across files.
@file:Suppress("TooManyFunctions")

package com.lumenpearson.lessons.core.data.datastore

import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.lumenpearson.lessons.core.data.repository.DiaryBinding
import com.lumenpearson.lessons.core.data.repository.DiaryProviderKey
import com.lumenpearson.lessons.core.data.repository.Session
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.decodeFromJsonElement
import kotlinx.serialization.json.jsonArray

/**
 * How the classes this device belongs to are written down.
 *
 * Split out of [LessonsPreferences] so it can be read and exercised without a
 * Context: every decision here is a pure function of the stored keys, and the
 * one that matters most cannot be reached through the public API at all. The
 * codec still has to read the old flat shape so migration can identify it and
 * preserve onboarding state; [CredentialOriginMigration] then disables its
 * unbound bearer because no old field can prove which server issued it.
 */

/**
 * One membership as it is written to disk.
 *
 * A storage type of its own rather than `@Serializable` on [Session]: the
 * public type is what the UI reads, and pinning a wire format onto it would
 * mean a rename in the UI layer silently orphaning every stored membership.
 * Every field has a default so a record written by a newer build, or one that
 * lost a key, still decodes instead of taking the whole list with it.
 */
@Serializable
private data class StoredSession(
    val classId: Long = 0L,
    val className: String = "",
    val school: String? = null,
    val token: String = "",
    /** Canonical server identity that issued [token]; absent only before migration. */
    val issuer: String? = null,
    /**
     * The class's diary binding, as a raw element decoded on its own
     * ([storedBinding]): a binding this build cannot read must cost the
     * binding, never the membership — and a typed field that failed would
     * take the whole record with it. Absent on every record written before
     * bindings, which read as unbound.
     */
    val diary: JsonElement? = null,
)

/** One class's diary binding as it is written down; see [StoredSession.diary]. */
@Serializable
private data class StoredBinding(
    val provider: String = "",
    val region: String? = null,
    val schoolId: Long? = null,
    val schoolName: String? = null,
)

private fun storedBinding(element: JsonElement?): DiaryBinding? {
    if (element == null || element is JsonNull) return null
    val stored = runCatching { membershipJson.decodeFromJsonElement<StoredBinding>(element) }
        .getOrNull()
        ?: return null
    // A provider a later build added reads as no binding rather than as the
    // wrong diary.
    val provider = DiaryProviderKey.fromWire(stored.provider) ?: return null
    return DiaryBinding(provider, stored.region, stored.schoolId, stored.schoolName)
}

private fun DiaryBinding.stored(): JsonElement = membershipJson.encodeToJsonElement(
    StoredBinding.serializer(),
    StoredBinding(provider.wire, region, schoolId, schoolName),
)

/**
 * Tolerant on the way in for the same reason the network's parser is: a list
 * written by a newer build must not be unreadable by an older one, because the
 * price of that is a phone that says it is in no class while holding the tokens
 * for three.
 */
private val membershipJson = Json {
    ignoreUnknownKeys = true
    // An explicit `null` in a non-null field becomes the declared default
    // rather than an exception, the same way the network's parser treats
    // one. Without it the per-record tolerance above only covers a record
    // that is missing a key, not one that carries a null.
    coerceInputValues = true
}

/**
 * Every membership, in the order they were joined — **with each token as it is
 * stored**, which since #201 is sealed. This is the view the writes work on, so
 * that re-joining one class rewrites nothing about the others' tokens; anything
 * that needs a bearer reads [openMemberships] instead.
 *
 * Decoded **one record at a time**, which is the whole point of the list being
 * an array of small objects. Decoding it as a list would make any single
 * damaged record — an explicit `null` where a newer build wrote one, a wrong
 * type, one flipped byte — throw, and the catch around it would report a phone
 * holding three valid tokens as being in no class at all. Worse than showing
 * the join screen: the next write is `memberships() + the new one`, so the
 * first thing the user does to recover overwrites the other two for good.
 *
 * @see MembershipKeys
 */
private fun Preferences.storedMemberships(): List<StoredSession> {
    val raw = this[MembershipKeys.SESSIONS] ?: return listOfNotNull(legacyStoredMembership())
    val array = runCatching { membershipJson.parseToJsonElement(raw).jsonArray }
        .getOrNull()
        ?: return emptyList()
    return array.mapNotNull { element ->
        val stored = runCatching { membershipJson.decodeFromJsonElement<StoredSession>(element) }
            .getOrNull()
            ?: return@mapNotNull null
        stored.takeIf { it.token.isNotBlank() }
    }
}

private fun Preferences.legacyStoredMembership(): StoredSession? = legacyMembership()?.let { legacy ->
    StoredSession(
        legacy.classId,
        legacy.className,
        legacy.school,
        legacy.token,
        this[MembershipKeys.ISSUER],
        legacy.diary?.stored(),
    )
}

private fun StoredSession.session() = Session(
    classId = classId,
    className = className,
    school = school,
    token = token,
    diary = storedBinding(diary),
)

/** Every membership without its storage-only issuing-server identity. */
internal fun Preferences.memberships(): List<Session> = storedMemberships().map(StoredSession::session)

/**
 * The membership being shown.
 *
 * Falls back to the first stored class when the active id names none of them,
 * which is the state a half-finished write or a hand-edited file can leave: the
 * phone is in classes, so it shows one, rather than claiming to be in none.
 */
internal fun Preferences.activeMembership(): Session? = activeAmong(memberships())

/** Which of [all] is on screen, by the rule [activeMembership] describes. */
private fun Preferences.activeAmong(all: List<Session>): Session? {
    val active = this[MembershipKeys.ACTIVE_CLASS_ID]
    return all.firstOrNull { it.classId == active } ?: all.firstOrNull()
}

/**
 * Every membership whose token this phone can open, with the token as the
 * bearer it is.
 *
 * One that will not open is left out, exactly as a record with no token is:
 * its key is gone — restored onto another phone, a wiped Keystore — and the
 * only cure is the join code, which is what a phone in no class is shown. It is
 * not deleted from the file here; the next write of the list, which that join
 * is, replaces it by class.
 */
internal fun Preferences.openMemberships(vault: TokenVault): List<Session> =
    storedMemberships().mapNotNull { stored ->
        vault.open(stored.token)?.let { stored.copy(token = it).session() }
    }

/**
 * [activeMembership] among the ones that open, so a class whose token is lost
 * is never the one on screen: the next class is, or none.
 */
internal fun Preferences.openActiveMembership(vault: TokenVault): Session? = activeAmong(openMemberships(vault))

/** The active membership only when [issuer] is the server that minted it. */
internal fun Preferences.openActiveMembership(vault: TokenVault, issuer: String?): Session? {
    if (issuer == null) return null
    val stored = activeStoredMembership() ?: return null
    if (stored.issuer != issuer) return null
    return vault.open(stored.token)?.let { stored.copy(token = it).session() }
}

private fun Preferences.activeStoredMembership(): StoredSession? {
    val all = storedMemberships()
    val active = this[MembershipKeys.ACTIVE_CLASS_ID]
    return all.firstOrNull { it.classId == active } ?: all.firstOrNull()
}

/**
 * The list [raw] with every token still stored bare sealed through [vault], or
 * `null` when there is nothing to seal — or nothing readable to seal it in.
 *
 * Record by record, on the JSON itself rather than through [memberships]: a
 * record this build cannot decode, or one carrying fields a newer build wrote,
 * is rewritten with its token sealed and everything else exactly as it was.
 * Decoding and re-encoding would drop what this build does not know, and the
 * migration that calls this runs on every install.
 */
internal fun sealedMembershipList(raw: String, vault: TokenVault): String? {
    val array = runCatching { membershipJson.parseToJsonElement(raw).jsonArray }.getOrNull() ?: return null
    var changed = false
    val sealed = array.map { element ->
        val record = element as? JsonObject ?: return@map element
        val token = (record["token"] as? JsonPrimitive)?.takeIf { it.isString }?.content
        if (token == null || !isBare(token)) return@map element
        val stored = vault.seal(token)
        if (stored == token) return@map element
        changed = true
        JsonObject(record + ("token" to JsonPrimitive(stored)))
    }
    return if (changed) JsonArray(sealed).toString() else null
}

/** Whether a pre-binding list still has a bearer with no issuing server. */
internal fun membershipListNeedsIssuer(raw: String): Boolean {
    val array = runCatching { membershipJson.parseToJsonElement(raw).jsonArray }.getOrNull() ?: return false
    return array.any { element ->
        val record = element as? JsonObject ?: return@any false
        val token = (record["token"] as? JsonPrimitive)?.takeIf { it.isString }?.content
        val issuer = (record["issuer"] as? JsonPrimitive)?.takeIf { it.isString }?.content
        !token.isNullOrBlank() && issuer.isNullOrBlank()
    }
}

/** Whether [raw] holds a record whose token is still stored bare; see [sealedMembershipList]. */
internal fun membershipListHoldsBareToken(raw: String): Boolean {
    val array = runCatching { membershipJson.parseToJsonElement(raw).jsonArray }.getOrNull() ?: return false
    return array.any { element ->
        val token = ((element as? JsonObject)?.get("token") as? JsonPrimitive)?.takeIf { it.isString }?.content
        token != null && isBare(token)
    }
}

/** A token written before #201: present, and not sealed. */
internal fun isBare(token: String?): Boolean = !token.isNullOrBlank() && !TokenVault.isSealed(token)

/**
 * The one membership the app used to hold, in four flat keys.
 *
 * Read only when the list is absent, which is exactly an install made before
 * the list existed. Production migration disables its unbound bearer before
 * this read; the fallback remains for format migration and damaged stores.
 */
internal fun Preferences.legacyMembership(): Session? {
    val token = this[MembershipKeys.TOKEN]?.takeIf { it.isNotBlank() } ?: return null
    return Session(
        classId = this[MembershipKeys.CLASS_ID] ?: 0L,
        className = this[MembershipKeys.CLASS_NAME].orEmpty(),
        school = this[MembershipKeys.SCHOOL],
        token = token,
    )
}

/**
 * Stores a membership and returns the list it belongs to.
 *
 * Re-joining a class already on this phone replaces its token **in place**
 * rather than appending: the join code is how a pupil recovers from a revoked
 * device, and doing that must not leave the same class listed twice, nor move
 * it to the bottom of a list the user has got used to.
 */
internal fun List<Session>.withMembership(joined: Session): List<Session> =
    if (any { it.classId == joined.classId }) {
        map { if (it.classId == joined.classId) joined else it }
    } else {
        this + joined
    }

/**
 * Writes the list and retires the four flat keys in the same transaction.
 *
 * They are removed rather than kept in step: two places holding the same token
 * is two places to forget, and [memberships] only reads them when the list is
 * absent — so the moment the list exists they are dead weight that could only
 * ever disagree with it.
 */
internal fun MutablePreferences.writeMemberships(value: List<Session>) {
    writeStoredMemberships(value.map {
        StoredSession(it.classId, it.className, it.school, it.token, diary = it.diary?.stored())
    })
}

/** Replaces or appends one membership while retaining every other issuer. */
internal fun MutablePreferences.putMembership(value: Session, issuer: String) {
    val joined = StoredSession(
        value.classId, value.className, value.school, value.token, issuer, value.diary?.stored(),
    )
    val current = storedMemberships()
    writeStoredMemberships(
        if (current.any { it.classId == joined.classId }) {
            current.map { if (it.classId == joined.classId) joined else it }
        } else {
            current + joined
        },
    )
}

/** Removes one membership without dropping the issuers of the survivors. */
internal fun MutablePreferences.removeMembership(classId: Long): List<Session> {
    val remaining = storedMemberships().filterNot { it.classId == classId }
    writeStoredMemberships(remaining)
    return remaining.map(StoredSession::session)
}

private fun MutablePreferences.writeStoredMemberships(value: List<StoredSession>) {
    this[MembershipKeys.SESSIONS] = membershipJson.encodeToString(
        value,
    )
    remove(MembershipKeys.TOKEN)
    remove(MembershipKeys.CLASS_ID)
    remove(MembershipKeys.CLASS_NAME)
    remove(MembershipKeys.SCHOOL)
    remove(MembershipKeys.ISSUER)
}

/** Forgets every membership, both the list and the keys it replaced. */
internal fun MutablePreferences.clearMemberships() {
    remove(MembershipKeys.SESSIONS)
    remove(MembershipKeys.ACTIVE_CLASS_ID)
    remove(MembershipKeys.TOKEN)
    remove(MembershipKeys.CLASS_ID)
    remove(MembershipKeys.CLASS_NAME)
    remove(MembershipKeys.SCHOOL)
    remove(MembershipKeys.ISSUER)
}

/** The keys the rest of this file is about. */
internal object MembershipKeys {

    /** Every membership, as a JSON array of `StoredSession`. */
    val SESSIONS = stringPreferencesKey("session_list")

    /** Which of them is on screen. Matched against the list, never trusted alone. */
    val ACTIVE_CLASS_ID = longPreferencesKey("session_active_class_id")

    // The one membership the app used to hold. Read only when SESSIONS is
    // absent — an install made before the list existed — and removed the first
    // time the list is written. Do not write these again.
    val TOKEN = stringPreferencesKey("session_token")
    val ISSUER = stringPreferencesKey("session_token_issuer")
    val CLASS_ID = longPreferencesKey("session_class_id")
    val CLASS_NAME = stringPreferencesKey("session_class_name")
    val SCHOOL = stringPreferencesKey("session_school")
}
