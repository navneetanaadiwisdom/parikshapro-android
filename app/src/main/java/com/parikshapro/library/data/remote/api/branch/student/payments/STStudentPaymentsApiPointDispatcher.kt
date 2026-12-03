package com.parikshapro.library.data.remote.api.branch.student.payments

import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPaymentRequestEdit
import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPendingLockerPaymentDto
import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPendingSeatPaymentDto
import com.parikshapro.library.types.branch.student.STOfficePaymentSettingRM
import com.parikshapro.library.types.branch.student.STPaymentListRM
import com.parikshapro.library.types.branch.student.STPaymentRM
import com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM
import kotlinx.coroutines.flow.first
import retrofit2.Response

/**
 * Created by Niraj Agent on 08-09-2026
 */
class STStudentPaymentsApiPointDispatcher(
    private val real: STStudentPaymentsApiPoint,
    private val mock: STStudentPaymentsApiPoint,
    private val preferenceStorage: PreferenceStorage
) : STStudentPaymentsApiPoint {

    private suspend fun isMock(): Boolean {
        return if (BuildConfig.DEBUG_OVERALL) {
            preferenceStorage.isMockMode.first() ?: true
        } else {
            false
        }
    }

    override suspend fun getPendingSeatPayments(
        emailId: String,
        dueDate: String
    ): Response<List<STPendingSeatPaymentDto>> {
        return if (isMock()) mock.getPendingSeatPayments(emailId, dueDate) else real.getPendingSeatPayments(emailId, dueDate)
    }

    override suspend fun getPendingLockerPayments(
        emailId: String,
        dueDate: String
    ): Response<List<STPendingLockerPaymentDto>> {
        return if (isMock()) mock.getPendingLockerPayments(emailId, dueDate) else real.getPendingLockerPayments(emailId, dueDate)
    }

    override suspend fun getSeatPaymentSetting(seatAllocationId: Int): Response<STOfficePaymentSettingRM> {
        return if (isMock()) mock.getSeatPaymentSetting(seatAllocationId) else real.getSeatPaymentSetting(seatAllocationId)
    }

    override suspend fun getLockerPaymentSetting(lockerAllocationId: Int): Response<STOfficePaymentSettingRM> {
        return if (isMock()) mock.getLockerPaymentSetting(lockerAllocationId) else real.getLockerPaymentSetting(lockerAllocationId)
    }

    override suspend fun requestSeatPayment(
        studentId: Int,
        body: STPaymentRequestEdit
    ): Response<STStudentPendingPaymentRM> {
        return if (isMock()) mock.requestSeatPayment(studentId, body) else real.requestSeatPayment(studentId, body)
    }

    override suspend fun requestLockerPayment(
        studentId: Int,
        body: STPaymentRequestEdit
    ): Response<STStudentPendingPaymentRM> {
        return if (isMock()) mock.requestLockerPayment(studentId, body) else real.requestLockerPayment(studentId, body)
    }

    override suspend fun getPayments(
        studentId: Int,
        text: String?,
        page: Int?,
        size: Int?,
        tenantId: String?,
        startDate: String?,
        endDate: String?,
        month: Int?,
        year: String?
    ): Response<STPaymentListRM> {
        return if (isMock()) {
            mock.getPayments(studentId, text, page, size, tenantId, startDate, endDate, month, year)
        } else {
            real.getPayments(studentId, text, page, size, tenantId, startDate, endDate, month, year)
        }
    }

    override suspend fun getPaymentById(
        id: Int,
        studentId: Int
    ): Response<STPaymentRM> {
        return if (isMock()) mock.getPaymentById(id, studentId) else real.getPaymentById(id, studentId)
    }
}
