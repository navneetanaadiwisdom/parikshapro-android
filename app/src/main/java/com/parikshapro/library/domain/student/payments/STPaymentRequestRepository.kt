package com.parikshapro.library.domain.student.payments

import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.branch.student.payments.STPaymentRequestApi
import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPaymentRequestEdit
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.branch.student.STPaymentRequestRM
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 26-09-2026
 */
@Singleton
class STPaymentRequestRepository @Inject constructor(
    private val paymentRequestApi: STPaymentRequestApi,
    private val preferenceStorage: PreferenceStorage
) {

    suspend fun requestSeatPayment(studentId: Int, body: STPaymentRequestEdit): DomainResult<STPaymentRequestRM> {
        val apiResult = paymentRequestApi.requestSeatPayment(studentId, body)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun requestLockerPayment(studentId: Int, body: STPaymentRequestEdit): DomainResult<STPaymentRequestRM> {
        val apiResult = paymentRequestApi.requestLockerPayment(studentId, body)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun createRegistrationPaymentRequest(
        userId: Int? = null,
        body: STPaymentRequestEdit
    ): DomainResult<STPaymentRequestRM> {
        val targetUserId = userId ?: preferenceStorage.studentUserId.first()
        ?: return DomainResult.Failure(Throwable("User ID not found"))
        val apiResult = paymentRequestApi.createRegistrationPaymentRequest(targetUserId, body)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun getRegistrationPaymentRequestById(id: Int): DomainResult<STPaymentRequestRM> {
        val apiResult = paymentRequestApi.getRegistrationPaymentRequestById(id)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun getSeatPaymentRequestById(id: Int): DomainResult<STPaymentRequestRM> {
        val apiResult = paymentRequestApi.getSeatPaymentRequestById(id)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun getLockerPaymentRequestById(id: Int): DomainResult<STPaymentRequestRM> {
        val apiResult = paymentRequestApi.getLockerPaymentRequestById(id)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun updateSeatPaymentRequest(id: Int, body: STPaymentRequestEdit): DomainResult<STPaymentRequestRM> {
        val apiResult = paymentRequestApi.updateSeatPaymentRequest(id, body)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun updateLockerPaymentRequest(id: Int, body: STPaymentRequestEdit): DomainResult<STPaymentRequestRM> {
        val apiResult = paymentRequestApi.updateLockerPaymentRequest(id, body)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun getStudentPaymentRequests(
        userId: Int? = null,
        status: String? = null,
        kind: String? = null,
        paymentType: String? = null
    ): DomainResult<List<STPaymentRequestRM>> {
        val targetUserId = userId ?: preferenceStorage.studentUserId.first()
        ?: return DomainResult.Failure(Throwable("User ID not found"))
        val apiResult = paymentRequestApi.getStudentPaymentRequests(targetUserId, status, kind, paymentType)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun getStudentPaymentRequestById(
        id: Int,
        userId: Int? = null,
        kind: String? = null
    ): DomainResult<STPaymentRequestRM> {
        val targetUserId = userId ?: preferenceStorage.studentUserId.first()
        ?: return DomainResult.Failure(Throwable("User ID not found"))
        val apiResult = paymentRequestApi.getStudentPaymentRequestById(id, targetUserId, kind)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun updateStudentPaymentRequestStatus(
        id: Int,
        status: String,
        userId: Int? = null,
        kind: String? = null
    ): DomainResult<STPaymentRequestRM> {
        val targetUserId = userId ?: preferenceStorage.studentUserId.first()
        ?: return DomainResult.Failure(Throwable("User ID not found"))
        val apiResult = paymentRequestApi.updateStudentPaymentRequestStatus(id, targetUserId, status, kind)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun updateStudentPaymentRequestScreenshot(
        id: Int,
        screenshotPath: String,
        userId: Int? = null,
        kind: String? = null
    ): DomainResult<STPaymentRequestRM> {
        val targetUserId = userId ?: preferenceStorage.studentUserId.first()
        ?: return DomainResult.Failure(Throwable("User ID not found"))
        val apiResult = paymentRequestApi.updateStudentPaymentRequestScreenshot(id, targetUserId, kind, screenshotPath)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun updateStudentPaymentRequest(
        id: Int,
        body: STPaymentRequestEdit,
        userId: Int? = null,
        kind: String? = null
    ): DomainResult<STPaymentRequestRM> {
        val targetUserId = userId ?: preferenceStorage.studentUserId.first()
        ?: return DomainResult.Failure(Throwable("User ID not found"))
        val apiResult = paymentRequestApi.updateStudentPaymentRequest(id, targetUserId, kind, body)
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
