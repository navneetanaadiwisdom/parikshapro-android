package com.parikshapro.library.domain.parts.shared

import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.parts.auth.AuthApi
import com.parikshapro.library.data.remote.api.parts.dasboard.DashboardApi
import com.parikshapro.library.data.remote.api.parts.dasboard.dto.DashboardQueryDto
import com.parikshapro.library.data.remote.api.parts.offices.OfficesApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.dashboard.DashboardRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.subscriptions.ClientSubscriptionRM
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.lastOrNull
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton


/**
 * Created by Niraj on 24/06/2025
 */
@Singleton
class SharedRepository @Inject constructor(
    private val dashboardApi: DashboardApi,
    private val officesApi: OfficesApi,
    private val mPreferenceStorage: PreferenceStorage,
    private val appScope: CoroutineScope // injected scope

) {


//    var mDashboardDetails: DashboardRM? = null
//        private set
//




    private val _selectedOfficeFlow = MutableSharedFlow<OfficeRM?>(replay = 1)
    val selectedOfficeFlow: SharedFlow<OfficeRM?> = _selectedOfficeFlow

        var mClientSubscription: ClientSubscriptionRM? = null
        private set
    private val _clientSubscriptionFlow = MutableSharedFlow<ClientSubscriptionRM?>(replay = 1)
    val clientSubscriptionFlow: SharedFlow<ClientSubscriptionRM?> = _clientSubscriptionFlow

    //    private val _selectedOfficeIdFlow = MutableSharedFlow<Int?>(replay = 1)
//    val selectedOfficeIdFlow: SharedFlow<Int?> = _selectedOfficeIdFlow
    init {
        appScope.launch {

            loadOffice()

        }


    }
    suspend fun getUsername(): String? {
        return  mPreferenceStorage.username.first()
    }
    suspend fun getOfficeId(): Int? {
        return  mPreferenceStorage.officeId.first()
    }

    suspend fun getTenantId(): String? {
      return  mPreferenceStorage.tenantId.first()
    }

    suspend fun getUserId(): Int? {
        return  mPreferenceStorage.userId.first()
    }
    suspend fun getUserDetailId(): Int? {
        return  mPreferenceStorage.userDetailId.first()
    }

    suspend fun setOfficeSelected(office: OfficeRM?) {
        mPreferenceStorage.setDefaultOfficeId(office?.id)
//        _selectedOfficeIdFlow.emit(office?.id)
        _selectedOfficeFlow.emit(office)
    }

    suspend fun setSelectedOfficeId(officeId: Int?) {
        mPreferenceStorage.setDefaultOfficeId(officeId)
//        _selectedOfficeIdFlow.emit(officeId)
        Timber.d("setSelectedOfficeId 1: ${officeId}")


    }

    suspend fun setCurrentClientSubscription(clientSubscription: ClientSubscriptionRM?) {
//        _selectedOfficeIdFlow.emit(office?.id)
        _clientSubscriptionFlow.emit(clientSubscription)
        mClientSubscription = clientSubscription;
    }


    suspend fun dashboardDetails(queryDto: DashboardQueryDto): DomainResult<DashboardRM> {

        val apiResult = dashboardApi.details(queryDto)
        if (apiResult is ApiResult.Success) {
//            mDashboardDetails = apiResult.data

            return DomainResult.Success(apiResult.data)
        } else if (apiResult is ApiResult.Exception) {
            apiResult.throwable.printStackTrace()
        } else if (apiResult is ApiResult.Message) {
            return DomainResult.Failure(Throwable("${apiResult.message}"))
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }

    private suspend fun loadOffice() {
        var officeId = mPreferenceStorage.officeId.first()
        Timber.d("loadOffice: 1 ${officeId}")
        if (officeId == null) {
            return;

        }
        setSelectedOfficeId(officeId)
        val apiResult = officesApi.getById(officeId)
        Timber.d("loadOffice: 2")

        if (apiResult is ApiResult.Success) {

            setOfficeSelected(office = apiResult.data)

        } else if (apiResult is ApiResult.Exception) {
            apiResult.throwable.printStackTrace()
        } else if (apiResult is ApiResult.Message) {

//            return DomainResult.Failure(Throwable("${apiResult.message}"))
        }

    }

    suspend fun reloadOffice() {
        var officeId = mPreferenceStorage.officeId.first()
        Timber.d("loadOffice")
        if (officeId == null) {
            return;

        }
        val apiResult = officesApi.getById(officeId)
        if (apiResult is ApiResult.Success) {

            setOfficeSelected(office = apiResult.data)

        }
    }

    suspend fun assignIfNotPrevOffice(office: OfficeRM) {
        val officeId = mPreferenceStorage.officeId.first()
        Timber.d("loadOffice")
        if (officeId ==null) {
            setOfficeSelected(office = office)
        }


    }

    suspend fun assignAlternativeOnRemove(offices: List<OfficeRM>, removedId: Int) {
        var officeId = mPreferenceStorage.officeId.first()
        Timber.d("loadOffice")
        if (officeId != removedId) {
            return;
        }

        setOfficeSelected(office = offices.firstOrNull())
    }

    suspend fun clearAll() {

//        mDashboardDetails = null
        _selectedOfficeFlow.emit(null)
        _clientSubscriptionFlow.emit(null)
        mClientSubscription =  null

    }


}