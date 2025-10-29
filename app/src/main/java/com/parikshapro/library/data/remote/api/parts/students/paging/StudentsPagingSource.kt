package com.parikshapro.library.data.remote.api.parts.students.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.students.StudentsApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.types.students.StudentRM


/**
 * Created by Niraj on 8/07/2025
 */
class StudentsPagingSource(
    private val studentsApi: StudentsApi,
    private val status: String = DataConstants.Student.STATUS_ACTIVE,

    var searchTerm: String? = null,
    var shiftIds: String? = null,
    var officeId: Int? = null,
    var seatNumber: Int? = null,
    var lockerNumber: Int? = null,
    var createdFrom: String? = null,
    var createdTo: String? = null
) : PagingSource<Int, StudentRM>() {

    companion object {
        val PAGE_SIZE = DataConstants.Pagination.PAGE_SIZE
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, StudentRM> {
        return try {
            val page = params.key ?: 0
//            val pageSize = params.loadSize
            val apiResult = studentsApi.searchAll(
                status = status,
                PAGE_SIZE,
                page,
                searchTerm = searchTerm,
                officeId = officeId,
                shiftIds = shiftIds,
                seatNumber = seatNumber,
                lockerNumber = lockerNumber,
                createdFrom = createdFrom,
                createdTo = createdTo

            )

            when (apiResult) {
                is ApiResult.Success -> {

                    var dataList = apiResult.data.data
//                    for (i in dataList.indices){
//                        dataList[i].rank = (i+ 1)+ (params.key?:0)
//                    }
                    return if (dataList.size == PAGE_SIZE) {

                        LoadResult.Page(
                            data = dataList,

                            nextKey = page + 1,
                            prevKey = null
                        )
                    } else {
                        LoadResult.Page(
                            data = dataList,
                            prevKey = if (page == 0) null else page - 1,
                            nextKey = null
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

    override fun getRefreshKey(state: PagingState<Int, StudentRM>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(1)
        }
    }
}