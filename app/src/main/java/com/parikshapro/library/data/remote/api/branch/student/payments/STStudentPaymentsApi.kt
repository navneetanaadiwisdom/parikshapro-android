package com.parikshapro.library.data.remote.api.branch.student.payments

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

}
