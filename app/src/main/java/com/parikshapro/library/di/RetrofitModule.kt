package com.parikshapro.library.di

import android.app.Application
import com.parikshapro.library.BuildConfig
import com.parikshapro.library.core.BaseApp
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthTokenErrorInterceptor
import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthTokenInterceptor
import com.parikshapro.library.data.remote.api.internal.RetrofitAnnotationAdapterFactory
import com.parikshapro.library.data.remote.api.parts.allocations.AllocationApiPoint
import com.parikshapro.library.data.remote.api.parts.applevel.AppLevelApiPoint
import com.parikshapro.library.data.remote.api.parts.auth.AuthApiPoint
import com.parikshapro.library.data.remote.api.parts.dasboard.DashboardApiPoint
import com.parikshapro.library.data.remote.api.parts.expenses.ExpensesApiPoint
import com.parikshapro.library.data.remote.api.parts.image_upload.ImageUploadApiPoint
import com.parikshapro.library.data.remote.api.branch.student.image_upload.STImageUploadApiPoint
import com.parikshapro.library.data.remote.api.parts.locker_allocations.LockerAllocationsApiPoint
import com.parikshapro.library.data.remote.api.parts.offices.OfficesApiPoint
import com.parikshapro.library.data.remote.api.parts.payments.PaymentsApiPoint
import com.parikshapro.library.data.remote.api.parts.permission.PermissionApiPoint
import com.parikshapro.library.data.remote.api.parts.seat_allocations.SeatAllocationsApiPoint
import com.parikshapro.library.data.remote.api.parts.shifts.ShiftsApiPoint
import com.parikshapro.library.data.remote.api.parts.students.StudentsApiPoint
import com.parikshapro.library.data.remote.api.parts.subscription_pay.SubscriptionPayApiPoint
import com.parikshapro.library.data.remote.api.parts.subscriptions.SubscriptionsApiPoint
import com.parikshapro.library.data.remote.api.parts.tenants.TenantsApiPoint
import com.parikshapro.library.data.remote.api.branch.owner.join_library.MockOWJoinLibraryApiPoint
import com.parikshapro.library.data.remote.api.branch.owner.join_library.OWJoinLibraryApiPoint
import com.parikshapro.library.data.remote.api.branch.owner.join_library.OWJoinLibraryApiPointDispatcher
import com.parikshapro.library.data.remote.api.branch.owner.offices.MockOWOfficesApiPoint
import com.parikshapro.library.data.remote.api.branch.owner.offices.OWOfficesApiPoint
import com.parikshapro.library.data.remote.api.branch.owner.offices.OWOfficesApiPointDispatcher
import com.parikshapro.library.data.remote.api.branch.owner.lockers.MockOWLockerRequestApiPoint
import com.parikshapro.library.data.remote.api.branch.owner.lockers.OWLockerRequestApiPoint
import com.parikshapro.library.data.remote.api.branch.owner.lockers.OWLockerRequestApiPointDispatcher
import com.parikshapro.library.data.remote.api.branch.owner.seats.MockOWSeatRequestApiPoint
import com.parikshapro.library.data.remote.api.branch.owner.seats.OWSeatRequestApiPoint
import com.parikshapro.library.data.remote.api.branch.owner.seats.OWSeatRequestApiPointDispatcher
import com.parikshapro.library.data.remote.api.branch.owner.payments.MockOWPaymentRequestApiPoint
import com.parikshapro.library.data.remote.api.branch.owner.payments.OWPaymentRequestApiPoint
import com.parikshapro.library.data.remote.api.branch.owner.payments.OWPaymentRequestApiPointDispatcher
import com.parikshapro.library.data.remote.api.branch.owner.notifications.OWNotificationsApiPoint
import com.parikshapro.library.data.remote.api.branch.owner.notifications.MockOWNotificationsApiPoint
import com.parikshapro.library.data.remote.api.branch.owner.notifications.OWNotificationsApiPointDispatcher
import com.parikshapro.library.data.remote.api.branch.student.tenants.STTenantsApiPoint
import com.parikshapro.library.data.remote.api.branch.student.tenants.MockSTTenantsApiPoint
import com.parikshapro.library.data.remote.api.branch.student.tenants.STTenantsApiPointDispatcher
import com.parikshapro.library.data.remote.api.branch.student.offices.STOfficesApiPoint
import com.parikshapro.library.data.remote.api.branch.student.offices.MockSTOfficesApiPoint
import com.parikshapro.library.data.remote.api.branch.student.offices.STOfficesApiPointDispatcher
import com.parikshapro.library.data.remote.api.branch.student.allocations.STSeatAllocationsApiPoint
import com.parikshapro.library.data.remote.api.branch.student.allocations.MockSTSeatAllocationsApiPoint
import com.parikshapro.library.data.remote.api.branch.student.allocations.STSeatAllocationsApiPointDispatcher
import com.parikshapro.library.data.remote.api.branch.student.allocations.STLockerAllocationsApiPoint
import com.parikshapro.library.data.remote.api.branch.student.allocations.MockSTLockerAllocationsApiPoint
import com.parikshapro.library.data.remote.api.branch.student.allocations.STLockerAllocationsApiPointDispatcher
import com.parikshapro.library.data.remote.api.branch.student.payments.STStudentPaymentsApiPoint
import com.parikshapro.library.data.remote.api.branch.student.payments.MockSTStudentPaymentsApiPoint
import com.parikshapro.library.data.remote.api.branch.student.payments.STStudentPaymentsApiPointDispatcher
import com.parikshapro.library.data.remote.api.branch.student.payments.STPaymentRequestApiPoint
import com.parikshapro.library.data.remote.api.branch.student.payments.MockSTPaymentRequestApiPoint
import com.parikshapro.library.data.remote.api.branch.student.payments.STPaymentRequestApiPointDispatcher
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.parts.tenants.internal.TenantInterceptor
import com.parikshapro.library.data.remote.api.parts.users.UsersApiPoint
import com.parikshapro.library.data.remote.api.branch.student.notifications.STNotificationsApiPoint
import com.parikshapro.library.data.remote.api.branch.student.notifications.MockSTNotificationsApiPoint
import com.parikshapro.library.data.remote.api.branch.student.notifications.STNotificationsApiPointDispatcher
import com.parikshapro.library.data.remote.api.branch.student.profile.MockSTProfileApiPoint
import com.parikshapro.library.data.remote.api.branch.student.profile.STProfileApiPoint
import com.parikshapro.library.data.remote.api.branch.student.profile.STProfileApiPointDispatcher
import com.parikshapro.library.data.remote.api.branch.student.users.MockSTUsersApiPoint
import com.parikshapro.library.data.remote.api.branch.student.users.STUsersApiPoint
import com.parikshapro.library.data.remote.api.branch.student.users.STUsersApiPointDispatcher
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.Cache
import okhttp3.CacheControl
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import timber.log.Timber
import java.io.File
import java.util.concurrent.TimeUnit
import javax.inject.Named
import javax.inject.Singleton


