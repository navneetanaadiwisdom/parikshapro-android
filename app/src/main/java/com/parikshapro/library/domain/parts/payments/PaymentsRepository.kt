package com.parikshapro.library.domain.parts.payments

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.parikshapro.library.data.remote.api.parts.payments.PaymentsApi
import com.parikshapro.library.data.remote.api.parts.payments.paging.PaymentsPagingSource
import com.parikshapro.library.data.remote.api.parts.shifts.ShiftsApi
import com.parikshapro.library.data.remote.api.parts.students.paging.StudentsPagingSource
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.types.students.StudentRM
import kotlinx.coroutines.flow.Flow
import timber.log.Timber
import javax.inject.Inject


/**
 * Created by Niraj on 14/07/2025
 */
class PaymentsRepository @Inject constructor(
    private val paymentsApi: PaymentsApi
) {

    private val lastByStudentCache = mutableMapOf<Int, PaymentRM>()

    suspend fun lastByStudentId(studentId: Int, isLocalFirst: Boolean = false): DomainResult<PaymentRM> {
        Timber.d("lastByStudentId")

        if(isLocalFirst){
            lastByStudentCache[studentId]?.let {
                return DomainResult.Success(it)
            }
        }

        val apiResult = paymentsApi.lastByStudentId(studentId)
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

    fun searchAllPager(): Flow<PagingData<PaymentRM>> {
        return Pager(
            config = PagingConfig(
                pageSize = PaymentsPagingSource.PAGE_SIZE
            ),
            pagingSourceFactory = { PaymentsPagingSource(paymentsApi) }
        ).flow
    }
}