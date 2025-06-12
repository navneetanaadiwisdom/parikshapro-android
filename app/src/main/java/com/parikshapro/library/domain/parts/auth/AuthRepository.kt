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

//        preferenceStorage.setTenantId(tenantId)
        val apiResult = authApi.validateTenant(
            tenantId
        )
        if (apiResult is ApiResult.Success) {
            Timber.d("apiResult.data: ${apiResult.data} ${apiResult.headers}")

            mPreferenceStorage.setTenantId(apiResult.data.tenantId)
            mTenant = apiResult.data

            return DomainResult.Success(apiResult.data)
            /*
                        gamerBoxDao.save(apiResult.data.gamer.toBox(true), true)
                        val gamer = gamerBoxDao.getById(apiResult.data.gamer.id);
                        Timber.d("apiResult.data: ${apiResult.data}")
                        if(apiResult.data.oauth2!=null){
                            preferenceStorage.setRefreshToken(apiResult.data.oauth2.refresh)
                            preferenceStorage.setAccessToken(apiResult.data.oauth2.access)
                            preferenceStorage.setAccessTokenExpire(DataConstants.Token.DEFAULT_EXPIRE_TIME)
                        }
                        if (gamer != null) {
                            if(gamer.name.isNotEmpty() && gamer.name.isNotEmpty()){
                                preferenceStorage.setIntroDone(true)
                            }
                            return DomainResult.Success(gamer);
                        }*/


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