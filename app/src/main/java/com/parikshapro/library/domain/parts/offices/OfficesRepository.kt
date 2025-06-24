package com.parikshapro.library.domain.parts.offices

import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.parts.offices.OfficesApi
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.dashboard.DashboardRM
import com.parikshapro.library.types.offices.OfficeRM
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

    suspend fun getAll(): DomainResult<OfficeGetAllDto> {

        val apiResult = officesApi.getAll()
        if (apiResult is ApiResult.Success) {
            mOffices = apiResult.data.data;
            mOfficeTotal =  mOffices.size

            return DomainResult.Success(apiResult.data)
        } else if (apiResult is ApiResult.Exception) {
            apiResult.throwable.printStackTrace()
        } else if (apiResult is ApiResult.Message) {
            return DomainResult.Failure(Throwable("${apiResult.message}"))
        }

        return DomainResult.Failure(Throwable("some"))

    }
}