package com.parikshapro.library.data.remote.api.internal

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.auth.internal.TokenProvider
import com.parikshapro.library.types.auth.TenantAuth
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import javax.inject.Inject
import okhttp3.Response
import timber.log.Timber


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
            Timber.i("AuthErrorInterceptor 401 ------------")
            try {
//                response.close()
                var responseRefresh = refreshToken()
                Timber.i("refresh 4")

                if (responseRefresh is TenantAuth) {

                    Timber.i("responseRefresh.status: ${responseRefresh.token}")
//                    onApiResponse(it.data!!, phone)
//
//                    runBlocking {
////                        mPreferenceStorage.setAccessToken(responseRefresh.data.token)
//                    }
                    Timber.i("responseRefresh.status 2:")
//
                    val newAuthenticationRequest = originalRequest.newBuilder()
                        .removeHeader(DataConstants.Authorization.HEADER_X_AUTH_TOKEN)
                        .addHeader(
                            DataConstants.Authorization.HEADER_X_AUTH_TOKEN,
                            responseRefresh.token
                        )
                        .build()
                    Timber.i("${newAuthenticationRequest.headers}")

                    response.close()
//                        var requestNew = chain.call().clone().request()

                    return chain.proceed(newAuthenticationRequest)

                } else {

                    Timber.i("responseRefresh: error: logout")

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
        }
        return response
    }


    private fun refreshToken(): TenantAuth? = runBlocking {
        return@runBlocking mTokenProvider.refreshAccessToken()// refresh()
    }
}