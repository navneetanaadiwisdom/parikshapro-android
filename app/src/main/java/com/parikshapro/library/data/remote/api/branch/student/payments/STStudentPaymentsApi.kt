package com.parikshapro.library.data.remote.api.branch.student.payments

import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPaymentRequestEdit
import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj Agent on 08-09-2026
 */
class STStudentPaymentsApi @Inject constructor(
    private val apiPoint: STStudentPaymentsApiPoint
) {

    suspend fun getPendingSeatPayments(emailId: String, dueDate: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getPendingSeatPayments(emailId, dueDate) }
    }

    suspend fun getPendingLockerPayments(emailId: String, dueDate: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getPendingLockerPayments(emailId, dueDate) }
    }

    suspend fun getSeatPaymentSetting(seatAllocationId: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getSeatPaymentSetting(seatAllocationId) }
    }

    suspend fun getLockerPaymentSetting(lockerAllocationId: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getLockerPaymentSetting(lockerAllocationId) }
    }

    @Deprecated("Use STPaymentRequestApi instead")
    suspend fun requestSeatPayment(studentId: Int, body: STPaymentRequestEdit) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.requestSeatPayment(studentId, body) }
    }

    @Deprecated("Use STPaymentRequestApi instead")
    suspend fun requestLockerPayment(studentId: Int, body: STPaymentRequestEdit) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.requestLockerPayment(studentId, body) }
    }

    suspend fun getPayments(
        studentId: Int,
        text: String? = null,
        page: Int? = null,
        size: Int? = null,
        tenantId: String? = null,
        startDate: String? = null,
        endDate: String? = null,
        month: Int? = null,
        year: String? = null
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.getPayments(
                studentId,
                text,
                page,
                size,
                tenantId,
                startDate,
                endDate,
                month,
                year
            )
        }
    }

    suspend fun getPaymentById(id: Int, studentId: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getPaymentById(id, studentId) }
    }

}
