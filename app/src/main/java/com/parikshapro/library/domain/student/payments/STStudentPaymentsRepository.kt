package com.parikshapro.library.domain.student.payments

import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.branch.student.payments.STStudentPaymentsApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.branch.student.STStudentPendingSeatPaymentRM
import com.parikshapro.library.utils.UtilDate
import kotlinx.coroutines.flow.first
import java.util.Date
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 08-09-2026
 */
@Singleton
class STStudentPaymentsRepository @Inject constructor(
    private val paymentsApi: STStudentPaymentsApi,
    private val preferenceStorage: PreferenceStorage
) {

    suspend fun getPendingSeatPayments(): DomainResult<List<STStudentPendingSeatPaymentRM>> {
        val emailId = preferenceStorage.studentEmailId.first() ?: return DomainResult.Failure(Throwable("Email not found"))
        val dueDate = UtilDate.formatQueryDate(Date())
        
        val apiResult = paymentsApi.getPendingSeatPayments(emailId, dueDate)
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
