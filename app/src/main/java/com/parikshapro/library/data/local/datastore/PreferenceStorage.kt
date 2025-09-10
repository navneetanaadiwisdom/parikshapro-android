package com.parikshapro.library.data.local.datastore

import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.Flow
import java.util.Date


/**
 * Created by Niraj on 8/06/2025
 */
interface PreferenceStorage {

    suspend fun setSignInType(type: Int?)
    suspend fun setAccessToken(accessToken: String?)
    suspend fun setTenantId(tenantId: String?)
    suspend fun setUserId(userId: Int?)
    suspend fun setUserDetailId(userDetailId: Int?)
    suspend fun setUsername(username: String?)
    suspend fun setPassword(password: String?)
    suspend fun setDefaultOfficeId(officeId: Int?)

    val signInType: Flow<Int?>
    val accessToken: Flow<String?>
    val userId: Flow<Int?>
    val userDetailId: Flow<Int?>
    val username: Flow<String?>
    val password: Flow<String?>
    val tenantId: Flow<String?>
    val officeId: Flow<Int?>

    suspend fun clearAll()
}