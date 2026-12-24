package com.parikshapro.library.domain.owner.payments

import com.parikshapro.library.data.remote.api.branch.owner.payments.OWPaymentRequestApi
import com.parikshapro.library.data.remote.api.branch.owner.payments.dto.OWPaymentRequestEdit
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

    suspend fun getAllRequests(
        kind: String? = null,
        status: String? = null,
        paymentType: String? = null,
        officeId: Int? = null
    ): DomainResult<List<OWPaymentRequestRM>> {
        val apiResult = paymentRequestApi.getAllRequests(kind, status, paymentType, officeId)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun getPendingRequests(
        kind: String? = null,
        paymentType: String? = null,
        officeId: Int? = null
    ): DomainResult<List<OWPaymentRequestRM>> {
        val apiResult = paymentRequestApi.getPendingRequests(kind, paymentType, officeId)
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

    suspend fun approveRequest(
        id: Int,
        kind: String? = null,
        body: OWPaymentRequestEdit? = null
    ): DomainResult<OWPaymentRequestRM> {
        val apiResult = paymentRequestApi.approveRequest(id, kind, body)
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

    @Deprecated("Use getAllRequests with kind=REGISTRATION instead")
    suspend fun getRegistrationRequests(): DomainResult<List<OWPaymentRequestRM>> {
        return getAllRequests(kind = "REGISTRATION")
    }

    @Deprecated("Use getPendingRequests with kind=REGISTRATION instead")
    suspend fun getPendingRegistrationRequests(): DomainResult<List<OWPaymentRequestRM>> {
        return getPendingRequests(kind = "REGISTRATION")
    }

    @Deprecated("Use getRequestById with kind=REGISTRATION instead")
    suspend fun getRegistrationRequestById(id: Int): DomainResult<OWPaymentRequestRM> {
        return getRequestById(id, kind = "REGISTRATION")
    }

    @Deprecated("Use approveRequest with kind=REGISTRATION instead")
    suspend fun approveRegistrationRequest(id: Int, body: OWPaymentRequestEdit? = null): DomainResult<OWPaymentRequestRM> {
        return approveRequest(id, kind = "REGISTRATION")
    }

    @Deprecated("Use rejectRequest with kind=REGISTRATION instead")
    suspend fun rejectRegistrationRequest(id: Int): DomainResult<OWPaymentRequestRM> {
        return rejectRequest(id, kind = "REGISTRATION")
    }
}
