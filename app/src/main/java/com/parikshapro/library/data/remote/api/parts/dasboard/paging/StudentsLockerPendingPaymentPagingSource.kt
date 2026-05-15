package com.parikshapro.library.data.remote.api.parts.dasboard.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.dasboard.DashboardApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.types.dashboard.StudentPendingPaymentRM
import com.parikshapro.library.utils.UtilDate
import java.util.Calendar


/**
 * Created by Niraj on 31-08-2025
 */
class StudentsLockerPendingPaymentPagingSource(
    private val dashboardApi: DashboardApi,
    var dueDate: String,
    var officeId: Int? = null,
) : PagingSource<Int, StudentPendingPaymentRM>() {

    companion object {
        const val PAGE_SIZE = DataConstants.Pagination.PAGE_SIZE
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, StudentPendingPaymentRM> {
        return try {
            val page = params.key ?: 0
//            val pageSize = params.loadSize
            val apiResult = dashboardApi.lockerPendingPayments(
                PAGE_SIZE, page,
                dueDate = dueDate,
                officeId = officeId,
            )

            when (apiResult) {
                is ApiResult.Success -> {

                    var dataList = apiResult.data.data
//                    for (i in dataList.indices){
//                        dataList[i].rank = (i+ 1)+ (params.key?:0)
//                    }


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

    override fun getRefreshKey(state: PagingState<Int, StudentPendingPaymentRM>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(1)
        }
    }
}