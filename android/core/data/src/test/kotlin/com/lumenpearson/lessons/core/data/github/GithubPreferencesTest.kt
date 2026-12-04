package com.lumenpearson.lessons.core.data.github

import androidx.datastore.preferences.core.mutablePreferencesOf
import androidx.datastore.preferences.core.stringPreferencesKey
import com.lumenpearson.lessons.core.data.datastore.BrokenCipher
import com.lumenpearson.lessons.core.data.datastore.MemoryKeys
import com.lumenpearson.lessons.core.data.datastore.MemoryStore
import com.lumenpearson.lessons.core.data.datastore.TokenVault
import com.lumenpearson.lessons.core.data.datastore.testVault
import com.lumenpearson.lessons.core.data.repository.GithubAccount
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** The GitHub bearer is usable only through the Keystore-backed sealed value. */
class GithubPreferencesTest {

    private val sealedToken = stringPreferencesKey("sealed_token")
    private val legacyToken = stringPreferencesKey("token")
    private val login = stringPreferencesKey("login")
    private val avatar = stringPreferencesKey("avatar")
    private val octocat = GithubAccount("octocat", "https://avatars.example/octocat")

    @Test
    fun `a new bearer is sealed at rest and opens for every reader`() = runBlocking {
        val keys = MemoryKeys()
        val store = MemoryStore()
        val bearer = "gho_token:including-an-alternate-separator"

        assertTrue(GithubPreferences(store, testVault(keys)).write(bearer, octocat))

        val stored = store.value[sealedToken]!!
        assertTrue(stored.startsWith(TokenVault.SEALED_PREFIX))
        assertFalse(store.value.asMap().values.joinToString().contains(bearer))
        assertNull(store.value[legacyToken])

        val nextProcess = GithubPreferences(store, testVault(keys))
        assertEquals(bearer, nextProcess.token())
        assertEquals(octocat, nextProcess.account.first())
    }

    @Test
    fun `a sealing failure leaves the GitHub account signed out`() = runBlocking {
        val store = MemoryStore()
        GithubPreferences(store, testVault()).write("gho_old", octocat)

        val unavailable = GithubPreferences(store, TokenVault(BrokenCipher))

        assertFalse(unavailable.write("gho_new", GithubAccount("next", null)))
        assertNull(unavailable.token())
        assertNull(unavailable.account.first())
        assertTrue(store.value.asMap().isEmpty())
    }

    @Test
    fun `a legacy plaintext bearer is migrated without changing the account`() = runBlocking {
        val keys = MemoryKeys()
        val vault = testVault(keys)
        val bearer = "gho_legacy:including-an-alternate-separator"
        val before = mutablePreferencesOf(
            sealedToken to vault.sealOrNull("gho_stale")!!,
            legacyToken to bearer,
            login to octocat.login,
            avatar to octocat.avatarUrl!!,
        )
        val migration = GithubTokenSealing(vault)

        assertTrue(migration.shouldMigrate(before))
        val after = migration.migrate(before)

        assertNull(after[legacyToken])
        assertTrue(after[sealedToken]!!.startsWith(TokenVault.SEALED_PREFIX))
        assertFalse(after.asMap().values.joinToString().contains(bearer))
        assertFalse(migration.shouldMigrate(after))
        val migrated = GithubPreferences(MemoryStore(after), testVault(keys))
        assertEquals(bearer, migrated.token())
        assertEquals(octocat, migrated.account.first())
    }

    @Test
    fun `migration clears every bearer it cannot establish as sealed`() = runBlocking {
        val migration = GithubTokenSealing(TokenVault(BrokenCipher))
        listOf(
            mutablePreferencesOf(legacyToken to "gho_legacy", login to octocat.login, avatar to octocat.avatarUrl!!),
            mutablePreferencesOf(sealedToken to "gho_bare", login to octocat.login, avatar to octocat.avatarUrl!!),
        ).forEach { before ->
            assertTrue(migration.shouldMigrate(before))
            assertTrue(migration.migrate(before).asMap().isEmpty())
        }
    }
}
