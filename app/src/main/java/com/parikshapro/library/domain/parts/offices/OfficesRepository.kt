package com.parikshapro.library.domain.parts.offices

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.parts.offices.OfficesApi
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import com.parikshapro.library.data.remote.api.parts.offices.paging.OfficePagingSource
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.dashboard.DashboardRM
import com.parikshapro.library.types.offices.OfficeRM
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton


/**
 * Created by Niraj on 24/06/2025
 */
@Singleton
class OfficesRepository @Inject constructor(
    private val officesApi: OfficesApi,
//    private val mPreferenceStorage: PreferenceStorage,

) {


    var mOffices: List<OfficeRM> = listOf()
        private set


    var mOfficeTotal = 0

     fun findAllPager(): Flow<PagingData<OfficeRM>> {
        return Pager(
            config = PagingConfig(
                pageSize = OfficePagingSource.PAGE_SIZE
            ),
            pagingSourceFactory = { OfficePagingSource(officesApi) }
        ).flow
    }

    suspend fun getAll(): DomainResult<OfficeGetAllDto> {

        val apiResult = officesApi.getAll()
        if (apiResult is ApiResult.Success) {
            mOffices = apiResult.data.data;
            mOfficeTotal = mOffices.size

            return DomainResult.Success(apiResult.data)
        } else if (apiResult is ApiResult.Exception) {
            apiResult.throwable.printStackTrace()
        } else if (apiResult is ApiResult.Message) {
            return DomainResult.Failure(Throwable("${apiResult.message}"))
        }

        return DomainResult.Failure(Throwable("some"))

    }
}