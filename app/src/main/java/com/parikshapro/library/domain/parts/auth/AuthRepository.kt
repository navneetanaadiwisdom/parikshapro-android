package com.parikshapro.library.domain.parts.auth

import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.parts.auth.AuthApi
import com.parikshapro.library.data.remote.base.ApiResult

import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.tenants.TenantRM
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

/**
 *Created by Niraj on 9/06/2025
 */
@Singleton
class AuthRepository @Inject constructor(
    private val authApi: AuthApi,
    private val mPreferenceStorage: PreferenceStorage,

    ) {

    var mTenant: TenantRM? =  null
    private set


    suspend fun validateTenant(tenantId: String): DomainResult<TenantRM> {

        val apiResult = authApi.validateTenant(
            tenantId
        )
        if (apiResult is ApiResult.Success) {
            Timber.d("apiResult.data: ${apiResult.data} ${apiResult.headers}")

            mPreferenceStorage.setTenantId(apiResult.data.tenantId)
            mTenant = apiResult.data

            return DomainResult.Success(apiResult.data)
        } else if (apiResult is ApiResult.Exception) {
            apiResult.throwable.printStackTrace()
        } else if (apiResult is ApiResult.Message) {
            return DomainResult.Failure(Throwable("${apiResult.message}"))
        }

        return DomainResult.Failure(Throwable("some"))

    }


    suspend fun createTenant(tenantId: String): DomainResult<TenantRM> {

        val apiResult = authApi.createTenant(
            tenantId
        )
        if (apiResult is ApiResult.Success) {
            Timber.d("apiResult.data: ${apiResult.data} ${apiResult.headers}")

            mPreferenceStorage.setTenantId(apiResult.data.tenantId)
            mTenant = apiResult.data

            return DomainResult.Success(apiResult.data)
        } else if (apiResult is ApiResult.Exception) {
            apiResult.throwable.printStackTrace()
        } else if (apiResult is ApiResult.Message) {
            return DomainResult.Failure(Throwable("${apiResult.message}"))
        }

        return DomainResult.Failure(Throwable("some"))

    }

//    suspend fun createTenant(tenantId: String) = withContext(Dispatchers.IO) {
//        return@withContext handleApiForHeaders(
//            headerKeys = listOf(
//                DataConstants.Authorization.HEADER_X_LIBRARY_TENANT
//            )
//        ) { apiPoint.createTenant(tenantId) }
//    }
//
//    suspend fun login(username: String, password: String) = withContext(Dispatchers.IO) {
//        return@withContext handleApiForHeaders(
//            headerKeys = listOf(
//                DataConstants.Authorization.HEADER_X_AUTH_TOKEN,
//                DataConstants.Authorization.HEADER_X_LIBRARY_TENANT
//            )
//        ) { apiPoint.login(username, password) }
//    }
//
//    suspend fun signup(body: UserSignupDto) = withContext(Dispatchers.IO) {
//        return@withContext handleApi { apiPoint.signup(body) }
//    }
//
//    suspend fun userActivate(code: String) = withContext(Dispatchers.IO) {
//        return@withContext handleApi { apiPoint.userActivate(code) }
//    }
//
//
//    suspend fun hasAccount(
//    ): Boolean
//
//    suspend fun logout(
//    ): Boolean
}