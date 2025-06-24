package com.parikshapro.library.domain.parts.shared

import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.parts.auth.AuthApi
import com.parikshapro.library.data.remote.api.parts.dasboard.DashboardApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.dashboard.DashboardRM
import com.parikshapro.library.types.offices.OfficeRM
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import javax.inject.Inject
import javax.inject.Singleton


/**
 * Created by Niraj on 24/06/2025
 */
@Singleton
class SharedRepository @Inject constructor(
    private val dashboardApi: DashboardApi,
    private val mPreferenceStorage: PreferenceStorage,

    ) {


    var mDashboardDetails: DashboardRM? = null
        private set



    private val _selectedOfficeFlow = MutableSharedFlow<OfficeRM?>()
    val selectedOfficeFlow: SharedFlow<OfficeRM?> = _selectedOfficeFlow


    suspend fun setOfficeSelected(office: OfficeRM?){
        _selectedOfficeFlow.emit(office)
    }



    suspend fun dashboardDetails(): DomainResult<DashboardRM> {

        val apiResult = dashboardApi.details()
        if (apiResult is ApiResult.Success) {
            mDashboardDetails = apiResult.data

            return DomainResult.Success(apiResult.data)
        } else if (apiResult is ApiResult.Exception) {
            apiResult.throwable.printStackTrace()
        } else if (apiResult is ApiResult.Message) {
            return DomainResult.Failure(Throwable("${apiResult.message}"))
        }

        return DomainResult.Failure(Throwable("some"))

    }
}