package com.parikshapro.library.ui.pages.offices.edit

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeAddressFormState
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeInfoFormState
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
 * Created by Niraj on 29/06/2025
 */

data class OfficeEditUiState(
    val state: Int = 0,
    val officeId: Int? = null,
    val isCreated: Boolean = false,
    val office: OfficeRM? = null,
    val isRestrictedInfo: Boolean = false,
    val isRestrictedAddress: Boolean = false,
    val isInProgress: Boolean = false,
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()

)

@HiltViewModel
class OfficeEditViewModel @Inject constructor(

    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,

    @ApplicationContext var context: Context,

    savedStateHandle: SavedStateHandle,
    val officesRepository: OfficesRepository,
    val sharedOwnerRepository: SharedOwnerRepository,

    ) : ViewModel() {

    var uiState by mutableStateOf(
        OfficeEditUiState(
            officeId = savedStateHandle.getNonBlankOrNullString(
                "id"
            )?.toIntOrNull()
        )
    )
        private set


    var officeInfoFormState = mutableStateOf(OfficeInfoFormState())

    var officeAddressFormState = mutableStateOf(OfficeAddressFormState())

//    val id: String? = savedStateHandle["id"]

    init {
        observeFormChanges()

    }

    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { officeInfoFormState.value }
                .map { state ->

                    formValidateInfo(state, uiState.office)


                }
                .distinctUntilChanged()
                .collect { newState ->
                    officeInfoFormState.value = newState
                }
        }

        viewModelScope.launch {
            snapshotFlow { officeAddressFormState.value }
                .map { state ->

                    formValidateAddress(state, uiState.office)


                }
                .distinctUntilChanged()
                .collect { newState ->
                    officeAddressFormState.value = newState
                }
        }
    }

    fun formValidateInfo(state: OfficeInfoFormState, office: OfficeRM?): OfficeInfoFormState {

        val isValid =
            state.isValid()

        val isModified = state.isModified(office) // If creating new, it's considered modified
        Timber.d("#100 formValidateInfo ${isValid} ${isModified}")
        uiState = uiState.copy(
            isRestrictedAddress = isModified || office == null
        )
        Timber.d("#100 formValidateInfo ${uiState}")
        return state.copy(

            isEnabled = isValid && (isModified || office == null),
//                        usernameError = usernameError
        )
    }

    fun formValidateAddress(
        state: OfficeAddressFormState,
        office: OfficeRM?
    ): OfficeAddressFormState {

        val isValid =
            state.isValid()

        val isModified = state.isModified(office) // If creating new, it's considered modified

        uiState = uiState.copy(
            isRestrictedInfo = isModified
        )
//        Timber.d("#100 formValidateAddress: ${isValid} ${isModified}")

//        Timber.d("#100 formValidateAddress ${uiState}")

        return state.copy(
            isEnabled = isValid && isModified,
//                        usernameError = usernameError
        )
    }

    fun loadStates() {

//        Timber.d("loadStates: ${uiState.officeId}")
        viewModelScope.launch {
            // loadOffice()
            loadOffice()

        }
    }

    fun onPopBackStack(entry: NavBackStackEntry?) {
        var resultArgs = getResultArgs()

        entry?.savedStateHandle?.set(OfficeEditResultArg.RESULT_KEY, resultArgs)
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack(
            result = getResultArgs(),
            resultKey = OfficeEditResultArg.RESULT_KEY
        )

    }

    fun getResultArgs(): OfficeEditResultArg {
        return if (uiState.isUpdated) {

            OfficeEditResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess,
                data = uiState.office,
                isCreated = uiState.isCreated
            )
        } else {
            OfficeEditResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultCanceled,
                data = uiState.office,
                isCreated = uiState.isCreated
            )
        }
    }

    private fun bindForm(office: OfficeRM) {

        officeInfoFormState.value = officeInfoFormState.value.bind(office)
        officeAddressFormState.value = officeAddressFormState.value.bind(office)
    }

    fun bFormSubmitInfo() {
        viewModelScope.launch {
            var dto = officeInfoFormState.value.toDto()
            uiState = uiState.copy(isInProgress = true)

            val result: OfficeRM? = if (uiState.officeId != null) {
                updateOffice(uiState.officeId!!, dto)
            } else {
                createOffice(dto)
            }
            var isCreated = false
            if (uiState.officeId == null && result != null) {
                isCreated = true
                sharedOwnerRepository.assignIfNotPrevOffice(result)
            }

          /*  if (isCreated) {
                triggerEventSnackbar("New Office Created!!")
            }*/


            uiState = uiState.copy(
                isCreated = isCreated,
                office = result ?: uiState.office,
                officeId = result?.id ?: uiState.officeId,
                isUpdated = uiState.isUpdated || result != null
            )


            uiState = uiState.copy(isInProgress = false)
            result?.let {

                officeInfoFormState.value = formValidateInfo(officeInfoFormState.value, it)
                navigateBack()
            }


        }
    }

    fun bFormSubmitAddress() {
        viewModelScope.launch {

            if (uiState.officeId == null) return@launch;
            var dto = officeAddressFormState.value.toDto()
            uiState = uiState.copy(isInProgress = true)

            val result: OfficeRM? = updateOffice(uiState.officeId!!, dto)

            uiState = uiState.copy(
                office = result ?: uiState.office,
                isUpdated = uiState.isUpdated || result != null
            )


            uiState = uiState.copy(isInProgress = false)
            result?.let {
                officeAddressFormState.value = formValidateAddress(officeAddressFormState.value, it)
            }


        }
    }


    /* ********************************************************************
    *                              Domain
    */

    private suspend fun loadOffice() {
        if (uiState.officeId == null) return;
        var result = officesRepository.byId(uiState.officeId!!)

        if (result is DomainResult.Success) {
            Timber.d("loadOffice: ${result.value}")
            uiState = uiState.copy(
                office = result.value
            )
            bindForm(office = result.value)


        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }
    }

    private suspend fun createOffice(dto: OfficeEditDto): OfficeRM? {

        var result = officesRepository.create(dto)

        if (result is DomainResult.Success) {
            Timber.d("loadOffice: ${result.value}")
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


    private suspend fun updateOffice(id: Int, dto: OfficeEditDto): OfficeRM? {

        var result = officesRepository.update(id, dto)

        if (result is DomainResult.Success) {
            Timber.d("#officeState loadOffice: ${result.value}")
//            uiState = uiState.copy(
//                office = result.value
//            )
//            updateForm(office = result.value)
            sharedOwnerRepository.setOfficeSelected(office = result.value)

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