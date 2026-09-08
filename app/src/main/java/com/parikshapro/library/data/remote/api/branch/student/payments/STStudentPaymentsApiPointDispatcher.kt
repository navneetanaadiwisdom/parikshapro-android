package com.parikshapro.library.data.remote.api.branch.student.payments

import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.types.branch.student.STStudentPendingSeatPaymentRM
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
    ): Response<List<STStudentPendingSeatPaymentRM>> {
        return if (isMock()) mock.getPendingSeatPayments(emailId, dueDate) else real.getPendingSeatPayments(emailId, dueDate)
    }
}
