package com.parikshapro.library.ui.pages.shifts.list

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.seats.SeatAllocationsRepository
import com.parikshapro.library.domain.parts.shared.SharedRepository
import com.parikshapro.library.domain.parts.shifts.ShiftsRepository
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.students.args.StudentResultArg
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


/**
 * Created by Niraj on 26/06/2025
 */

data class ShiftsUiState(
    val state: Int = 0,
    val isInProgress: Boolean = false,
    val isEnabled: Boolean = true,
    val isUpdated: Boolean = false,
    val selectedOffice: OfficeRM? = null,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val eventCompleted: StateEventWithContent<Boolean> = consumed(),
)

@HiltViewModel
class ShiftsViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    val sharedRepository: SharedRepository,
    val shiftsRepository: ShiftsRepository,
    val seatAllocationsRepository: SeatAllocationsRepository,

    @ApplicationContext var context: Context,
) : ViewModel() {

    var uiState by mutableStateOf(ShiftsUiState())
        private set

    private val _pagingDataState: MutableStateFlow<PagingData<ShiftRM>> =
        MutableStateFlow(value = PagingData.empty())
    val pagingDataState: MutableStateFlow<PagingData<ShiftRM>> get() = _pagingDataState

    private var recentJob: Job? = null


//    private val refreshTrigger = MutableStateFlow(Unit)

    init {

        Timber.d("init: ..........")
        viewModelScope.launch {
            sharedRepository.selectedOfficeFlow.collect { result ->
                uiState = uiState.copy(
                    selectedOffice = result
                )


                Timber.d("Office: .......... $result")
                loadPager()

            }
        }


    }


    fun clearStates() {
        uiState = ShiftsUiState()
//        loadGamer()
    }

    fun loadStates(isUpdated: Boolean) {
        uiState = uiState.copy(
//            editResultArgs = resultArgs,
            isUpdated = isUpdated
        )
        if(isUpdated){
            loadStates()
        }
    }

    fun loadStates() {
        viewModelScope.launch {
            // loadOffice()
            loadPager()
        }
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack<Any>(
            result = getResultArgs(),
            resultKey = ShiftsResultArg.RESULT_KEY
        )

    }

    fun getResultArgs(): ShiftsResultArg? {
        return if (uiState.isUpdated) {

            Timber.d("getResultArgs: ${uiState.isUpdated}")
            ShiftsResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess,

            )
        } else {
            null
        }
    }

    fun navigateToEdit(shift: ShiftRM?) {
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsApp.ShiftEdit.route}${shift?.id ?: ""}",
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToAddOffice() {
        appNavigator.tryNavigateToInApp(
            NavDirectionsApp.OfficeEdit.route,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun delete(shift: ShiftRM) {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)

            var result = removeShift(shift)
//            uiState = uiState.copy(  isUpdated = result!=null)

            uiState = uiState.copy(isInProgress = false)
            if(result){
//                sharedRepository.reloadOffice()
                loadStates(true)
            }
        }
    }

    /* ********************************************************************
     *                              Domain
     */

    private fun loadPager() {
        var officeId = uiState.selectedOffice?.id?:return;
        recentJob?.cancel()
        recentJob = viewModelScope.launch {
//            Timber.d("SearchFriendsViewModel ${uiState.search}")
            var result = shiftsRepository.findAllPager(officeId)
            result.cachedIn(viewModelScope).collect {
                _pagingDataState.value = it
            }
        }
    }

    private suspend fun removeShift(shift: ShiftRM):  Boolean{
        var officeId = uiState.selectedOffice?.id?:return false;

        var result = shiftsRepository.delete(shift.id, officeId )
        if(result is DomainResult.Success && result.value){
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


data class ShiftsFilter(
    val officeId: String,
//    val searchQuery: String = ""
)