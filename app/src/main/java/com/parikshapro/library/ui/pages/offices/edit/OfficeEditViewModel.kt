package com.parikshapro.library.ui.pages.offices.edit

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.utils.getNonBlankOrNullString
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named


/**
 * Created by Niraj on 29/06/2025
 */

data class OfficeEditUiState(
    val state: Int = 0,
    val officeId: Int? = null,

    val office: OfficeRM? = null,
    val isInProgress: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()

)

@HiltViewModel
class OfficeEditViewModel @Inject constructor(

    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
//    val gamerBySelfUseCase: GamerBySelfUseCase,
//    val mediaUploadImageUseCase: MediaUploadImageUseCase,
//    val gamerUpdateUseCase: GamerUpdateUseCase,

    @ApplicationContext var context: Context,

    var savedStateHandle: SavedStateHandle,
    val officesRepository: OfficesRepository,

    ) : ViewModel() {

    var uiState by mutableStateOf(OfficeEditUiState(officeId= savedStateHandle.getNonBlankOrNullString("id")?.toIntOrNull()))
        private set

//    val id: String? = savedStateHandle["id"]

    init {


    }

    fun loadStates() {

        Timber.d("loadStates: ${uiState.officeId} ${savedStateHandle.keys().toString()}")
        viewModelScope.launch {
            // loadOffice()
            loadOffice()
        }
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack(result = OfficeEditResultArg(
            resultArg = UiConstants.NavigationResultArgs.resultSuccess,
            data = uiState.office,
        ),
            resultKey = OfficeEditResultArg.RESULT_KEY)

    }


    /* ********************************************************************
    *                              Domain
    */

    private suspend fun loadOffice() {
        if(uiState.officeId == null) return;
        var result =  officesRepository.byId(uiState.officeId!!)

        if (result is DomainResult.Success) {
            Timber.d("loadOffice: ${result.value}")
            uiState =  uiState.copy(
                office = result.value
            )


        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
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