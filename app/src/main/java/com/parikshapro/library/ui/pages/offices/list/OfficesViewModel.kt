package com.parikshapro.library.ui.pages.offices.list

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
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.shared.SharedRepository
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.shifts.list.ShiftsResultArg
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
 * Created by Niraj on 27/06/2025
 */


data class OfficesUiState(
    val state: Int = 0,
    val isInProgress: Boolean = false,

    val isUpdated: Boolean = false,
//    val search: String = "",
    val isEnabled: Boolean = true,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val eventCompleted: StateEventWithContent<Boolean> = consumed(),
)

@HiltViewModel
class OfficesViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    val sharedRepository: SharedRepository,
    val officesRepository: OfficesRepository,

    @ApplicationContext var context: Context,
) : ViewModel() {

    var uiState by mutableStateOf(OfficesUiState())
        private set

    private val _pagingDataState: MutableStateFlow<PagingData<OfficeRM>> =
        MutableStateFlow(value = PagingData.empty())
    val pagingDataState: MutableStateFlow<PagingData<OfficeRM>> get() = _pagingDataState

    private var recentJob: Job? = null


//    private val refreshTrigger = MutableStateFlow(Unit)

    init {

        Timber.d("init: ..........")

        loadPager()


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
            resultKey = OfficesResultArg.RESULT_KEY
        )
    }

    fun getResultArgs(): OfficesResultArg? {
        return if (uiState.isUpdated) {

            Timber.d("getResultArgs: ${uiState.isUpdated}")
            OfficesResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess)
        } else {
            null
        }
    }


    fun navigateToEdit(office: OfficeRM?) {
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsApp.OfficeEdit.route}${office?.id ?: ""}",
            popUpToRoute = null,
            inclusive = false
        )

    }

    fun delete(office: OfficeRM) {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)

            val result = removeOffice(office)
//            uiState = uiState.copy(  isUpdated = result!=null)
            if (result) {
                sharedRepository.assignAlternativeOnRemove(
                    officesRepository.getAvailableOffices(),
                    office.id
                )
            }
            uiState = uiState.copy(isInProgress = false)
            loadPager()

        }
    }



    /* ********************************************************************
     *                              Domain
     */

    private fun loadPager() {
        recentJob?.cancel()
        recentJob = viewModelScope.launch {
//            Timber.d("SearchFriendsViewModel ${uiState.search}")
            var result = officesRepository.findAllPager()
            result.cachedIn(viewModelScope).collect {
                _pagingDataState.value = it
            }
        }
    }

    private suspend fun removeOffice(office: OfficeRM): Boolean {

        val result = officesRepository.delete(office.id)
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