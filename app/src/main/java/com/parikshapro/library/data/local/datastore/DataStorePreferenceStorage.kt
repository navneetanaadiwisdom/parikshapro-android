package com.parikshapro.library.data.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.parikshapro.library.BuildConfig
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject


/**
 * Created by Niraj on 8/06/2025
 */
class DataStorePreferenceStorage @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : PreferenceStorage {


    private suspend fun <T> save(key: Preferences.Key<T>, value: T?) =
        dataStore.edit { if (value == null) it.remove(key) else it[key] = value }

    private fun <T> flow(key: Preferences.Key<T>): Flow<T?> =
        dataStore.data.map { it[key] }

    /* ---------- write ops ---------- */

    override suspend fun setSignInType(type: Int?) {
        save(PreferenceKeys.SIGN_IN_TYPE, type)
    }

    override suspend fun setAccessToken(accessToken: String?) {
        save(PreferenceKeys.ACCESS_TOKEN, accessToken)
    }

    override suspend fun setTenantId(tenantId: String?) {
        save(PreferenceKeys.TENANT_ID, tenantId)
    }

    override suspend fun setUserId(userId: Int?) {
        save(PreferenceKeys.USER_ID, userId)
    }


    override suspend fun setUserDetailId(userDetailId: Int?) {
        save(PreferenceKeys.USER_DETAIL_ID, userDetailId)
    }

    override suspend fun setUsername(username: String?) {
        save(PreferenceKeys.USERNAME, username)
    }

    override suspend fun setPassword(password: String?) {
        save(PreferenceKeys.PASSWORD, password)
    }

    override suspend fun setDefaultOfficeId(officeId: Int?) {
        save(PreferenceKeys.OFFICE_ID, officeId)
    }

    /* ---------- read ops ---------- */

    override val signInType: Flow<Int?> get() = flow(PreferenceKeys.SIGN_IN_TYPE)
    override val accessToken: Flow<String?> get() = flow(PreferenceKeys.ACCESS_TOKEN)
    override val tenantId: Flow<String?> get() = flow(PreferenceKeys.TENANT_ID)

    override val userId: Flow<Int?> get() = flow(PreferenceKeys.USER_ID)
    override val userDetailId: Flow<Int?> get() = flow(PreferenceKeys.USER_DETAIL_ID)
    override val username: Flow<String?> get() = flow(PreferenceKeys.USERNAME)
    override val password: Flow<String?> get() = flow(PreferenceKeys.PASSWORD)
    override val officeId: Flow<Int?> get() = flow(PreferenceKeys.OFFICE_ID)

    /* ---------- misc ---------- */

    override suspend fun clearAll() {
        dataStore.edit { it.clear() }
    }



    object PreferenceKeys {
        val ACCESS_TOKEN = stringPreferencesKey("ACCESS_TOKEN")
        val TENANT_ID = stringPreferencesKey("TENANT_ID")
        val USER_ID = intPreferencesKey("USER_ID")
        val USER_DETAIL_ID = intPreferencesKey("USER_DETAIL_ID")
        val USERNAME = stringPreferencesKey("USERNAME")
        val PASSWORD = stringPreferencesKey("PASSWORD")
        val OFFICE_ID = intPreferencesKey("OFFICE_ID1")
        val SIGN_IN_TYPE = intPreferencesKey("SIGN_IN_TYPE")
    }

    companion object {
        const val PREFS_NAME = "${BuildConfig.APPLICATION_ID}.hPref"
    }
}