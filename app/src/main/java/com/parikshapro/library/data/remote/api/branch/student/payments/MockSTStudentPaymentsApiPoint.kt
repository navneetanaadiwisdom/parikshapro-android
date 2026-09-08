package com.parikshapro.library.data.remote.api.branch.student.payments

import com.parikshapro.library.data.dummy.branch.student.STDummyDataPayment
import com.parikshapro.library.types.branch.student.STStudentPendingSeatPaymentRM
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 08-09-2026
 */
class MockSTStudentPaymentsApiPoint @Inject constructor() : STStudentPaymentsApiPoint {
    override suspend fun getPendingSeatPayments(
        emailId: String,
        dueDate: String
    ): Response<List<STStudentPendingSeatPaymentRM>> {
        return Response.success(STDummyDataPayment.PENDING_SEAT_PAYMENTS_LIST)
    }
}
