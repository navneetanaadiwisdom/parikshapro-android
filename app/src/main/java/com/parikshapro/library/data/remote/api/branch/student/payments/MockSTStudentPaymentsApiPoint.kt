package com.parikshapro.library.data.remote.api.branch.student.payments

import com.parikshapro.library.data.dummy.branch.student.STDummyDataPayment
import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPaymentRequest
import com.parikshapro.library.types.branch.student.STOfficePaymentSettingRM
import com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 08-09-2026
 */
class MockSTStudentPaymentsApiPoint @Inject constructor() : STStudentPaymentsApiPoint {
    override suspend fun getPendingSeatPayments(
        emailId: String,
        dueDate: String
    ): Response<List<STStudentPendingPaymentRM>> {
        return Response.success(STDummyDataPayment.PENDING_SEAT_PAYMENTS_LIST)
    }

    override suspend fun getPendingLockerPayments(
        emailId: String,
        dueDate: String
    ): Response<List<STStudentPendingPaymentRM>> {
        return Response.success(STDummyDataPayment.PENDING_LOCKER_PAYMENTS_LIST)
    }

    override suspend fun getSeatPaymentSetting(seatAllocationId: Int): Response<STOfficePaymentSettingRM> {
        return Response.success(
            STOfficePaymentSettingRM(
                seatAllocationId = seatAllocationId,
                officeId = 1,
                paymentType = "MONTHLY_FEE",
                amount = 300.0
            )
        )
    }

    override suspend fun getLockerPaymentSetting(lockerAllocationId: Int): Response<STOfficePaymentSettingRM> {
        return Response.success(
            STOfficePaymentSettingRM(
                lockerAllocationId = lockerAllocationId,
                officeId = 1,
                paymentType = "LOCKER_FEE",
                amount = 100.0
            )
        )
    }

    override suspend fun requestSeatPayment(
        studentId: Int,
        body: STPaymentRequest
    ): Response<STStudentPendingPaymentRM> {
        return Response.success(STDummyDataPayment.PENDING_PAYMENT_1)
    }

    override suspend fun requestLockerPayment(
        studentId: Int,
        body: STPaymentRequest
    ): Response<STStudentPendingPaymentRM> {
        return Response.success(STDummyDataPayment.PENDING_LOCKER_PAYMENT_1)
    }
}