/**
 * Created by Niraj on 8/06/2025
 */
@Module
@InstallIn(SingletonComponent::class)
object RetrofitModule {

    private const val RETROFIT_API = "Retrofit.api"

    private const val RETROFIT_API_PAY = "Retrofit.api.pay"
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

    @Named(RETROFIT_API)
    @Singleton
    @Provides
    fun provideOkHttpClientApi(authInterceptor: AuthTokenInterceptor,
                               cacheInterceptor: Interceptor,
                               authErrorInterceptor: AuthTokenErrorInterceptor,
                               cache: Cache?): OkHttpClient {
        //authErrorInterceptor: AuthTokenErrorInterceptor,
        // authInterceptor: AuthTokenInterceptor,
        val httpClient = OkHttpClient.Builder()
        // TODO-dont-use-in-release getUnsafeOkHttpClient(httpClient)

        /*   httpClient.connectTimeout(55, TimeUnit.SECONDS)
           httpClient.readTimeout(55, TimeUnit.SECONDS)
           httpClient.writeTimeout(55, TimeUnit.SECONDS)*/

        // add your other interceptors …
        // add logging as last interceptor
        httpClient.addInterceptor(authInterceptor)


        if (BuildConfig.DEBUG_OVERALL) {
            Timber.d("retrofit provideOkHttpClient: ")
            val logging = HttpLoggingInterceptor()
            // set your desired log level
            logging.level = HttpLoggingInterceptor.Level.BODY
            httpClient.addInterceptor(logging)
        }


        httpClient.addInterceptor(cacheInterceptor)
        //httpClient.addNetworkInterceptor(provideCacheInterceptor());
        httpClient.cache(cache)
        httpClient.addInterceptor(authErrorInterceptor)
        return httpClient.build()

    }

