package com.parikshapro.library.data.remote.api.parts.expenses.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.expenses.ExpensesApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.types.expenses.ExpenseRM

/**
 * Created by Niraj on 20/04/2026
 */
class ExpensePagingSource(
    private val expensesApi: ExpensesApi,
    private val officeId: Int
) : PagingSource<Int, ExpenseRM>() {

    companion object {
        const val PAGE_SIZE = DataConstants.Pagination.PAGE_SIZE
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, ExpenseRM> {
        return try {
            val page = params.key ?: 0
            val apiResult = expensesApi.search(
                officeId = officeId,
                pageIndex = page,
                size = PAGE_SIZE
            )

            when (apiResult) {
                is ApiResult.Success -> {
                    val dataList = apiResult.data.data
                    LoadResult.Page(
                        data = dataList,
                        prevKey = if (page == 0) null else page - 1,
                        nextKey = if (dataList.size < PAGE_SIZE) null else page + 1
                    )
                }
                is ApiResult.Exception -> LoadResult.Error(apiResult.throwable)
                is ApiResult.Message -> LoadResult.Error(Throwable(apiResult.message))
            }
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, ExpenseRM>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(1)
        }
    }
}
