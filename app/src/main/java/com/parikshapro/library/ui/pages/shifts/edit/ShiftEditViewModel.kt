package com.parikshapro.library.ui.pages.shifts.edit

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import com.parikshapro.library.domain.parts.shifts.ShiftsRepository
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.shifts.edit.forms.ShiftFormState
import com.parikshapro.library.utils.getNonBlankOrNullString
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named


/**
 * Created by Niraj on 8/07/2025
 */


data class ShiftEditUiState(
    val state: Int = 0,
    val shiftId: Int? = null,

    val shift: ShiftRM? = null,
    val office: OfficeRM? = null,
    val isInProgress: Boolean = false,
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()

)

@HiltViewModel
class ShiftEditViewModel  @Inject constructor(

    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
//    val gamerBySelfUseCase: GamerBySelfUseCase,
//    val mediaUploadImageUseCase: MediaUploadImageUseCase,
//    val gamerUpdateUseCase: GamerUpdateUseCase,

    @ApplicationContext var context: Context,

    savedStateHandle: SavedStateHandle,
    val shiftsRepository: ShiftsRepository,
    val officesRepository: OfficesRepository,
    val sharedOwnerRepository: SharedOwnerRepository,

    ) : ViewModel() {

    var uiState by mutableStateOf(
        ShiftEditUiState(
            shiftId = savedStateHandle.getNonBlankOrNullString(
                "id"
            )?.toIntOrNull()
        )
    )
        private set


    var shiftFormState = mutableStateOf(ShiftFormState())



//    val id: String? = savedStateHandle["id"]

    init {

        var officeId = savedStateHandle.getNonBlankOrNullString(
            "officeId"
        )?.toIntOrNull()

        if(officeId ==null) {
            viewModelScope.launch {
                sharedOwnerRepository.selectedOfficeFlow.collect { result ->
                    uiState = uiState.copy(
                        office = result
                    )

                    shiftFormState.value = shiftFormState.value.bindOtherShifts(
                        result?.shifts?.filter { it.id != uiState.shiftId } ?: emptyList()
                    )

                }
            }
        }else {
            viewModelScope.launch {
                loadOffice(officeId)
            }

        }
        observeFormChanges()

    }



    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { shiftFormState.value }
                .map { state ->

                    formValidate(state, uiState.shift)


                }
                .distinctUntilChanged()
                .collect { newState ->
                    shiftFormState.value = newState
                }
        }


    }

    fun formValidate(state: ShiftFormState, shift: ShiftRM?): ShiftFormState {

        val isValid =
            state.isValid()

        val isModified = state.isModified(shift) // If creating new, it's considered modified

        Timber.d("formValidate: ${isValid} ${isModified}")
        return state.copy(

            isEnabled = isValid && isModified,
//                        usernameError = usernameError
        )
    }



    fun loadStates() {

        Timber.d("loadStates: ${uiState.shiftId}")
        viewModelScope.launch {
            // loadShift()
            uiState = uiState.copy(isInProgress = true)
            loadShift()

            uiState = uiState.copy(isInProgress = false)
        }
    }

    fun onPopBackStack(entry: NavBackStackEntry?) {
        val resultArgs =getResultArgs()

           /* if (uiState.isUpdated) {

            ShiftEditResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess,
                data = uiState.shift,
            )
        } else {
            ShiftEditResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultCanceled,
                data = uiState.shift,
            )
        }*/

        entry?.savedStateHandle?.set(ShiftEditResultArg.RESULT_KEY, resultArgs)
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack(
            result = getResultArgs(),
            resultKey = ShiftEditResultArg.RESULT_KEY
        )

    }

    fun getResultArgs(): ShiftEditResultArg {
        return if (uiState.isUpdated) {

            ShiftEditResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess,
                data = uiState.shift,
            )
        } else {
            ShiftEditResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultCanceled,
                data = uiState.shift,
            )
        }
    }

    private fun bindForm(shift: ShiftRM) {

        shiftFormState.value = shiftFormState.value.bind(shift)
    }

    fun bFormSubmit() {
        viewModelScope.launch {
            var dto = shiftFormState.value.toDto()
            uiState = uiState.copy(isInProgress = true)

            var result: ShiftRM? = null
            if (uiState.shiftId != null) {
                result = updateShift(uiState.shiftId!!, dto)
            }else {
                result = createShift(dto.copy(officeId = uiState.office?.id))
            }
            uiState = uiState.copy( shift = result ?: uiState.shift,

                shiftId = result?.id?:uiState.shiftId,
                isUpdated = uiState.isUpdated || result != null)
            if(result!=null){
                sharedOwnerRepository.reloadOffice()
            }
            uiState = uiState.copy(isInProgress = false)

            result?.let {
                shiftFormState.value = formValidate(shiftFormState.value, it)
                navigateBack()
            }


        }
    }
    private fun setOffice(office: OfficeRM?) {
        Timber.d("#shiftEdit setOffice office id:  ${office?.id} ${office?.shifts}")


        uiState = uiState.copy(
            office = office
        )

        shiftFormState.value = shiftFormState.value.bindOtherShifts(
            office?.shifts?.filter { it.id != uiState.shiftId } ?: emptyList()
        )

    }


    /* ********************************************************************
    *                              Domain
    */

    private suspend fun loadOffice(officeId: Int?) {
        if (officeId != null) {

            val resultOffice =
                officesRepository.byId(officeId)

            if (resultOffice is DomainResult.Success) {
                Timber.d("ShiftEditViewModel loadOffice: ${resultOffice.value}")
                setOffice(resultOffice.value)
            } else {
                if (resultOffice is DomainResult.Failure) {
                    resultOffice.throwable?.printStackTrace()
                    resultOffice.throwable?.message?.let { triggerEventSnackbar(it) }
                }
            }
        }
    }

    private suspend fun loadShift() {
        if (uiState.shiftId == null) return;
        var result = shiftsRepository.byId(uiState.shiftId!!)

        if (result is DomainResult.Success) {
            Timber.d("loadShift: ${result.value}")
            uiState = uiState.copy(
                shift = result.value
            )
            bindForm(shift = result.value)


        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }
    }

    private suspend fun createShift( dto: ShiftEditDto): ShiftRM? {

        var result = shiftsRepository.create( dto)

        if (result is DomainResult.Success) {
            Timber.d("loadShift: ${result.value}")
//            uiState = uiState.copy(
//                office = result.value
//            )
//            updateForm(office = result.value)

            return result.value


        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }

        return null
    }


    private suspend fun updateShift(id: Int, dto: ShiftEditDto): ShiftRM? {

        var result = shiftsRepository.update(id, dto)

        if (result is DomainResult.Success) {
            Timber.d("loadShift: ${result.value}")
//            uiState = uiState.copy(
//                office = result.value
//            )
//            updateForm(office = result.value)

            return result.value


        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }

        return null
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