    @Named(RETROFIT_API_AUTH)
    @Singleton
    @Provides
    fun provideOkHttpClientAuth(tenantInterceptor: TenantInterceptor,
        cacheInterceptor: Interceptor,
        cache: Cache?): OkHttpClient {
        //authErrorInterceptor: AuthTokenErrorInterceptor,
        // authInterceptor: AuthTokenInterceptor,
        val httpClient = OkHttpClient.Builder()
        // TODO-dont-use-in-release getUnsafeOkHttpClient(httpClient)

        /*   httpClient.connectTimeout(55, TimeUnit.SECONDS)
           httpClient.readTimeout(55, TimeUnit.SECONDS)
           httpClient.writeTimeout(55, TimeUnit.SECONDS)*/

        // add your other interceptors …
        // add logging as last interceptor
//        httpClient.addInterceptor(authInterceptor)
        httpClient.addInterceptor(tenantInterceptor)

        if (BuildConfig.DEBUG_OVERALL) {
            Timber.d("retrofit provideOkHttpClient: ")
            val logging = HttpLoggingInterceptor()
            // set your desired log level
            logging.level = HttpLoggingInterceptor.Level.BODY
            httpClient.addInterceptor(logging)
        }


        httpClient.addInterceptor(cacheInterceptor)
        //httpClient.addNetworkInterceptor(provideCacheInterceptor());
        httpClient.cache(cache)
//        httpClient.addInterceptor(authErrorInterceptor)
        return httpClient.build()

    }


