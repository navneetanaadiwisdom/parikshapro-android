package com.parikshapro.library.data.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.booleanPreferencesKey
import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.DataConstants
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import timber.log.Timber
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



    /* ---------- common ---------- */

    override suspend fun setCurrentActiveRole(role: String?) {
                save(PreferenceKeys.CURRENT_ACTIVE_ROLE, role)
    }

    override val currentActiveRole: Flow<String?>
        get() =  flow(PreferenceKeys.CURRENT_ACTIVE_ROLE)


    /* ---------- owner ---------- */

    override suspend fun ownerSetSignInType(type: Int?) {
        save(PreferenceKeys.OWNER_SIGN_IN_TYPE, type)
    }

    override suspend fun ownerSetAccessToken(accessToken: String?) {
        save(PreferenceKeys.OWNER_ACCESS_TOKEN, accessToken)
    }

    override suspend fun ownerSetTenantId(tenantId: String?) {
        save(PreferenceKeys.OWNER_TENANT_ID, tenantId)
    }

    override suspend fun ownerSetUserId(userId: Int?) {
        save(PreferenceKeys.OWNER_USER_ID, userId)
    }


    override suspend fun ownerSetUserDetailId(userDetailId: Int?) {
        save(PreferenceKeys.OWNER_USER_DETAIL_ID, userDetailId)
    }

    override suspend fun ownerSetUsername(username: String?) {
        save(PreferenceKeys.OWNER_USERNAME, username)
    }

    override suspend fun ownerSetPassword(password: String?) {
        save(PreferenceKeys.OWNER_PASSWORD, password)
    }

    override suspend fun ownerSetDefaultOfficeId(officeId: Int?) {
        save(PreferenceKeys.OWNER_OFFICE_ID, officeId)
    }

    /* ---------- read ops ---------- */

    override val ownerSignInType: Flow<Int?> get() = flow(PreferenceKeys.OWNER_SIGN_IN_TYPE)
    override val ownerAccessToken: Flow<String?> get() = flow(PreferenceKeys.OWNER_ACCESS_TOKEN)
    override val ownerTenantId: Flow<String?> get() = flow(PreferenceKeys.OWNER_TENANT_ID)

    override val ownerUserId: Flow<Int?> get() = flow(PreferenceKeys.OWNER_USER_ID)
    override val ownerUserDetailId: Flow<Int?> get() = flow(PreferenceKeys.OWNER_USER_DETAIL_ID)
    override val ownerUsername: Flow<String?> get() = flow(PreferenceKeys.OWNER_USERNAME)
    override val ownerPassword: Flow<String?> get() = flow(PreferenceKeys.OWNER_PASSWORD)
    override val ownerOfficeId: Flow<Int?> get() = flow(PreferenceKeys.OWNER_OFFICE_ID)


    override suspend fun clearOwner() {
        dataStore.edit { preferences ->
            preferences.remove(PreferenceKeys.OWNER_ACCESS_TOKEN)
            preferences.remove(PreferenceKeys.OWNER_TENANT_ID)
            preferences.remove(PreferenceKeys.OWNER_USER_ID)
            preferences.remove(PreferenceKeys.OWNER_USER_DETAIL_ID)
            preferences.remove(PreferenceKeys.OWNER_USERNAME)
            preferences.remove(PreferenceKeys.OWNER_PASSWORD)
            preferences.remove(PreferenceKeys.OWNER_OFFICE_ID)
            preferences.remove(PreferenceKeys.OWNER_SIGN_IN_TYPE)

            if (preferences[PreferenceKeys.STUDENT_ACCESS_TOKEN] != null) {
                preferences[PreferenceKeys.CURRENT_ACTIVE_ROLE] = DataConstants.Auth.ROLE_STUDENT
            } else {
                preferences.remove(PreferenceKeys.CURRENT_ACTIVE_ROLE)
            }
        }
    }


    /* ---------- Student ---------- */


    override suspend fun studentSetSignInType(type: Int?) {
        save(PreferenceKeys.STUDENT_SIGN_IN_TYPE, type)
    }

    override suspend fun studentSetAccessToken(accessToken: String?) {
        save(PreferenceKeys.STUDENT_ACCESS_TOKEN, accessToken)
    }

    override suspend fun studentSetUserId(userId: Int?) {
        save(PreferenceKeys.STUDENT_USER_ID, userId)
    }

    override suspend fun studentSetUserDetailId(userDetailId: Int?) {
        save(PreferenceKeys.STUDENT_USER_DETAIL_ID, userDetailId)
    }

    override suspend fun studentSetUsername(username: String?) {
        save(PreferenceKeys.STUDENT_USERNAME, username)
    }

    override suspend fun studentSetEmailId(emailId: String?) {
        save(PreferenceKeys.STUDENT_EMAIL_ID, emailId)
    }

    override suspend fun studentSetPassword(password: String?) {
        save(PreferenceKeys.STUDENT_PASSWORD, password)
    }


    override val studentSignInType: Flow<Int?> get() = flow(PreferenceKeys.STUDENT_SIGN_IN_TYPE)
    override val studentAccessToken: Flow<String?> get() = flow(PreferenceKeys.STUDENT_ACCESS_TOKEN)

    override val studentUserId: Flow<Int?> get() = flow(PreferenceKeys.STUDENT_USER_ID)
    override val studentUserDetailId: Flow<Int?> get() = flow(PreferenceKeys.STUDENT_USER_DETAIL_ID)
    override val studentUsername: Flow<String?> get() = flow(PreferenceKeys.STUDENT_USERNAME)
    override val studentEmailId: Flow<String?> get() = flow(PreferenceKeys.STUDENT_EMAIL_ID)
    override val studentPassword: Flow<String?> get() = flow(PreferenceKeys.STUDENT_PASSWORD)

    override val isMockMode: Flow<Boolean?> get() = flow(PreferenceKeys.IS_MOCK_MODE)

    override suspend fun setMockMode(enabled: Boolean) {
        save(PreferenceKeys.IS_MOCK_MODE, enabled)
    }

    override suspend fun clearStudent() {
        dataStore.edit { preferences ->
            preferences.remove(PreferenceKeys.STUDENT_ACCESS_TOKEN)
            preferences.remove(PreferenceKeys.STUDENT_USER_ID)
            preferences.remove(PreferenceKeys.STUDENT_USER_DETAIL_ID)
            preferences.remove(PreferenceKeys.STUDENT_USERNAME)
            preferences.remove(PreferenceKeys.STUDENT_EMAIL_ID)
            preferences.remove(PreferenceKeys.STUDENT_PASSWORD)
            preferences.remove(PreferenceKeys.STUDENT_SIGN_IN_TYPE)

            if (preferences[PreferenceKeys.OWNER_ACCESS_TOKEN] != null) {
                preferences[PreferenceKeys.CURRENT_ACTIVE_ROLE] = DataConstants.Auth.ROLE_LIBRARY
            } else {
                preferences.remove(PreferenceKeys.CURRENT_ACTIVE_ROLE)
            }
        }
    }


    /* ---------- misc ---------- */

    override suspend fun clearAll() {
        dataStore.edit { it.clear() }
    }

    override suspend fun printAll() {
        if (BuildConfig.DEBUG) {
            val preferences = dataStore.data.first()
            Timber.d("--- DataStore Preferences ---")
            preferences.asMap().forEach { (key, value) ->
                Timber.d("${key.name}: $value")
            }
        }
    }


    object PreferenceKeys {
        val CURRENT_ACTIVE_ROLE = stringPreferencesKey("CURRENT_ACTIVE_ROLE")


        val OWNER_ACCESS_TOKEN = stringPreferencesKey("ACCESS_TOKEN")
        val OWNER_TENANT_ID = stringPreferencesKey("TENANT_ID")
        val OWNER_USER_ID = intPreferencesKey("USER_ID")
        val OWNER_USER_DETAIL_ID = intPreferencesKey("USER_DETAIL_ID")
        val OWNER_USERNAME = stringPreferencesKey("USERNAME")
        val OWNER_PASSWORD = stringPreferencesKey("PASSWORD")
        val OWNER_OFFICE_ID = intPreferencesKey("OFFICE_ID1")
        val OWNER_SIGN_IN_TYPE = intPreferencesKey("SIGN_IN_TYPE")


        val STUDENT_ACCESS_TOKEN = stringPreferencesKey("STUDENT_ACCESS_TOKEN")
        val STUDENT_USER_ID = intPreferencesKey("STUDENT_USER_ID")
        val STUDENT_USER_DETAIL_ID = intPreferencesKey("STUDENT_USER_DETAIL_ID")
        val STUDENT_USERNAME = stringPreferencesKey("STUDENT_USERNAME")
        val STUDENT_EMAIL_ID = stringPreferencesKey("STUDENT_EMAIL_ID")
        val STUDENT_PASSWORD = stringPreferencesKey("STUDENT_PASSWORD")
        val STUDENT_SIGN_IN_TYPE = intPreferencesKey("STUDENT_SIGN_IN_TYPE")

        val IS_MOCK_MODE = booleanPreferencesKey("IS_MOCK_MODE")

    }

    companion object {
        const val PREFS_NAME = "${BuildConfig.APPLICATION_ID}.hPref"
    }

}