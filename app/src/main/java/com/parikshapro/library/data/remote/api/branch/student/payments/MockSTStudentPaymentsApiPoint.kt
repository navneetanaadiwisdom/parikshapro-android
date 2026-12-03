package com.parikshapro.library.data.remote.api.branch.student.payments

import com.parikshapro.library.data.dummy.branch.student.STDummyDataPayment
import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPaymentRequestEdit
import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPendingLockerPaymentDto
import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPendingSeatPaymentDto
import com.parikshapro.library.types.branch.student.STOfficePaymentSettingRM
import com.parikshapro.library.types.branch.student.STPaymentListRM
import com.parikshapro.library.types.branch.student.STPaymentRM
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
    ): Response<List<STPendingSeatPaymentDto>> {
        return Response.success(
            STDummyDataPayment.PENDING_SEAT_PAYMENTS_LIST.map {
                STPendingSeatPaymentDto(
                    officeName = it.officeName,
                    officeId = it.officeId,
                    shiftIds = it.shiftIds,
                    shiftName = it.shiftName,
                    payableAmount = it.payableAmount,
                    seatNumber = it.seatNumber,
                    validFrom = it.validFrom,
                    validTo = it.validTo,
                    tenantId = it.tenantId,
                    paymentType = it.paymentType ?: "MONTHLY_FEE",
                    seatAllocationId = it.seatAllocationId,
                    paymentRequestId = it.paymentRequestId
                )
            }
        )
    }

    override suspend fun getPendingLockerPayments(
        emailId: String,
        dueDate: String
    ): Response<List<STPendingLockerPaymentDto>> {
        return Response.success(
            STDummyDataPayment.PENDING_LOCKER_PAYMENTS_LIST.map {
                STPendingLockerPaymentDto(
                    officeName = it.officeName,
                    officeId = it.officeId,
                    payableAmount = it.payableAmount,
                    lockerNumber = it.lockerNumber,
                    validFrom = it.validFrom,
                    validTo = it.validTo,
                    tenantId = it.tenantId,
                    paymentType = it.paymentType ?: "LOCKER_FEE",
                    lockerAllocationId = it.lockerAllocationId,
                    paymentRequestId = it.paymentRequestId
                )
            }
        )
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
        body: STPaymentRequestEdit
    ): Response<STStudentPendingPaymentRM> {
        return Response.success(STDummyDataPayment.PENDING_PAYMENT_1)
    }

    override suspend fun requestLockerPayment(
        studentId: Int,
        body: STPaymentRequestEdit
    ): Response<STStudentPendingPaymentRM> {
        return Response.success(STDummyDataPayment.PENDING_LOCKER_PAYMENT_1)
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
        return Response.success(
            STPaymentListRM(
                data = STDummyDataPayment.ST_PAYMENTS_LIST,
                totalCount = STDummyDataPayment.ST_PAYMENTS_LIST.size,
                total = 10500.0
            )
        )
    }

    override suspend fun getPaymentById(
        id: Int,
        studentId: Int
    ): Response<STPaymentRM> {
        val payment = STDummyDataPayment.ST_PAYMENTS_LIST.find { it.paymentId == id }
            ?: STDummyDataPayment.ST_PAYMENT_1.copy(paymentId = id)
        return Response.success(payment)
    }
}
