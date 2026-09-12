package com.parikshapro.library.domain.student.payments

import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.branch.student.payments.STStudentPaymentsApi
import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPaymentRequest
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.branch.student.STOfficePaymentSettingRM
import com.parikshapro.library.types.branch.student.STPaymentListRM
import com.parikshapro.library.types.branch.student.STPaymentRM
import com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM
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

    suspend fun getPendingSeatPayments(): DomainResult<List<STStudentPendingPaymentRM>> {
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

    suspend fun getPendingLockerPayments(): DomainResult<List<STStudentPendingPaymentRM>> {
        val emailId = preferenceStorage.studentEmailId.first() ?: return DomainResult.Failure(Throwable("Email not found"))
        val dueDate = UtilDate.formatQueryDate(Date())
        
        val apiResult = paymentsApi.getPendingLockerPayments(emailId, dueDate)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun getSeatPaymentSetting(seatAllocationId: Int): DomainResult<STOfficePaymentSettingRM> {
        val apiResult = paymentsApi.getSeatPaymentSetting(seatAllocationId)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun getLockerPaymentSetting(lockerAllocationId: Int): DomainResult<STOfficePaymentSettingRM> {
        val apiResult = paymentsApi.getLockerPaymentSetting(lockerAllocationId)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun requestSeatPayment(studentId: Int, body: STPaymentRequest): DomainResult<STStudentPendingPaymentRM> {
        val apiResult = paymentsApi.requestSeatPayment(studentId, body)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun requestLockerPayment(studentId: Int, body: STPaymentRequest): DomainResult<STStudentPendingPaymentRM> {
        val apiResult = paymentsApi.requestLockerPayment(studentId, body)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun getPayments(studentId: Int, text: String? = null): DomainResult<STPaymentListRM> {
        val apiResult = paymentsApi.getPayments(studentId, text)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun getPaymentById(id: Int, studentId: Int): DomainResult<STPaymentRM> {
        val apiResult = paymentsApi.getPaymentById(id, studentId)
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
