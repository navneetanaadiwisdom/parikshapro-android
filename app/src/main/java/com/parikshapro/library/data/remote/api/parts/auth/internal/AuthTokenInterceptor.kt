package com.parikshapro.library.data.remote.api.parts.auth.internal

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.internal.ApiMethodRequestCache
import com.parikshapro.library.data.remote.api.internal.ApiRequestHelper
import com.parikshapro.library.types.auth.AuthTokenEntity
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response
import timber.log.Timber
import java.io.IOException
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicReference
import java.util.concurrent.locks.Lock
import java.util.concurrent.locks.ReentrantLock
import javax.inject.Inject

/**
 * Created by Niraj on 9/06/2025
 */
class AuthTokenInterceptor @Inject constructor(

    private var mMethodRequestCache: ApiMethodRequestCache,

//    private val mPreferenceStorage: PreferenceStorage,

    private val mTokenProvider: TokenProvider
) : Interceptor {

    companion object {
        private val refreshLock = AccountTokenLock()
    }

    override fun intercept(chain: Interceptor.Chain): Response {
        var response: Response
        var request = chain.request()
        Timber.Forest.i("AuthInterceptor 1");
        val authRequestType =
            mMethodRequestCache.getCredentialType(ApiRequestHelper.createUniqueIdentifier(request))
                ?: return chain.proceed(request)
        var tokenAttached: Boolean = false

        try {
            lock()
            Timber.Forest.i("AuthInterceptor authRequestType: $authRequestType ${request.url}")
//            val localToken = mAppAccountManager.peekAuthToken(authRequestType)


            // TODO-aware change localToken if expired
            var localToken: AuthTokenEntity? = null;
            var tenantId: String? = null
            runBlocking {
                if (authRequestType == DataConstants.TokenType.AUTH_IN_TENANT) {
                    localToken = mTokenProvider.getValidTenantAuth()
                    tenantId = localToken?.tenantId

                } else if (authRequestType == DataConstants.TokenType.ONLY_TENANT) {
                    tenantId = mTokenProvider.getValidTenantId()

                }else if (authRequestType == DataConstants.TokenType.AUTH_STUDENT) {
                    localToken = mTokenProvider.getValidStudentAuth()

                }
            }

            Timber.Forest.i("AuthInterceptor access token: $localToken")
            if (localToken != null) {
                tokenAttached = true
                request = authenticateRequest(
                    request,
                    DataConstants.Authorization.HEADER_X_AUTH_TOKEN,
                    localToken.token
                )
                localToken.tenantId?.let {
                    request = authenticateRequest(
                        request,
                        DataConstants.Authorization.HEADER_X_LIBRARY_TENANT,
                        it
                    )
                }
            } else if (tenantId != null) {
                tokenAttached = true
                request = authenticateRequest(
                    request,
                    DataConstants.Authorization.HEADER_X_LIBRARY_TENANT,
                    tenantId
                )
            }
//            else {
//                throw Exception("Token Not found")
//            }
//
//            throw Exception("Token Not found 1")

        } catch (e: Throwable) {

            e.printStackTrace()
//            throw e

        } finally {
            unlock()
            Timber.Forest.i("AuthInterceptor finally")
            if (!tokenAttached) {
                Timber.Forest.i("AuthInterceptor finally 2")
                throw IOException("Token Not found") as Throwable
            }
        }
        Timber.Forest.i("AuthInterceptor finally 3")

        response = chain.proceed(request)
//        response.close()

        return response


    }


    private fun authenticateRequest(
        request: Request,
        headerType: String,
        credential: String
    ): Request {
        return request.newBuilder()
            .also {
                if (headerType == DataConstants.Authorization.HEADER_X_AUTH_TOKEN) {
                    it.header(DataConstants.Authorization.HEADER_X_AUTH_TOKEN, credential)
                } else if (headerType == DataConstants.Authorization.HEADER_X_LIBRARY_TENANT) {
                    it.header(DataConstants.Authorization.HEADER_X_LIBRARY_TENANT, credential)
                }
            }
            .build()
    }

    @Throws(Throwable::class)
    private fun lock() {
        if (!refreshLock.lock.tryLock()) {
            refreshLock.waitCounter.incrementAndGet()
            refreshLock.lock.lock()
            val exception = refreshLock.errorContainer.get()
            if (exception != null) {
                throw exception
            }
        } else {
            refreshLock.waitCounter.incrementAndGet()
        }
    }

    private fun unlock() {
        if (refreshLock.waitCounter.getAndDecrement() <= 0) {
            refreshLock.errorContainer.set(null)
        }
        refreshLock.lock.unlock()
    }

    internal data class AccountTokenLock(
        val lock: Lock = ReentrantLock(true),
        val errorContainer: AtomicReference<Throwable> = AtomicReference(),
        val waitCounter: AtomicInteger = AtomicInteger()
    )
}