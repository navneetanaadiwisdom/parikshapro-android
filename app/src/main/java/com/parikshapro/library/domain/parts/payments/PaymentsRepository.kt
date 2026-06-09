package com.parikshapro.library.domain.parts.payments

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.parikshapro.library.data.remote.api.parts.allocations.AllocationApi
import com.parikshapro.library.data.remote.api.parts.dasboard.DashboardApi
import com.parikshapro.library.data.remote.api.parts.dasboard.dto.StudentPendingPaymentGetAllDto
import com.parikshapro.library.data.remote.api.parts.dasboard.paging.StudentsLockerPendingPaymentPagingSource
import com.parikshapro.library.data.remote.api.parts.dasboard.paging.StudentsPendingPaymentPagingSource
import com.parikshapro.library.data.remote.api.parts.payments.PaymentsApi
import com.parikshapro.library.data.remote.api.parts.payments.dto.PaymentEditDto
import com.parikshapro.library.data.remote.api.parts.payments.paging.PaymentsPagingSource
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.allocations.PaymentHistoryRM
import com.parikshapro.library.types.dashboard.StudentPendingPaymentRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.utils.UtilDate
import kotlinx.coroutines.flow.Flow
import timber.log.Timber
import java.util.Calendar
import javax.inject.Inject
import javax.inject.Singleton


/**
 * Created by Niraj on 14/07/2025
 */
