package com.parikshapro.library.ui.sections.shifts.selector

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.shared.SharedRepository
import com.parikshapro.library.domain.parts.shifts.ShiftsRepository
import com.parikshapro.library.types.shifts.ShiftRM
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


/**
 * Created by Niraj on 16-08-2025
 */
data class ShiftSelectorUiState(
    val state: Int = 0,
    val isInProgress: Boolean = false,

    val isEnabled: Boolean = true,
    val officeId: Int? = null,
    val selectedShifts: Set<ShiftRM> = emptySet(),
//    val shifts: List<ShiftRM> = listOf<ShiftRM>(),
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val eventCompleted: StateEventWithContent<List<ShiftRM>> = consumed(),
)

@HiltViewModel
class ShiftSelectorViewModel @Inject constructor(
    val shiftsRepository: ShiftsRepository,

    @ApplicationContext var context: Context,
) : ViewModel() {

    var uiState by mutableStateOf(ShiftSelectorUiState())
        private set

    private val _pagingDataState: MutableStateFlow<PagingData<ShiftRM>> =
        MutableStateFlow(value = PagingData.empty())
    val pagingDataState: MutableStateFlow<PagingData<ShiftRM>> get() = _pagingDataState


    private var recentJob: Job? = null

    init {

        Timber.d("init: ..........")
        /*viewModelScope.launch {
            sharedRepository.selectedOfficeFlow.collect { result ->
                uiState = uiState.copy(
                    selectedOffice = result
                )


                Timber.d("Office 1: .......... $result")
            }
        }*/
    }

    fun init(officeId: Int, selectedShifts: List<ShiftRM> = emptyList()) {
//        if (uiState.officeId != officeId) {
        uiState = uiState.copy(officeId = officeId, selectedShifts = selectedShifts.toSet())
        loadStates()
//        }
    }


    fun clearStates() {
        uiState = ShiftSelectorUiState()
//        loadGamer()
    }

    fun loadStates() {
        viewModelScope.launch {
            // loadOffice()
            loadPager()
        }
    }

    fun clearSelections() {
        uiState = uiState.copy(
            selectedShifts = emptySet()
        )
    }

    fun onSelected(shift: ShiftRM?, isSelected: Boolean) {
        if (shift == null) {
            return
        }

        uiState = if (isSelected) {
            uiState.copy(selectedShifts = uiState.selectedShifts.plus(shift))
        } else {
            uiState.copy(selectedShifts = uiState.selectedShifts.minus(shift))

        }

    }

    fun triggerEventComplete() {
        uiState = uiState.copy(eventCompleted = triggered(uiState.selectedShifts.toList()))
    }

    fun onConsumedEventCompleted() {
        uiState = uiState.copy(eventCompleted = consumed())
    }


    /* ********************************************************************
     *                              Domain
     */

    private fun loadPager() {
        recentJob?.cancel()
        if (uiState.officeId == null) {
            recentJob = null
            return
        }
        recentJob = viewModelScope.launch {
//            Timber.d("SearchFriendsViewModel ${uiState.search}")
            var result = shiftsRepository.findAllPager(uiState.officeId!!)
            result.cachedIn(viewModelScope).collect {
                _pagingDataState.value = it
            }
        }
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