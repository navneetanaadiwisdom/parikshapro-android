package com.parikshapro.library.domain.owner.shared

import com.parikshapro.library.data.dummy.branch.owner.OWDummyDataOffice
import com.parikshapro.library.data.remote.api.parts.dasboard.dto.DashboardQueryDto
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.dashboard.DashboardRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.subscriptions.ClientSubscriptionRM
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 28-08-2026
 */
@Singleton
class OWMockSharedOwnerRepository @Inject constructor() {

    private val _selectedOfficeFlow = MutableSharedFlow<OfficeRM?>(replay = 1)
    val selectedOfficeFlow: SharedFlow<OfficeRM?> = _selectedOfficeFlow

    private val _clientSubscriptionFlow = MutableSharedFlow<ClientSubscriptionRM?>(replay = 1)
    val clientSubscriptionFlow: SharedFlow<ClientSubscriptionRM?> = _clientSubscriptionFlow

    var mClientSubscription: ClientSubscriptionRM? = null
        private set

    init {
        _selectedOfficeFlow.tryEmit(OWDummyDataOffice.OFFICE)
    }

    suspend fun getUsername(): String? = "mock_owner"

    suspend fun getOfficeId(): Int? = OWDummyDataOffice.OFFICE.id

    suspend fun getTenantId(): String? = "priya"

    suspend fun getUserId(): Int? = 1459

    suspend fun getUserDetailId(): Int? = 1

    suspend fun setOfficeSelected(office: OfficeRM?) {
        _selectedOfficeFlow.emit(office)
    }

    suspend fun setSelectedOfficeId(officeId: Int?) {
        // Mock doesn't need to persist to preference storage usually, 
        // but can emit to flow if we want to simulate selection
        val office = OWDummyDataOffice.OFFICES.find { it.id == officeId }
        _selectedOfficeFlow.emit(office)
    }

    suspend fun setCurrentClientSubscription(clientSubscription: ClientSubscriptionRM?) {
        _clientSubscriptionFlow.emit(clientSubscription)
        mClientSubscription = clientSubscription
    }

    suspend fun dashboardDetails(queryDto: DashboardQueryDto): DomainResult<DashboardRM> {
        return DomainResult.Success(
            DashboardRM(
                payment = 15000.0,
                registeredStudent = 120,
                deregisteredStudent = 5,
                vacantSeat = 30,
                allocatedSeat = 120,
                totalSeat = 150,
                joiningStudents = 10,
                leftStudents = 2
            )
        )
    }

    suspend fun reloadOffice() {
        _selectedOfficeFlow.emit(OWDummyDataOffice.OFFICE)
    }

    suspend fun assignIfNotPrevOffice(office: OfficeRM) {
        _selectedOfficeFlow.emit(office)
    }

    suspend fun assignAlternativeOnRemove(offices: List<OfficeRM>, removedId: Int) {
        _selectedOfficeFlow.emit(offices.firstOrNull())
    }

    suspend fun clearAll() {
        _selectedOfficeFlow.emit(null)
        _clientSubscriptionFlow.emit(null)
        mClientSubscription = null
    }
}