@Singleton
class PaymentsRepository @Inject constructor(
    private val paymentsApi: PaymentsApi,

    private val dashboardApi: DashboardApi,
    private val allocationApi: AllocationApi,
) {

    private val lastByStudentCache = mutableMapOf<Int, PaymentRM>()
    private val paymentCache = mutableMapOf<Int, PaymentRM>()
    private val historyByStudentCache = mutableMapOf<Int, List<PaymentHistoryRM>>()
    fun clearAll() {
        lastByStudentCache.clear()
        paymentCache.clear()
        historyByStudentCache.clear()
    }

    suspend fun byId(id: Int, isLocalFirst: Boolean = true): DomainResult<PaymentRM> {
        if (isLocalFirst) {
            paymentCache[id]?.let {
                return DomainResult.Success(it)
            }
        }

        /*
        // TEMPORARY: NO API IMPLEMENTED YET
        val apiResult = paymentsApi.getById(id)
        return when (apiResult) {
            is ApiResult.Success -> {
                val payment = apiResult.data
                paymentCache[payment.paymentId] = payment
                DomainResult.Success(payment)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
            is ApiResult.Exception -> DomainResult.Failure(apiResult.throwable)
        }
        */
        return DomainResult.Failure(Throwable("Payment not found in cache (Temporary logic)"))
    }

    suspend fun create(createDto: PaymentEditDto): DomainResult<PaymentRM> {
        val apiResult = paymentsApi.create(createDto)

        when (apiResult) {
            is ApiResult.Success -> {
                val payment = apiResult.data
                paymentCache[payment.paymentId] = payment
                return DomainResult.Success(payment)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))


    }

    suspend fun update(id: Int, editDto: PaymentEditDto): DomainResult<PaymentRM> {
        val apiResult = paymentsApi.update(id, editDto)

        when (apiResult) {
            is ApiResult.Success -> {
                val payment = apiResult.data
                paymentCache[payment.paymentId] = payment
                return DomainResult.Success(payment)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))
    }

    suspend fun lastByStudentIdPreferredType(
        studentId: Int,
        paymentType: String? = null,
        isLocalFirst: Boolean = false
    ): DomainResult<PaymentRM> {
        Timber.d("lastByStudentIdPreferredType")

        val firstResult = lastByStudentId(studentId, paymentType, isLocalFirst)

        if (firstResult is DomainResult.Success || paymentType == null) {
            return firstResult
        }

        return lastByStudentId(studentId, null, isLocalFirst)
    }

    suspend fun lastByStudentId(
        studentId: Int,
        paymentType: String? = null,
        isLocalFirst: Boolean = false
    ): DomainResult<PaymentRM> {
        Timber.d("lastByStudentId")

        if (isLocalFirst && paymentType == null) {
            lastByStudentCache[studentId]?.let {
                return DomainResult.Success(it)
            }
        }

        val apiResult = paymentsApi.lastByStudentId(studentId, paymentType)
        when (apiResult) {
            is ApiResult.Success -> {
                val payment = apiResult.data;
                lastByStudentCache[studentId] = payment
                paymentCache[payment.paymentId] = payment
                return DomainResult.Success(payment)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }

    fun searchAllPager(
        searchTerm: String? = null,
         officeId: Int? = null,
        startDate: String? = null,
        endDate: String? = null,
        month: Int? = null,
        year: String? = null,
        shiftIds: String? = null,
        onTotalAmountExtracted: ((Int?) -> Unit)? = null
    ): Flow<PagingData<PaymentRM>> {
        return Pager(
            config = PagingConfig(
                pageSize = PaymentsPagingSource.PAGE_SIZE
            ),
            pagingSourceFactory = {
                PaymentsPagingSource(
                    paymentsApi, searchTerm = searchTerm,
                    officeId =   officeId,
                    startDate = startDate,
                    endDate = endDate,
                    month = month,
                    year = year,
                    onTotalAmountExtracted = onTotalAmountExtracted,
                    shiftIds = shiftIds,
                    onDataLoaded = { list ->
                        list.forEach { paymentCache[it.paymentId] = it }
                    }
                )
            }
        ).flow
    }
    suspend fun getHistoryById(studentId: Int, paymentHistoryId: Int): DomainResult<PaymentHistoryRM> {
        var history = historyByStudentCache[studentId]?.firstOrNull{
            it.id == paymentHistoryId
        }
        if(history!=null){
            return  DomainResult.Success( history)
        }

        var result = getHistory(studentId)

        if(result is DomainResult.Success){
           history = result.value.firstOrNull{
                it.id == paymentHistoryId
            }
            if(history!=null){
                return  DomainResult.Success( history)
            }
        }else {
            return DomainResult.Failure((result as DomainResult.Failure).throwable);
        }



        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))
    }

    suspend fun getHistory(studentId: Int): DomainResult<List<PaymentHistoryRM>> {
        val apiResult = allocationApi.getHistory(studentId)

        when (apiResult) {
            is ApiResult.Success -> {
                historyByStudentCache.put(studentId, apiResult.data)
                return DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))
    }


    fun searchStudentsPendingAllPager(
        dueDate: String =  UtilDate.formatUtc(Calendar.getInstance().time),
        officeId: Int? = null,
    ): Flow<PagingData<StudentPendingPaymentRM>> {
        return Pager(
            config = PagingConfig(
                pageSize = StudentsPendingPaymentPagingSource.PAGE_SIZE
            ),
            pagingSourceFactory = {
                StudentsPendingPaymentPagingSource(
                    dashboardApi,
                    dueDate = dueDate,
                    officeId = officeId
                )
            }
        ).flow
    }

    fun searchStudentsLockerPendingAllPager(
        dueDate: String =  UtilDate.formatUtc(Calendar.getInstance().time),
        officeId: Int? = null,
    ): Flow<PagingData<StudentPendingPaymentRM>> {
        return Pager(
            config = PagingConfig(
                pageSize = StudentsLockerPendingPaymentPagingSource.PAGE_SIZE
            ),
            pagingSourceFactory = {
                StudentsLockerPendingPaymentPagingSource(
                    dashboardApi,
                    dueDate = dueDate,
                    officeId = officeId
                )
            }
        ).flow
    }

    suspend fun getStudentsPendingFirstPage(
        dueDate: String = UtilDate.formatJsDate(UtilDate.getUpcomingDueDate()),
        officeId: Int? = null
    ): DomainResult<StudentPendingPaymentGetAllDto> {

        val apiResult = dashboardApi.pendingPayments(page = 0, dueDate = dueDate, officeId = officeId)
        when (apiResult) {
            is ApiResult.Success -> {
                return DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

       /* val officesResult = getPreloadedList(true)
        if (officesResult is DomainResult.Success) {
            return officesResult.value
        }
        return emptyList()*/
    }

    suspend fun getStudentsLockerPendingFirstPage(
        dueDate: String = UtilDate.formatJsDate(UtilDate.getUpcomingDueDate()),
        officeId: Int? = null
    ): DomainResult<StudentPendingPaymentGetAllDto> {

        val apiResult = dashboardApi.lockerPendingPayments(page = 0, dueDate = dueDate, officeId = officeId)
        when (apiResult) {
            is ApiResult.Success -> {
                return DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

        /* val officesResult = getPreloadedList(true)
         if (officesResult is DomainResult.Success) {
             return officesResult.value
         }
         return emptyList()*/
    }

    /**
     *  message
     *
     */

    fun getShareableMessageForPending(
        pendingPayment: StudentPendingPaymentRM,
        student: StudentRM,
        purpose: String
    ): String {
        var breakdown = "Dear ${student.getFullName()},\n\n"

        breakdown += "This is a friendly reminder about ${purpose} pending payment.\n\n"

        breakdown += "*Allocation Details:*\n"
        breakdown += "- Office: ${pendingPayment.officeName}\n"
        if (pendingPayment.seatNumber != null) {
            breakdown += "- Seat No: ${pendingPayment.seatNumber}\n"
        }
        if (pendingPayment.lockerNumber != null) {
            breakdown += "- Locker No: ${pendingPayment.lockerNumber}\n"
        }
        breakdown += "\n"

        breakdown += "*Payment Details:*\n"
        breakdown += "- Due Amount: ${pendingPayment.amountDueFormatted}\n"
        breakdown += "- Due Date: ${pendingPayment.dueDateDisplayFull}\n"

        breakdown += "\n"

        breakdown += "Please make the payment at your earliest convenience.\n\n"

        breakdown += "Thank you for your cooperation!\n\n"

        breakdown += "Best regards,\n"
        breakdown += "Library Management Team\n"

        return breakdown
    }
}