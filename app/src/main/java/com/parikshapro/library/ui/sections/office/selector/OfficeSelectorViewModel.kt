package com.parikshapro.library.ui.sections.office.selector

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.owner.offices.OWOfficesRepository
import com.parikshapro.library.domain.owner.shared.OWMockSharedOwnerRepository
import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.types.offices.OfficeRM
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject


/**
 * Created by Niraj on 24/06/2025
 */

data class OfficeSelectorUiState(
    val state: Int = 0,
    val isInProgress: Boolean = false,

    val isEnabled: Boolean = true,
    val isGlobal: Boolean = true,
    val isMock: Boolean = false,
    val selectedOffice: OfficeRM? = null,
    val offices: List<OfficeRM> = listOf<OfficeRM>(),
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val eventCompleted: StateEventWithContent<OfficeRM?> = consumed(),
)

@HiltViewModel
class OfficeSelectorViewModel @Inject constructor(
    val sharedOwnerRepository: SharedOwnerRepository,
    val mockSharedOwnerRepository: OWMockSharedOwnerRepository,
    val officeRepository: OfficesRepository,
    val owOfficesRepository: OWOfficesRepository,
    val preferenceStorage: PreferenceStorage,

    @ApplicationContext var context: Context,
) : ViewModel() {

    var uiState by mutableStateOf(OfficeSelectorUiState())
        private set

    private val _pagingDataState: MutableStateFlow<PagingData<OfficeRM>> =
        MutableStateFlow(value = PagingData.empty())
    val pagingDataState: MutableStateFlow<PagingData<OfficeRM>> get() = _pagingDataState


    private var recentJob: Job? = null

    private var globalListenJob: Job? = null


    fun init(isGlobal: Boolean, isMock: Boolean = false, selectedOffice: OfficeRM? = null) {
        uiState = uiState.copy(isGlobal = isGlobal, isMock = isMock)

        if (isGlobal) {
            listenGlobal()

        } else {
            uiState = uiState.copy(selectedOffice = selectedOffice)
        }

        loadStates()
        
    }


    fun clearStates() {
        uiState = OfficeSelectorUiState()
//        loadGamer()
    }

    fun loadStates() {
        viewModelScope.launch {
            // loadOffice()
            Timber.d("loadStates: loadPager")
            loadPager()
        }
    }

    fun listenGlobal() {
        globalListenJob?.cancel()
        globalListenJob = null
        globalListenJob = viewModelScope.launch {
            val isMock = preferenceStorage.isMockMode.first() ?: true
            val flow = if (isMock) mockSharedOwnerRepository.selectedOfficeFlow else sharedOwnerRepository.selectedOfficeFlow
            
            flow.collect { result ->
                uiState = uiState.copy(
                    selectedOffice = result
                )

                Timber.d("Office 1: .......... $result")
            }
        }
    }

    /* private fun updateOffices(offices: List<OfficeRM>) {
         uiState = uiState.copy(
             offices = offices
         )
     }*/

    fun onSelected(office: OfficeRM?) {
        viewModelScope.launch {
            if (uiState.isGlobal && office != null) {
                val isMock = preferenceStorage.isMockMode.first() ?: true
                if (isMock) {
                    mockSharedOwnerRepository.setOfficeSelected(office)
                } else {
                    sharedOwnerRepository.setOfficeSelected(office)
                }
            }
            uiState = uiState.copy(
                selectedOffice = office,
                eventCompleted = triggered(office)
            )
        }

    }

    fun onConsumedEventCompleted() {
        uiState = uiState.copy(eventCompleted = consumed())
    }
    /* ********************************************************************
     *                              Domain
     */

    private fun loadPager() {
        recentJob?.cancel()
        recentJob = viewModelScope.launch {
            if (uiState.isMock) {
                val result = owOfficesRepository.getOffices()
                if (result is DomainResult.Success) {
                    _pagingDataState.value = PagingData.from(result.value)
                } else if (result is DomainResult.Failure) {
                    triggerEventSnackbar(result.throwable?.message ?: "Failed to load mock offices")
                }
            } else {
                val result = officeRepository.findAllPager()
                result.cachedIn(viewModelScope).collect {
                    _pagingDataState.value = it
                }
            }
        }
    }

    /*  private suspend fun loadOffice() {
          var result = officeRepository.getPreloadedList()

          if (result is DomainResult.Success) {
              Timber.d("validateTenant: ${result.value}")
              updateOffices(offices = result.value)
  //            return true

          } else {
              if (result is DomainResult.Failure) {

                  result.throwable?.printStackTrace()
  //                uiState.eventSnackbar
                  result.throwable?.message?.let { triggerEventSnackbar(it) }
              }
          }

      }*/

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
