package com.parikshapro.library.domain.parts.payments

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.parikshapro.library.data.remote.api.parts.allocations.AllocationApi
import com.parikshapro.library.data.remote.api.parts.payments.PaymentsApi
import com.parikshapro.library.data.remote.api.parts.payments.dto.PaymentEditDto
import com.parikshapro.library.data.remote.api.parts.payments.paging.PaymentsPagingSource
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.allocations.AllocationRM
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.types.students.StudentRM
import kotlinx.coroutines.flow.Flow
import timber.log.Timber
import javax.inject.Inject


/**
 * Created by Niraj on 14/07/2025
 */
class PaymentsRepository @Inject constructor(
    private val paymentsApi: PaymentsApi,

    private val allocationApi: AllocationApi,
) {

    private val lastByStudentCache = mutableMapOf<Int, PaymentRM>()
    fun clearAll() {
        lastByStudentCache.clear()
    }

    suspend fun create( createDto: PaymentEditDto): DomainResult<PaymentRM> {
        val apiResult = paymentsApi.create(createDto)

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

        return DomainResult.Failure(Throwable("some"))


    }

    suspend fun lastByStudentIdPreferredType(studentId: Int, paymentType: String? = null, isLocalFirst: Boolean = false): DomainResult<PaymentRM> {
        Timber.d("lastByStudentIdPreferredType")

        val firstResult = lastByStudentId(studentId, paymentType, isLocalFirst)

        if( firstResult is DomainResult.Success || paymentType ==null){
           return  firstResult
        }

       return lastByStudentId(studentId, null, isLocalFirst)
    }

    suspend fun lastByStudentId(studentId: Int, paymentType: String? = null, isLocalFirst: Boolean = false): DomainResult<PaymentRM> {
        Timber.d("lastByStudentId")

        if(isLocalFirst && paymentType==null){
            lastByStudentCache[studentId]?.let {
                return DomainResult.Success(it)
            }
        }

        val apiResult = paymentsApi.lastByStudentId(studentId, paymentType)
        when (apiResult) {
            is ApiResult.Success -> {
                val office = apiResult.data;
                lastByStudentCache[studentId] = office
                return DomainResult.Success(office)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("some"))

    }

    fun searchAllPager(searchTerm: String? = null,
                       startDate: String? = null,
                       endDate: String? = null,
                       month: Int? = null,
                       year: String? = null,
                       onTotalAmountExtracted: ((Int?) -> Unit)? =  null): Flow<PagingData<PaymentRM>> {
        return Pager(
            config = PagingConfig(
                pageSize = PaymentsPagingSource.PAGE_SIZE
            ),
            pagingSourceFactory = { PaymentsPagingSource(paymentsApi, searchTerm= searchTerm,
                startDate = startDate,
                endDate = endDate,
                month = month,
                year = year,
                onTotalAmountExtracted) }
        ).flow
    }


    suspend fun getHistory(studentId: Int): DomainResult<List<AllocationRM>> {
        val apiResult = allocationApi.getHistory(studentId)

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

        return DomainResult.Failure(Throwable("some"))
    }

}