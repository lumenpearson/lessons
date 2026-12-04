package com.lumenpearson.lessons.core.data.github

import android.content.Context
import androidx.datastore.core.DataMigration
import androidx.datastore.core.DataStore
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.lumenpearson.lessons.core.data.datastore.TokenVault
import com.lumenpearson.lessons.core.data.repository.GithubAccount
import java.io.IOException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach

private val KEY_SEALED_TOKEN = stringPreferencesKey("sealed_token")
private val KEY_LEGACY_TOKEN = stringPreferencesKey("token")
private val KEY_LOGIN = stringPreferencesKey("login")
private val KEY_AVATAR = stringPreferencesKey("avatar")

/**
 * Its own file, not a corner of the main preferences. A token for somebody's
 * GitHub account has nothing to do with which class this phone is in: signing
 * out of the class must not sign them out of GitHub, and clearing the app's
 * settings must not hand the next user a token. Separate files make both
 * impossible by construction rather than by remembering to skip a key.
 */
private val Context.githubDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "github",
    // @see com.lumenpearson.lessons.core.data.datastore.lessonsDataStore - a
    // corrupt file would otherwise make signing in again impossible, which is
    // the one action that could have fixed it.
    corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() },
    // Move the token older or downgraded installs wrote as `token` behind the
    // Keystore before any account or API caller can observe the file.
    produceMigrations = { listOf(GithubTokenSealing(TokenVault.platform)) },
)

/** Typed access to the sealed GitHub token and the profile it belongs to. */
internal class GithubPreferences(
    private val dataStore: DataStore<Preferences>,
    private val vault: TokenVault,
    private val io: CoroutineDispatcher = Dispatchers.IO,
) {

    constructor(context: Context) : this(context.applicationContext.githubDataStore, TokenVault.platform)

    /**
     * Unreadable degrades to "signed out", which the user can fix from the
     * settings row; a crash on the way to the settings row they could not.
     */
    private val preferences: Flow<Preferences> = dataStore.data.catch { cause ->
        if (cause is IOException) emit(emptyPreferences()) else throw cause
    }

    /** Warm the vault off the collecting thread before a screen maps the account. */
    private val opened: Flow<Preferences> = preferences
        .onEach { it.sealedGithubToken()?.let(vault::open) }
        .flowOn(io)

    val account: Flow<GithubAccount?> = opened.map { it.toAccount() }.distinctUntilChanged()

    suspend fun token(): String? = opened.first().openedToken()

    /**
     * Seals before the edit, then writes all three values together.
     *
     * A Keystore failure clears any older account instead of persisting the new
     * bearer as plaintext. The caller reports that as a failed sign-in.
     */
    suspend fun write(token: String, account: GithubAccount): Boolean {
        val sealed = token.takeIf { it.isNotBlank() }?.let(vault::sealOrNull)
        dataStore.edit { prefs ->
            if (sealed == null) {
                prefs.clearGithubIdentity()
            } else {
                prefs[KEY_SEALED_TOKEN] = sealed
                prefs.remove(KEY_LEGACY_TOKEN)
                prefs[KEY_LOGIN] = account.login
                if (account.avatarUrl != null) prefs[KEY_AVATAR] = account.avatarUrl else prefs.remove(KEY_AVATAR)
            }
        }
        return sealed != null
    }

    suspend fun clear() {
        dataStore.edit { it.clearGithubIdentity() }
    }

    /**
     * Both halves or nothing: a token without a login would draw an empty row,
     * and [write] never stores one without the other anyway.
     */
    private fun Preferences.toAccount(): GithubAccount? {
        if (openedToken() == null) return null
        val login = this[KEY_LOGIN]?.takeIf { it.isNotBlank() } ?: return null
        return GithubAccount(login = login, avatarUrl = this[KEY_AVATAR]?.takeIf { it.isNotBlank() })
    }

    private fun Preferences.openedToken(): String? =
        sealedGithubToken()?.let(vault::open)?.takeIf { it.isNotBlank() }
}

/** Moves the unconditional plaintext key written by older installs to the sealed key. */
internal class GithubTokenSealing(private val vault: TokenVault) : DataMigration<Preferences> {

    override suspend fun shouldMigrate(currentData: Preferences): Boolean {
        val stored = currentData[KEY_SEALED_TOKEN]
        return currentData[KEY_LEGACY_TOKEN] != null || (stored != null && !stored.isGithubEnvelope())
    }

    override suspend fun migrate(currentData: Preferences): Preferences =
        currentData.toMutablePreferences().apply {
            val legacy = this[KEY_LEGACY_TOKEN]
            val sealed = if (legacy != null) {
                legacy.takeIf { it.isNotBlank() }?.let(vault::sealOrNull)
            } else {
                this[KEY_SEALED_TOKEN]?.takeIf { it.isGithubEnvelope() }
            }
            if (sealed == null) {
                clearGithubIdentity()
            } else {
                this[KEY_SEALED_TOKEN] = sealed
                remove(KEY_LEGACY_TOKEN)
            }
        }.toPreferences()

    override suspend fun cleanUp() = Unit
}

private fun MutablePreferences.clearGithubIdentity() {
    remove(KEY_SEALED_TOKEN)
    remove(KEY_LEGACY_TOKEN)
    remove(KEY_LOGIN)
    remove(KEY_AVATAR)
}

private fun Preferences.sealedGithubToken(): String? =
    this[KEY_SEALED_TOKEN]?.takeIf { it.isGithubEnvelope() }

private fun String.isGithubEnvelope(): Boolean = startsWith(TokenVault.SEALED_PREFIX)
