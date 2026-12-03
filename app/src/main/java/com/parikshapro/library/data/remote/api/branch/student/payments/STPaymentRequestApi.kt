package com.parikshapro.library.data.remote.api.branch.student.payments

import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPaymentRequestEdit
import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj Agent on 26-09-2026
 */
class STPaymentRequestApi @Inject constructor(
    private val apiPoint: STPaymentRequestApiPoint
) {

    suspend fun requestSeatPayment(studentId: Int, body: STPaymentRequestEdit) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.requestSeatPayment(studentId, body) }
    }

    suspend fun requestLockerPayment(studentId: Int, body: STPaymentRequestEdit) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.requestLockerPayment(studentId, body) }
    }

    suspend fun createRegistrationPaymentRequest(userId: Int, body: STPaymentRequestEdit) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.createRegistrationPaymentRequest(userId, body) }
    }

    suspend fun getRegistrationPaymentRequestById(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getRegistrationPaymentRequestById(id) }
    }

    suspend fun getSeatPaymentRequestById(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getSeatPaymentRequestById(id) }
    }

    suspend fun getLockerPaymentRequestById(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getLockerPaymentRequestById(id) }
    }

    suspend fun updateSeatPaymentRequest(id: Int, body: STPaymentRequestEdit) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.updateSeatPaymentRequest(id, body) }
    }

    suspend fun updateLockerPaymentRequest(id: Int, body: STPaymentRequestEdit) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.updateLockerPaymentRequest(id, body) }
    }

    suspend fun getStudentPaymentRequests(
        userId: Int,
        status: String? = null,
        kind: String? = null,
        paymentType: String? = null
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.getStudentPaymentRequests(userId, status, kind, paymentType)
        }
    }

    suspend fun getStudentPaymentRequestById(
        id: Int,
        userId: Int,
        kind: String? = null
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.getStudentPaymentRequestById(id, userId, kind)
        }
    }

    suspend fun updateStudentPaymentRequestStatus(
        id: Int,
        userId: Int,
        status: String,
        kind: String? = null
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.updateStudentPaymentRequestStatus(id, userId, status, kind)
        }
    }

    suspend fun updateStudentPaymentRequestScreenshot(
        id: Int,
        userId: Int,
        kind: String? = null,
        screenshotPath: String
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.updateStudentPaymentRequestScreenshot(id, userId, kind, screenshotPath)
        }
    }

    suspend fun updateStudentPaymentRequest(
        id: Int,
        userId: Int,
        kind: String? = null,
        body: STPaymentRequestEdit
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.updateStudentPaymentRequest(id, userId, kind, body)
        }
    }
}
