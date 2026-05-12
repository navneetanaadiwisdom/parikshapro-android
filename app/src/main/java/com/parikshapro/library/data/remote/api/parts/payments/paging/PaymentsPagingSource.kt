package com.parikshapro.library.data.remote.api.parts.payments.paging

import androidx.paging.PagingSource
import androidx.paging.PagingSource.LoadParams
import androidx.paging.PagingSource.LoadResult
import androidx.paging.PagingState
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.payments.PaymentsApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.types.payments.PaymentRM


/**
 * Created by Niraj on 14/07/2025
 */
class PaymentsPagingSource (
    private val paymentsApi: PaymentsApi,

    var searchTerm: String? = null,

    var officeId: Int? = null,
    var startDate: String? = null,
    var endDate: String? = null,
    var month: Int? = null,
    var year: String? = null,
    var shiftIds: String? = null,
    private val onTotalAmountExtracted: ((Int?) -> Unit)? =  null,
    private val onDataLoaded: ((List<PaymentRM>) -> Unit)? = null,

) : PagingSource<Int, PaymentRM>() {

    companion object {
        val PAGE_SIZE = DataConstants.Pagination.PAGE_SIZE
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, PaymentRM> {
        return try {
            val page = params.key ?: 0
//            val pageSize = params.loadSize
            val apiResult = paymentsApi.searchAll( PAGE_SIZE, page,
                officeId= officeId,
                searchTerm = searchTerm,
                startDate = startDate,
                shiftIds = shiftIds,
                endDate = endDate,
                month = month,
                year = year)

            when (apiResult) {
                is ApiResult.Success -> {

                    var dataList = apiResult.data.data
//                    for (i in dataList.indices){
//                        dataList[i].rank = (i+ 1)+ (params.key?:0)
//                    }

                    if (page == 0) {
                        val totalTransactionAmount = dataList.firstOrNull()?.totalTransactionAmount
                        onTotalAmountExtracted?.invoke(totalTransactionAmount)
                    }
                    onDataLoaded?.invoke(dataList)
                    LoadResult.Page(
                        data = dataList,
                        nextKey = if (dataList.size == PAGE_SIZE) page + 1 else null,
                        prevKey = if (page == 0) null else page - 1
                    )

                }

                is ApiResult.Exception -> {

                    apiResult.throwable.printStackTrace()

                    return LoadResult.Error(
                        Throwable(apiResult.toString())
                    )
                }

                is ApiResult.Message -> {
                    return LoadResult.Error(
                        Throwable(apiResult.message)
                    )
                    //                return DomainResult.Failure(Throwable("${apiResult.message}"))

                }
            }


        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, PaymentRM>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(1)
        }
    }
}