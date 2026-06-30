package com.parikshapro.library.data.remote.api.parts.auth.internal

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.internal.ApiMethodRequestCache
import com.parikshapro.library.data.remote.api.internal.ApiRequestHelper
import com.parikshapro.library.types.auth.AuthTokenEntity
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import timber.log.Timber
import javax.inject.Inject

/**
 * Created by Niraj on 9/06/2025
 */
class AuthTokenErrorInterceptor @Inject constructor(
    private var mApiMethodRequestCache: ApiMethodRequestCache,

    private val mTokenProvider: TokenProvider

) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        var originalRequest = chain.request()
        val response = chain.proceed(chain.request())


        val authRequestType =
            mApiMethodRequestCache.getCredentialType(
                ApiRequestHelper.createUniqueIdentifier(
                    originalRequest
                )
            )
        if (authRequestType == DataConstants.TokenType.AUTH_IN_TENANT && response.code == 401) {
            Timber.Forest.i("AuthErrorInterceptor 401 ------------")
            try {
//                response.close()
                var responseRefresh = refreshToken(DataConstants.Auth.ROLE_LIBRARY)
                Timber.Forest.i("refresh 4")

                if (responseRefresh is AuthTokenEntity) {

                    Timber.Forest.i("responseRefresh.status: ${responseRefresh.token}")
//                    onApiResponse(it.data!!, phone)
//
//                    runBlocking {
////                        mPreferenceStorage.setAccessToken(responseRefresh.data.token)
//                    }
                    Timber.Forest.i("responseRefresh.status 2:")
                    val newAuthenticationRequest = originalRequest.newBuilder()
                        .removeHeader(DataConstants.Authorization.HEADER_X_AUTH_TOKEN)
                        .addHeader(
                            DataConstants.Authorization.HEADER_X_AUTH_TOKEN,
                            responseRefresh.token
                        )
                        .build()
                    Timber.Forest.i("${newAuthenticationRequest.headers}")
                    response.close()
//                        var requestNew = chain.call().clone().request()

                    return chain.proceed(newAuthenticationRequest)

                } else {

                    Timber.Forest.i("responseRefresh: error: logout")

                    // TODO Logout

//                    TODO uncomment
//          accountReAuthEvent.mReAuthNeededEvent.postValue(LiveDataEvent(true))

                }
//                else if (responseRefresh is ApiResult.Message) {
//
//                    Timber.i("responseRefresh: error: ${responseRefresh.message}")
//
//                    // TODO Logout
//
////                    TODO uncomment
////          accountReAuthEvent.mReAuthNeededEvent.postValue(LiveDataEvent(true))
//
//                }
            } catch (e: Throwable) {
                e.printStackTrace()
            }

            //=
//            EventBus.getDefault().post(UnauthorizedEvent.instance())
        } else if (authRequestType == DataConstants.TokenType.AUTH_STUDENT && response.code == 401) {
            Timber.Forest.i("AuthErrorInterceptor 401 ------------")
            try {
                val responseRefresh = refreshToken(DataConstants.Auth.ROLE_STUDENT)
                Timber.Forest.i("refresh 4")

                if (responseRefresh is AuthTokenEntity) {

                    Timber.Forest.i("responseRefresh.status: ${responseRefresh.token}")
                    Timber.Forest.i("responseRefresh.status 2:")
                    val newAuthenticationRequest = originalRequest.newBuilder()
                        .removeHeader(DataConstants.Authorization.HEADER_X_AUTH_TOKEN)
                        .addHeader(
                            DataConstants.Authorization.HEADER_X_AUTH_TOKEN,
                            responseRefresh.token
                        )
                        .build()
                    Timber.Forest.i("${newAuthenticationRequest.headers}")
                    response.close()
//                        var requestNew = chain.call().clone().request()

                    return chain.proceed(newAuthenticationRequest)

                } else {
                    Timber.Forest.i("responseRefresh: error: logout")
                    // TODO Logout
                }

            } catch (e: Throwable) {
                e.printStackTrace()
            }

            //=
//            EventBus.getDefault().post(UnauthorizedEvent.instance())
        }
        return response
    }


    private fun refreshToken(role: String): AuthTokenEntity? = runBlocking {
        return@runBlocking mTokenProvider.refreshAccessToken(role)// refresh()
    }
}