    @Provides
    @Singleton
    fun provideMoshi(): Moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    @Named(RETROFIT_API)
    @Singleton
    @Provides
    fun provideRetrofitApi(@Named(RETROFIT_API) okHttpClient: OkHttpClient,
                           retrofitAnnotationAdapterFactory: RetrofitAnnotationAdapterFactory,
                           moshi: Moshi, // inject the provided Moshi instance here
         ): Retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.API_BASE_URL)
        .client(okHttpClient)
        .addCallAdapterFactory(retrofitAnnotationAdapterFactory)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()


    @Named(RETROFIT_API_PAY)
    @Singleton
    @Provides
    fun provideRetrofitPayApi(@Named(RETROFIT_API) okHttpClient: OkHttpClient,
                           retrofitAnnotationAdapterFactory: RetrofitAnnotationAdapterFactory,
                           moshi: Moshi, // inject the provided Moshi instance here
    ): Retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.PAYMENT_API_BASE_URL)
        .client(okHttpClient)
        .addCallAdapterFactory(retrofitAnnotationAdapterFactory)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()


    @Named(RETROFIT_API_AUTH)
    @Singleton
    @Provides
    fun provideRetrofitAuth(@Named(RETROFIT_API_AUTH) okHttpClient: OkHttpClient,
                            retrofitAnnotationAdapterFactory: RetrofitAnnotationAdapterFactory
                            ,
                            moshi: Moshi, // inject the provided Moshi instance here
    ): Retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.API_BASE_URL)
        .client(okHttpClient)
        .addCallAdapterFactory(retrofitAnnotationAdapterFactory)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()

    @Singleton
    @Provides
    fun provideApiPointAuth(@Named(RETROFIT_API_AUTH) retrofit: Retrofit): AuthApiPoint = retrofit.create(
        AuthApiPoint::class.java)

    @Singleton
    @Provides
    fun provideApiPointSubscriptionPay(@Named(RETROFIT_API_PAY) retrofit: Retrofit): SubscriptionPayApiPoint = retrofit.create(
        SubscriptionPayApiPoint::class.java)


    @Singleton
    @Provides
    fun provideApiPointDashboard(@Named(RETROFIT_API) retrofit: Retrofit): DashboardApiPoint = retrofit.create(
        DashboardApiPoint::class.java)


    @Singleton
    @Provides
    fun provideApiPointOffice(@Named(RETROFIT_API) retrofit: Retrofit): OfficesApiPoint = retrofit.create(
        OfficesApiPoint::class.java)

    @Singleton
    @Provides
    fun provideApiPointShift(@Named(RETROFIT_API) retrofit: Retrofit): ShiftsApiPoint = retrofit.create(
        ShiftsApiPoint::class.java)



    @Singleton
    @Provides
    fun provideApiPointLockerAllocations(@Named(RETROFIT_API) retrofit: Retrofit): LockerAllocationsApiPoint = retrofit.create(
        LockerAllocationsApiPoint::class.java)


    @Singleton
    @Provides
    fun provideApiPointSeatAllocations(@Named(RETROFIT_API) retrofit: Retrofit): SeatAllocationsApiPoint = retrofit.create(
        SeatAllocationsApiPoint::class.java)

    @Singleton
    @Provides
    fun provideApiPointStudents(@Named(RETROFIT_API) retrofit: Retrofit): StudentsApiPoint = retrofit.create(
        StudentsApiPoint::class.java)

    @Singleton
    @Provides
    fun provideApiPointPayments(@Named(RETROFIT_API) retrofit: Retrofit): PaymentsApiPoint = retrofit.create(
        PaymentsApiPoint::class.java)


    @Singleton
    @Provides
    fun provideApiPointPermission(@Named(RETROFIT_API) retrofit: Retrofit): PermissionApiPoint = retrofit.create(
        PermissionApiPoint::class.java)


    @Singleton
    @Provides
    fun provideApiImageUpload(@Named(RETROFIT_API) retrofit: Retrofit): ImageUploadApiPoint = retrofit.create(
        ImageUploadApiPoint::class.java)

    @Singleton
    @Provides
    fun provideApiSTImageUpload(@Named(RETROFIT_API) retrofit: Retrofit): STImageUploadApiPoint = retrofit.create(
        STImageUploadApiPoint::class.java)

    @Singleton
    @Provides
    fun provideApiPointUsers(@Named(RETROFIT_API) retrofit: Retrofit): UsersApiPoint = retrofit.create(
        UsersApiPoint::class.java)


    @Singleton
    @Provides
    fun provideApiPointTenants(@Named(RETROFIT_API) retrofit: Retrofit): TenantsApiPoint = retrofit.create(
        TenantsApiPoint::class.java)

    @Singleton
    @Provides
    fun provideApiPointOWJoinLibrary(
        @Named(RETROFIT_API) retrofit: Retrofit,
        preferenceStorage: PreferenceStorage
    ): OWJoinLibraryApiPoint {
        return OWJoinLibraryApiPointDispatcher(
            real = retrofit.create(OWJoinLibraryApiPoint::class.java),
            mock = MockOWJoinLibraryApiPoint(),
            preferenceStorage = preferenceStorage
        )
    }

    @Singleton
    @Provides
    fun provideApiPointOWOffices(
        @Named(RETROFIT_API) retrofit: Retrofit,
        preferenceStorage: PreferenceStorage
    ): OWOfficesApiPoint {
        return OWOfficesApiPointDispatcher(
            real = retrofit.create(OWOfficesApiPoint::class.java),
            mock = MockOWOfficesApiPoint(),
            preferenceStorage = preferenceStorage
        )
    }

    @Singleton
    @Provides
    fun provideApiPointOWSeatRequest(
        @Named(RETROFIT_API) retrofit: Retrofit,
        preferenceStorage: PreferenceStorage
    ): OWSeatRequestApiPoint {
        return OWSeatRequestApiPointDispatcher(
            real = retrofit.create(OWSeatRequestApiPoint::class.java),
            mock = MockOWSeatRequestApiPoint(),
            preferenceStorage = preferenceStorage
        )
    }

    @Singleton
    @Provides
    fun provideApiPointOWLockerRequest(
        @Named(RETROFIT_API) retrofit: Retrofit,
        preferenceStorage: PreferenceStorage
    ): OWLockerRequestApiPoint {
        return OWLockerRequestApiPointDispatcher(
            real = retrofit.create(OWLockerRequestApiPoint::class.java),
            mock = MockOWLockerRequestApiPoint(),
            preferenceStorage = preferenceStorage
        )
    }

    @Singleton
    @Provides
    fun provideApiPointOWPaymentRequest(
        @Named(RETROFIT_API) retrofit: Retrofit,
        preferenceStorage: PreferenceStorage
    ): OWPaymentRequestApiPoint {
        return OWPaymentRequestApiPointDispatcher(
            real = retrofit.create(OWPaymentRequestApiPoint::class.java),
            mock = MockOWPaymentRequestApiPoint(),
            preferenceStorage = preferenceStorage
        )
    }

    @Singleton
    @Provides
    fun provideApiPointSTTenants(
        @Named(RETROFIT_API) retrofit: Retrofit,
        preferenceStorage: PreferenceStorage
    ): STTenantsApiPoint {
        return STTenantsApiPointDispatcher(
            real = retrofit.create(STTenantsApiPoint::class.java),
            mock = MockSTTenantsApiPoint(),
            preferenceStorage = preferenceStorage
        )
    }

    @Singleton
    @Provides
    fun provideApiPointSTOffices(
        @Named(RETROFIT_API) retrofit: Retrofit,
        preferenceStorage: PreferenceStorage
    ): STOfficesApiPoint {
        return STOfficesApiPointDispatcher(
            real = retrofit.create(STOfficesApiPoint::class.java),
            mock = MockSTOfficesApiPoint(),
            preferenceStorage = preferenceStorage
        )
    }

    @Singleton
    @Provides
    fun provideApiPointSTSeatAllocations(
        @Named(RETROFIT_API) retrofit: Retrofit,
        preferenceStorage: PreferenceStorage
    ): STSeatAllocationsApiPoint {
        return STSeatAllocationsApiPointDispatcher(
            real = retrofit.create(STSeatAllocationsApiPoint::class.java),
            mock = MockSTSeatAllocationsApiPoint(),
            preferenceStorage = preferenceStorage
        )
    }

    @Singleton
    @Provides
    fun provideApiPointSTLockerAllocations(
        @Named(RETROFIT_API) retrofit: Retrofit,
        preferenceStorage: PreferenceStorage
    ): STLockerAllocationsApiPoint {
        return STLockerAllocationsApiPointDispatcher(
            real = retrofit.create(STLockerAllocationsApiPoint::class.java),
            mock = MockSTLockerAllocationsApiPoint(),
            preferenceStorage = preferenceStorage
        )
    }

    @Singleton
    @Provides
    fun provideApiPointSTPayments(
        @Named(RETROFIT_API) retrofit: Retrofit,
        preferenceStorage: PreferenceStorage
    ): STStudentPaymentsApiPoint {
        return STStudentPaymentsApiPointDispatcher(
            real = retrofit.create(STStudentPaymentsApiPoint::class.java),
            mock = MockSTStudentPaymentsApiPoint(),
            preferenceStorage = preferenceStorage
        )
    }

    @Singleton
    @Provides
    fun provideApiPointSTPaymentRequest(
        @Named(RETROFIT_API) retrofit: Retrofit,
        preferenceStorage: PreferenceStorage
    ): STPaymentRequestApiPoint {
        return STPaymentRequestApiPointDispatcher(
            real = retrofit.create(STPaymentRequestApiPoint::class.java),
            mock = MockSTPaymentRequestApiPoint(),
            preferenceStorage = preferenceStorage
        )
    }

    @Singleton
    @Provides
    fun provideApiPointSTNotifications(
        @Named(RETROFIT_API) retrofit: Retrofit,
        preferenceStorage: PreferenceStorage
    ): STNotificationsApiPoint {
        return STNotificationsApiPointDispatcher(
            real = retrofit.create(STNotificationsApiPoint::class.java),
            mock = MockSTNotificationsApiPoint(),
            preferenceStorage = preferenceStorage
        )
    }

    @Singleton
    @Provides
    fun provideApiPointSTProfile(
        @Named(RETROFIT_API) retrofit: Retrofit,
        preferenceStorage: PreferenceStorage
    ): STProfileApiPoint {
        return STProfileApiPointDispatcher(
            real = retrofit.create(STProfileApiPoint::class.java),
            mock = MockSTProfileApiPoint(),
            preferenceStorage = preferenceStorage
        )
    }

    @Singleton
    @Provides
    fun provideApiPointSTUsers(
        @Named(RETROFIT_API) retrofit: Retrofit,
        preferenceStorage: PreferenceStorage
    ): STUsersApiPoint {
        return STUsersApiPointDispatcher(
            real = retrofit.create(STUsersApiPoint::class.java),
            mock = MockSTUsersApiPoint(),
            preferenceStorage = preferenceStorage
        )
    }


    @Singleton
    @Provides
    fun provideApiPointOWNotifications(
        @Named(RETROFIT_API) retrofit: Retrofit,
        preferenceStorage: PreferenceStorage
    ): OWNotificationsApiPoint {
        return OWNotificationsApiPointDispatcher(
            real = retrofit.create(OWNotificationsApiPoint::class.java),
            mock = MockOWNotificationsApiPoint(),
            preferenceStorage = preferenceStorage
        )
    }


    @Singleton
    @Provides
    fun provideApiPointAllocation(@Named(RETROFIT_API) retrofit: Retrofit): AllocationApiPoint = retrofit.create(
        AllocationApiPoint::class.java)


    @Singleton
    @Provides
    fun provideApiPointSubscriptions(@Named(RETROFIT_API) retrofit: Retrofit): SubscriptionsApiPoint = retrofit.create(
        SubscriptionsApiPoint::class.java)


    @Singleton
    @Provides
    fun provideApiPointAppLevel(@Named(RETROFIT_API) retrofit: Retrofit): AppLevelApiPoint = retrofit.create(
        AppLevelApiPoint::class.java)


    @Singleton
    @Provides
    fun provideApiPointExpenses(@Named(RETROFIT_API) retrofit: Retrofit): ExpensesApiPoint = retrofit.create(
        ExpensesApiPoint::class.java)


}