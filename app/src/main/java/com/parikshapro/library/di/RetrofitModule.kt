package com.parikshapro.library.di

import android.app.Application
import com.parikshapro.library.core.BaseApp
import com.parikshapro.library.data.DataConstants
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.Cache
import okhttp3.CacheControl
import okhttp3.Interceptor
import java.io.File
import java.util.concurrent.TimeUnit


/**
 * Created by Niraj on 8/06/2025
 */
@Module
@InstallIn(SingletonComponent::class)
object RetrofitModule {

    private const val RETROFIT_API = "Retrofit.api"
    private const val RETROFIT_API_AUTH = "Retrofit.api.auth"


    @Provides
    fun provideCacheInterceptor(
//        @ApplicationContext context: Context
        application: Application
    ) = Interceptor { chain ->
        var request = chain.request()
        //LOGW(TAG, "cache interceptor offline")







        if (application is BaseApp && !application.checkIfHasNetwork()) {
            // LOGW(TAG, "cache interceptor offline2")
            val cacheControl = CacheControl.Builder()
                .maxStale(7, TimeUnit.DAYS)
                .build()

            // TODO remove authorization for x-auth
            request = request.newBuilder()
                .cacheControl(cacheControl)
                .removeHeader("Authorization")
                .removeHeader(DataConstants.Authorization.HEADER_X_AUTH_TOKEN)
                .build()
        }

        chain.proceed(request)
    }

    @Provides
    fun provideCache(application: Application) = try {
        Cache(
            File(application.cacheDir, "http-cache"),
            10 * 1024 * 1024
        ) // 10 MB
    } catch (e: Exception) {
        null
    }


}