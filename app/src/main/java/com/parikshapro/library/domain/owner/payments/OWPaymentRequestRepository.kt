package com.parikshapro.library.domain.owner.payments

import com.parikshapro.library.data.remote.api.branch.owner.payments.OWPaymentRequestApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.branch.owner.OWPaymentRequestRM
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 21-09-2026
 */
@Singleton
class OWPaymentRequestRepository @Inject constructor(
    private val paymentRequestApi: OWPaymentRequestApi
) {

    suspend fun getPendingRequests(kind: String? = null, paymentType: String? = null): DomainResult<List<OWPaymentRequestRM>> {
        val apiResult = paymentRequestApi.getPendingRequests(kind, paymentType)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun getRequestById(id: Int, kind: String? = null): DomainResult<OWPaymentRequestRM> {
        val apiResult = paymentRequestApi.getRequestById(id, kind)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun approveRequest(id: Int, kind: String? = null): DomainResult<OWPaymentRequestRM> {
        val apiResult = paymentRequestApi.approveRequest(id, kind)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun rejectRequest(id: Int, kind: String? = null): DomainResult<OWPaymentRequestRM> {
        val apiResult = paymentRequestApi.rejectRequest(id, kind)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }
}
