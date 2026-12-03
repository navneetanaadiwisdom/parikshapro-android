package com.parikshapro.library.data.remote.api.branch.student.payments

import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPaymentRequestEdit
import com.parikshapro.library.types.branch.student.STPaymentRequestRM
import kotlinx.coroutines.flow.first
import retrofit2.Response

/**
 * Created by Niraj Agent on 26-09-2026
 */
class STPaymentRequestApiPointDispatcher(
    private val real: STPaymentRequestApiPoint,
    private val mock: STPaymentRequestApiPoint,
    private val preferenceStorage: PreferenceStorage
) : STPaymentRequestApiPoint {

    private suspend fun isMock(): Boolean {
        return if (BuildConfig.DEBUG_OVERALL) {
            preferenceStorage.isMockMode.first() ?: true
        } else {
            false
        }
    }

    override suspend fun requestSeatPayment(
        studentId: Int,
        body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM> {
        return if (isMock()) mock.requestSeatPayment(studentId, body) else real.requestSeatPayment(studentId, body)
    }

    override suspend fun requestLockerPayment(
        studentId: Int,
        body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM> {
        return if (isMock()) mock.requestLockerPayment(studentId, body) else real.requestLockerPayment(studentId, body)
    }

    override suspend fun createRegistrationPaymentRequest(
        userId: Int,
        body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM> {
        return if (isMock()) mock.createRegistrationPaymentRequest(userId, body) else real.createRegistrationPaymentRequest(userId, body)
    }

    override suspend fun getRegistrationPaymentRequestById(id: Int): Response<STPaymentRequestRM> {
        return if (isMock()) mock.getRegistrationPaymentRequestById(id) else real.getRegistrationPaymentRequestById(id)
    }

    override suspend fun getSeatPaymentRequestById(id: Int): Response<STPaymentRequestRM> {
        return if (isMock()) mock.getSeatPaymentRequestById(id) else real.getSeatPaymentRequestById(id)
    }

    override suspend fun getLockerPaymentRequestById(id: Int): Response<STPaymentRequestRM> {
        return if (isMock()) mock.getLockerPaymentRequestById(id) else real.getLockerPaymentRequestById(id)
    }

    override suspend fun updateSeatPaymentRequest(
        id: Int,
        body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM> {
        return if (isMock()) mock.updateSeatPaymentRequest(id, body) else real.updateSeatPaymentRequest(id, body)
    }

    override suspend fun updateLockerPaymentRequest(
        id: Int,
        body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM> {
        return if (isMock()) mock.updateLockerPaymentRequest(id, body) else real.updateLockerPaymentRequest(id, body)
    }

    override suspend fun getStudentPaymentRequests(
        userId: Int,
        status: String?,
        kind: String?,
        paymentType: String?
    ): Response<List<STPaymentRequestRM>> {
        return if (isMock()) {
            mock.getStudentPaymentRequests(userId, status, kind, paymentType)
        } else {
            real.getStudentPaymentRequests(userId, status, kind, paymentType)
        }
    }

    override suspend fun getStudentPaymentRequestById(
        id: Int,
        userId: Int,
        kind: String?
    ): Response<STPaymentRequestRM> {
        return if (isMock()) mock.getStudentPaymentRequestById(id, userId, kind) else real.getStudentPaymentRequestById(id, userId, kind)
    }

    override suspend fun updateStudentPaymentRequestStatus(
        id: Int,
        userId: Int,
        status: String,
        kind: String?
    ): Response<STPaymentRequestRM> {
        return if (isMock()) {
            mock.updateStudentPaymentRequestStatus(id, userId, status, kind)
        } else {
            real.updateStudentPaymentRequestStatus(id, userId, status, kind)
        }
    }

    override suspend fun updateStudentPaymentRequestScreenshot(
        id: Int,
        userId: Int,
        kind: String?,
        screenshotPath: String
    ): Response<STPaymentRequestRM> {
        return if (isMock()) {
            mock.updateStudentPaymentRequestScreenshot(id, userId, kind, screenshotPath)
        } else {
            real.updateStudentPaymentRequestScreenshot(id, userId, kind, screenshotPath)
        }
    }

    override suspend fun updateStudentPaymentRequest(
        id: Int,
        userId: Int,
        kind: String?,
        body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM> {
        return if (isMock()) {
            mock.updateStudentPaymentRequest(id, userId, kind, body)
        } else {
            real.updateStudentPaymentRequest(id, userId, kind, body)
        }
    }
}
