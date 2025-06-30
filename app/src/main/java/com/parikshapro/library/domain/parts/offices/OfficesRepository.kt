package com.parikshapro.library.domain.parts.offices

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.parikshapro.library.data.remote.api.parts.offices.OfficesApi
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import com.parikshapro.library.data.remote.api.parts.offices.paging.OfficePagingSource
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.offices.OfficeRM
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.printStackTrace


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

     suspend fun byId(id: Int): DomainResult<OfficeRM> {
        Timber.d("byId")

        val apiResult = officesApi.getById(id)
        when (apiResult) {
            is ApiResult.Success -> {
                val office = apiResult.data;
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


    suspend fun update(id: Int,  updateDto: OfficeEditDto): DomainResult<OfficeRM>{
       val apiResult = officesApi.update(id, updateDto)

        when (apiResult) {
            is ApiResult.Success -> {


                return  byId(id)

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

    fun findAllPager(): Flow<PagingData<OfficeRM>> {
        return Pager(
            config = PagingConfig(
                pageSize = OfficePagingSource.PAGE_SIZE
            ),
            pagingSourceFactory = { OfficePagingSource(officesApi) }
        ).flow
    }

    suspend fun getPreloadedList(): DomainResult<OfficeGetAllDto> {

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