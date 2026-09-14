package com.parikshapro.library.data.remote.api.branch.student.payments.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.branch.student.payments.STStudentPaymentsApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.types.branch.student.STPaymentRM

/**
 * Created by Niraj Agent on 14-09-2026
 */
class STPaymentsPagingSource(
    private val paymentsApi: STStudentPaymentsApi,
    private val studentId: Int,
    private val text: String? = null,
    private val tenantId: String? = null,
    private val startDate: String? = null,
    private val endDate: String? = null,
    private val month: Int? = null,
    private val year: String? = null,
    private val onTotalAmountExtracted: ((Double) -> Unit)? = null
) : PagingSource<Int, STPaymentRM>() {

    companion object {
        const val PAGE_SIZE = DataConstants.Pagination.PAGE_SIZE
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, STPaymentRM> {
        return try {
            val page = params.key ?: 0
            val apiResult = paymentsApi.getPayments(
                studentId = studentId,
                text = text,
                page = page,
                size = PAGE_SIZE,
                tenantId = tenantId,
                startDate = startDate,
                endDate = endDate,
                month = month,
                year = year
            )

            when (apiResult) {
                is ApiResult.Success -> {
                    val data = apiResult.data.data
                    if (page == 0) {
                        onTotalAmountExtracted?.invoke(apiResult.data.total)
                    }
                    LoadResult.Page(
                        data = data,
                        prevKey = if (page == 0) null else page - 1,
                        nextKey = if (data.size == PAGE_SIZE) page + 1 else null
                    )
                }
                is ApiResult.Message -> LoadResult.Error(Throwable(apiResult.message))
                is ApiResult.Exception -> LoadResult.Error(apiResult.throwable)
            }
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, STPaymentRM>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(1)
        }
    }
}
