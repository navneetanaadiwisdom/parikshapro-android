package com.parikshapro.library.ui.owner.pages.dashboard.students

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.sections.students.filters.StudentFilters
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named
import kotlin.Int


/**
 * Created by Niraj on 02-08-2025
 */

data class StudentsUiState(
    val state: Int = 0,
    val isInProgress: Boolean = false,
    val filters: StudentFilters = StudentFilters(),
    val searchQuery: String = "",
//    val search: String = "",
    val isEnabled: Boolean = true,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val eventCompleted: StateEventWithContent<Boolean> = consumed(),
)

@HiltViewModel
class StudentsViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    val sharedOwnerRepository: SharedOwnerRepository,
    val studentsRepository: StudentsRepository,

    @ApplicationContext var context: Context,
) : ViewModel() {

    var uiState by mutableStateOf(StudentsUiState())
        private set

    private val _pagingDataState: MutableStateFlow<PagingData<StudentRM>> =
        MutableStateFlow(value = PagingData.empty())
    val pagingDataState: MutableStateFlow<PagingData<StudentRM>> get() = _pagingDataState

    private var recentJob: Job? = null


//    private val refreshTrigger = MutableStateFlow(Unit)

    init {

        Timber.d("init: ..........")

        loadPager()


    }


    fun loadStates() {
        viewModelScope.launch {
            // loadOffice()
            loadPager()
        }
    }

    fun navigateToEdit(entity: StudentRM?) {
        appNavigator.tryNavigateToOtherApp(
            "${NavDirectionsOwnerApp.StudentEdits.route}${entity?.id ?: ""}",
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToSeatAllocation(entity: StudentRM) {
        appNavigator.tryNavigateToOtherApp(
            "${NavDirectionsOwnerApp.SeatAllocationEdit.route}${""}?studentId=${entity.id}",
            startRoute = null,
            appRoute = UiConstants.AppRoute.ROOT,
            popUpToRoute = null,
            inclusive = false
        )

    }

    fun navigateToLockerAllocation(entity: StudentRM) {
        appNavigator.tryNavigateToOtherApp(
            "${NavDirectionsOwnerApp.LockerAllocationEdit.route}${""}?studentId=${entity.id}",
            startRoute = null,
            appRoute = UiConstants.AppRoute.ROOT,
            popUpToRoute = null,
            inclusive = false
        )

    }

    fun navigateToPaymentEdit(entity: StudentRM) {

        if(entity.lockerAllocation!=null && entity.seatAllocation==null){
            appNavigator.tryNavigateToOtherApp(
                "${NavDirectionsOwnerApp.PaymentCreateForStudent.route}${entity.id}?paymentType=${DataConstants.Payment.TYPE_LOCKER_FEE}",
                appRoute = UiConstants.AppRoute.ROOT,
                startRoute = null,
                popUpToRoute = null,
                inclusive = false
            )

            return
        }
        appNavigator.tryNavigateToOtherApp(
            "${NavDirectionsOwnerApp.PaymentCreateForStudent.route}${entity.id}",
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToDetail(entity: StudentRM) {
        appNavigator.tryNavigateToOtherApp(
            "${NavDirectionsOwnerApp.StudentDetails.route}${entity.id}",
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToAddOffice() {
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsOwnerApp.OfficeEdit.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun onFiltersChanged(filters: StudentFilters) {
//        viewModelScope.launch {

        if (!uiState.filters.isSame(filters)) {
            uiState = uiState.copy(
                filters = filters
            )
            loadStates()
        }

    }

    fun delete(entity: StudentRM) {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)

            val result = removeStudent(entity)
//            uiState = uiState.copy(  isUpdated = result!=null)
//            if (result) {
//                sharedRepository.reloadOffice()
//            }
            uiState = uiState.copy(isInProgress = false)
            if(result){
//                sharedRepository.reloadOffice()
                loadStates()
            }
        }
    }


    fun rejoin(entity: StudentRM) {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)

            val result = rejoinStudent(entity)
//            uiState = uiState.copy(  isUpdated = result!=null)
//            if (result) {
//                sharedRepository.reloadOffice()
//            }
            uiState = uiState.copy(isInProgress = false)
            if(result){
//                sharedRepository.reloadOffice()
                loadStates()
            }
        }
    }

    fun onSearchQueryChanged(searchQuery: String) {
        uiState = uiState.copy(searchQuery = searchQuery)
        loadPager() // refresh list
    }


    /* ********************************************************************
     *                              Domain
     */

    private fun loadPager() {
        recentJob?.cancel()
        recentJob = viewModelScope.launch {
//            Timber.d("SearchFriendsViewModel ${uiState.search}")
            var result = studentsRepository.searchAllPager(
                uiState.searchQuery.ifBlank { null },
                status = uiState.filters.status,

                officeId = uiState.filters.office?.id,
                shiftIds = uiState.filters.getShiftIds(),

                seatNumber = uiState.filters.seatNumber,
                lockerNumber = uiState.filters.lockerNumber,
                createdFrom = uiState.filters.dateRange.getDateFrom(),
                createdTo = uiState.filters.dateRange.getDateTo()
            )
            result.cachedIn(viewModelScope).collect {
                _pagingDataState.value = it
            }
        }
    }

    private suspend fun removeStudent(entity: StudentRM): Boolean {

        var result = studentsRepository.delete(entity.id)
        if (result is DomainResult.Success && result.value) {
            return true;
        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }

        return false

//        shiftsRepository.


    }

    private suspend fun rejoinStudent(entity: StudentRM): Boolean {

        var result = studentsRepository.rejoin(entity.id, entity)
        if (result is DomainResult.Success && result.value ) {
            return true;
        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }

        return false

//        shiftsRepository.


    }


    /*  *********************************************************
     *
     */

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }

    fun triggerEventSnackbar(message: String) {
        uiState = uiState.copy(eventSnackbar = triggered(message))
    }


}