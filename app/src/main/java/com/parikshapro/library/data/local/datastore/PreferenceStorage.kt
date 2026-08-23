package com.parikshapro.library.data.local.datastore

import kotlinx.coroutines.flow.Flow


/**
 * Created by Niraj on 8/06/2025
 */
interface PreferenceStorage {

    val currentActiveRole: Flow<String?>
    suspend fun setCurrentActiveRole(role: String?)

    suspend fun ownerSetSignInType(type: Int?)
    suspend fun ownerSetAccessToken(accessToken: String?)
    suspend fun ownerSetTenantId(tenantId: String?)
    suspend fun ownerSetUserId(userId: Int?)
    suspend fun ownerSetUserDetailId(userDetailId: Int?)
    suspend fun ownerSetUsername(username: String?)
    suspend fun ownerSetPassword(password: String?)
    suspend fun ownerSetDefaultOfficeId(officeId: Int?)

    val ownerSignInType: Flow<Int?>
    val ownerAccessToken: Flow<String?>
    val ownerUserId: Flow<Int?>
    val ownerUserDetailId: Flow<Int?>
    val ownerUsername: Flow<String?>
    val ownerPassword: Flow<String?>
    val ownerTenantId: Flow<String?>
    val ownerOfficeId: Flow<Int?>



    suspend fun studentSetSignInType(type: Int?)
    suspend fun studentSetAccessToken(accessToken: String?)
    suspend fun studentSetUserId(userId: Int?)
    suspend fun studentSetUserDetailId(userDetailId: Int?)
    suspend fun studentSetUsername(username: String?)
    suspend fun studentSetEmailId(emailId: String?)
    suspend fun studentSetPassword(password: String?)

    val isMockMode: Flow<Boolean?>
    suspend fun setMockMode(enabled: Boolean)

    val studentSignInType: Flow<Int?>
    val studentAccessToken: Flow<String?>
    val studentUserId: Flow<Int?>
    val studentUserDetailId: Flow<Int?>
    val studentUsername: Flow<String?>
    val studentEmailId: Flow<String?>
    val studentPassword: Flow<String?>


    suspend fun clearStudent()
    suspend fun clearOwner()
    suspend fun clearAll()

    suspend fun printAll()
}