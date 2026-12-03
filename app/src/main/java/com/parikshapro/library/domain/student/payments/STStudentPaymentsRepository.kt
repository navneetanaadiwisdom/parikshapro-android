package com.parikshapro.library.domain.student.payments

import com.parikshapro.library.data.local.datastore.PreferenceStorage
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.parikshapro.library.data.remote.api.branch.student.payments.STStudentPaymentsApi
import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPaymentRequestEdit
import com.parikshapro.library.data.remote.api.branch.student.payments.paging.STPaymentsPagingSource
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.branch.student.STOfficePaymentSettingRM
import com.parikshapro.library.types.branch.student.STPaymentListRM
import com.parikshapro.library.types.branch.student.STPaymentRM
import com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM
import com.parikshapro.library.utils.UtilDate
import kotlinx.coroutines.flow.Flow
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
            is ApiResult.Success -> DomainResult.Success(apiResult.data.map { it.toRM() })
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
            is ApiResult.Success -> DomainResult.Success(apiResult.data.map { it.toRM() })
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

    @Deprecated("Use STPaymentRequestRepository instead")
    suspend fun requestSeatPayment(studentId: Int, body: STPaymentRequestEdit): DomainResult<STStudentPendingPaymentRM> {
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

    @Deprecated("Use STPaymentRequestRepository instead")
    suspend fun requestLockerPayment(studentId: Int, body: STPaymentRequestEdit): DomainResult<STStudentPendingPaymentRM> {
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

    fun getPaymentsPager(
        studentId: Int,
        text: String? = null,
        tenantId: String? = null,
        startDate: String? = null,
        endDate: String? = null,
        month: Int? = null,
        year: String? = null,
        onTotalAmountExtracted: ((Double) -> Unit)? = null
    ): Flow<PagingData<STPaymentRM>> {
        return Pager(
            config = PagingConfig(pageSize = STPaymentsPagingSource.PAGE_SIZE),
            pagingSourceFactory = {
                STPaymentsPagingSource(
                    paymentsApi = paymentsApi,
                    studentId = studentId,
                    text = text,
                    tenantId = tenantId,
                    startDate = startDate,
                    endDate = endDate,
                    month = month,
                    year = year,
                    onTotalAmountExtracted = onTotalAmountExtracted
                )
            }
        ).flow
    }
}
