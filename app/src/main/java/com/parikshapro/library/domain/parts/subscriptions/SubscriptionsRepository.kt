package com.parikshapro.library.domain.parts.subscriptions

import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.parts.subscriptions.SubscriptionsApi
import com.parikshapro.library.data.remote.api.parts.tenants.TenantsApi
import com.parikshapro.library.data.remote.api.parts.tenants.dto.TenantEditDto
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.subscriptions.ClientSubscriptionRM
import com.parikshapro.library.types.subscriptions.SubscriptionPackageRM
import com.parikshapro.library.types.tenants.TenantRM
import kotlinx.coroutines.flow.first
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton


/**
 * Created by Niraj on 05-09-2025
 */
@Singleton
class SubscriptionsRepository  @Inject constructor(
    private val subscriptionsApi: SubscriptionsApi,
    private val mPreferenceStorage: PreferenceStorage,
//    private val mPreferenceStorage: PreferenceStorage,
) {




    suspend fun packages(): DomainResult<List<SubscriptionPackageRM>> {
        val apiResult = subscriptionsApi.packages()

        when (apiResult) {
            is ApiResult.Success -> {
                return DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))


    }



    suspend fun clientSubscription(): DomainResult<ClientSubscriptionRM> {
        Timber.d("byId")

        val tenantId = mPreferenceStorage.tenantId.first()
        if(tenantId==null) {
            return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))
        }

        val apiResult = subscriptionsApi.clientSubscription(tenantId)
        when (apiResult) {
            is ApiResult.Success -> {
                val clientSubscription = apiResult.data;
                return DomainResult.Success(clientSubscription)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }



}