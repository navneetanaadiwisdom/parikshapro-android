package com.parikshapro.library.data.remote.api.parts.shifts.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.offices.OfficesApi
import com.parikshapro.library.data.remote.api.parts.shifts.ShiftsApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.types.shifts.ShiftRM


/**
 * Created by Niraj on 25/06/2025
 */
class ShiftPagingSource(
    private val shiftsApi: ShiftsApi,
    private val officeId: Int
) : PagingSource<Int, ShiftRM>() {

    companion object{
        val PAGE_SIZE = DataConstants.Pagination.PAGE_SIZE
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, ShiftRM> {
        return try {
            val page = params.key ?: 0
//            val pageSize = params.loadSize
            val apiResult = shiftsApi.getAll( officeId , PAGE_SIZE, page )

            when (apiResult) {
                is ApiResult.Success -> {

                    var dataList = apiResult.data.safeData
//                    for (i in dataList.indices){
//                        dataList[i].rank = (i+ 1)+ (params.key?:0)
//                    }
                    return if (dataList.size == PAGE_SIZE) {

                        LoadResult.Page(
                            data =dataList,

                            nextKey = page + 1,
                            prevKey = null
                        )
                    } else {
                        LoadResult.Page(
                            data =dataList,
                            prevKey = if (page == 0) null else page - 1,
                            nextKey =  null
                        )
                    }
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

    override fun getRefreshKey(state: PagingState<Int, ShiftRM>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(1)
        }
    }
}