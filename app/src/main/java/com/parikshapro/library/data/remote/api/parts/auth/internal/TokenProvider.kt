package com.parikshapro.library.data.remote.api.parts.auth.internal

import com.parikshapro.library.data.local.datastore.PreferenceStorage
import kotlinx.coroutines.flow.first
import javax.inject.Inject

/**
 *Created by Niraj on 8/06/2025
 */
class TokenProvider @Inject constructor(
    private val mPreferenceStorage: PreferenceStorage,

//    private var authApi: AuthApi
    ) {


    suspend fun getValidAccessToken() : String? {
        var accessToken: String? = mPreferenceStorage.accessToken.first() ?: return null
//        var accessTokenExpire = mPreferenceStorage.accessTokenExpire.first()



        return  accessToken
    }

    /*suspend fun refreshAccessToken(): ApiResult<AuthRefreshTokenDto> {
        val refreshToken = mPreferenceStorage.refreshToken.first()
            ?: return ApiResult.Message<AuthRefreshTokenDto>(401, "Re-Authenticate")
        Timber.i( "refreshAccessToken 2" )

        val responseRefresh = authApi.refreshToken(
            AuthRefreshTokenReqDto(refreshToken)
        )

        if (responseRefresh is ApiResult.Success) {
            mPreferenceStorage.setAccessToken(responseRefresh.data.token)
            mPreferenceStorage.setAccessTokenExpire(responseRefresh.data.seconds)
        }
        return  responseRefresh
    }*/
}