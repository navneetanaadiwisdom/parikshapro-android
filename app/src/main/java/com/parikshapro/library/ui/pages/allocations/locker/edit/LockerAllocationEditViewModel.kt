package com.parikshapro.library.ui.pages.allocations.locker.edit

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAllocationEditDto
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAvailabilityReqDto
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAvailabilityResDto
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.lockers.LockerAllocationsRepository
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.allocations.locker.edit.forms.LockerAllocationFormState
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
 * Created by Niraj on 28-08-2025
 */

data class LockerAllocationEditUiState(
    val state: Int = 0,
    val lockerAllocationId: Int? = null,

    val lockerAllocation: LockerAllocationRM? = null,

    val office: OfficeRM? = null,

    val allocations: List<LockerAllocationRM> = emptyList(),

    val isInProgress: Boolean = false,
    val isUpdated: Boolean = false,
    val isDeleted: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()

)

@HiltViewModel
class LockerAllocationEditViewModel @Inject constructor(

    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,

    @ApplicationContext var context: Context,

    savedStateHandle: SavedStateHandle,
    val officesRepository: OfficesRepository,
    val allocationsRepository: LockerAllocationsRepository,
    val sharedOwnerRepository: SharedOwnerRepository,

    ) : ViewModel() {

    var uiState by mutableStateOf(
        LockerAllocationEditUiState(
            lockerAllocationId = savedStateHandle.getNonBlankOrNullString(
                "id"
            )?.toIntOrNull()
        )
    )
        private set


    var lockerAllocationFormState = mutableStateOf(LockerAllocationFormState())


//    val id: String? = savedStateHandle["id"]

    init {


        var lockerNumber = savedStateHandle.getNonBlankOrNullString(
            "lockerNumber"
        )?.toIntOrNull()

        var studentId = savedStateHandle.getNonBlankOrNullString(
            "studentId"
        )?.toIntOrNull()


        var officeId = savedStateHandle.getNonBlankOrNullString(
            "officeId"
        )?.toIntOrNull()
//             ?:lockerAllocationFormState.value.lockerNumber


        if (lockerNumber != null) {
            lockerAllocationFormState.value = lockerAllocationFormState.value.setInitialArgs(
                lockerNumber = lockerNumber
            )
        }

        if (studentId != null) {
            lockerAllocationFormState.value =
                lockerAllocationFormState.value.setInitialStudentIdArg(
                    studentId = studentId,

                    )
        }

        if (officeId != null) {
            lockerAllocationFormState.value = lockerAllocationFormState.value.setInitialOfficeIdArg(
                officeId = officeId,
            )

            loadOfficeAndDetails()
        }


//        Timber.d("#allocation seatAllocationFormState: ${seatAllocationFormState.value}")


        observeFormChanges()

        /* viewModelScope.launch {
             sharedRepository.selectedOfficeFlow.collect { result ->
                 uiState = uiState.copy(
                     office = result,

 //                    selectedOffice = result
                 )


                 if (lockerAllocationFormState.value.officeId == null) {
                     lockerAllocationFormState.value = lockerAllocationFormState.value.copy(
                         officeId = result?.id
                     )
                 }
                 if (result != null) {
                     loadOfficeDetails()
                 } else {
                     uiState = uiState.copy(
                         allocations = emptyList()
                     )

                 }


                 Timber.d("Office 1: .......... $result")


             }
         }*/

    }


    fun loadStates() {

        Timber.d("loadStates: ${uiState.lockerAllocationId}")
        viewModelScope.launch {
            // loadLockerAllocation()
            uiState = uiState.copy(isInProgress = true)
            loadLockerAllocation()
            loadOfficeAndDetails()
            uiState = uiState.copy(isInProgress = false)
        }
    }

    private fun loadOfficeAndDetails() {

        viewModelScope.launch {
            val officeId = lockerAllocationFormState.value.officeId
            if (officeId == null) return@launch

            loadOffice(officeId)
            loadAllocations()
        }

    }

    fun resetLockerSelections() {
        if (lockerAllocationFormState.value.initialOfficeId != null &&
            lockerAllocationFormState.value.officeId != lockerAllocationFormState.value.initialOfficeId
        ) {

            lockerAllocationFormState.value =
                lockerAllocationFormState.value.resetLockerSelections()
            Timber.d("#allocation resetLockerSelections 1: ")
            loadOfficeAndDetails()
        } else {

            Timber.d("#allocation resetLockerSelections 2: ")
            lockerAllocationFormState.value =
                lockerAllocationFormState.value.resetLockerSelections()

        }


    }


    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { lockerAllocationFormState.value }
                .map { state ->
                    formValidate(state, uiState.lockerAllocation)
                }
                .distinctUntilChanged()
                .collect { newState ->
                    lockerAllocationFormState.value = newState
                }
        }


    }

    fun formValidate(
        state: LockerAllocationFormState,
        office: LockerAllocationRM?
    ): LockerAllocationFormState {

        val isValid =
            state.isValid()

        val isModified = state.isModified(office) // If creating new, it's considered modified

        return state.copy(
            isEnabled = isValid && isModified,
            isDeleteEnabled = state.isForDelete()
//                        usernameError = usernameError
        )
    }

    fun updateOffice(office: OfficeRM?) {
        if (office?.id == uiState.office?.id) {
            return;
        }

        setOffice(office)
        if (office != null) {
            viewModelScope.launch {
                loadAllocations()
            }
        } else {
            uiState = uiState.copy(
                lockerAllocation = null
            )

//            seatAllocationFormState.value = seatAllocationFormState.value.bind(null)
        }
    }

    private fun setOffice(office: OfficeRM?) {
        Timber.d("#allocation setOffice office id:  ${office?.id} ${office?.shifts}")
        uiState = uiState.copy(
            office = office,
        )
        lockerAllocationFormState.value =
            lockerAllocationFormState.value.bindOffice(office)

        if(office?.totalLocker==null || office.totalLocker<=0){
            triggerEventSnackbar("No Locker Available!")
        }
    }


    private fun bindForm(lockerAllocation: LockerAllocationRM) {

        lockerAllocationFormState.value = lockerAllocationFormState.value.bind(lockerAllocation)
    }

    fun bFormSubmit() {
        viewModelScope.launch {
            var dto = lockerAllocationFormState.value.toDto()

            if (dto == null) {
                return@launch
            }
            uiState = uiState.copy(isInProgress = true)


            var result: LockerAllocationRM? = null
            if (uiState.lockerAllocationId != null) {
                val availabilityDto = LockerAvailabilityReqDto(
                    uiState.lockerAllocationId!!, officeId = dto.officeId,
                    lockerNumber = dto.lockerNumber
                )

                val availabilityResult = checkAvailability(availabilityDto)

                if (availabilityResult == null || availabilityResult.availability) {
                    uiState = uiState.copy(
                        isInProgress = false
                    )
                    return@launch
                }

                result = updateLockerAllocation(uiState.lockerAllocationId!!, dto)
            } else {
                result = createLockerAllocation(dto)
            }
            uiState = uiState.copy(
                isInProgress = false,
                lockerAllocation = result ?: uiState.lockerAllocation,

                isUpdated = uiState.isDeleted || result != null
            )
            result?.let {
                lockerAllocationFormState.value = formValidate(lockerAllocationFormState.value, it)
                navigateBack()
            }


        }
    }

    fun bFormDelete() {
        viewModelScope.launch {
//            var dto = lockerAllocationFormState.value.toDto()
            uiState = uiState.copy(isInProgress = true)

            var result: Boolean? = null
            if (uiState.lockerAllocationId != null) {
                result = deleteLockerAllocation(uiState.lockerAllocationId!!)
            }
            uiState = uiState.copy(
                isInProgress = false,
                isUpdated = uiState.isDeleted || result == true
            )
            result?.let {
//                lockerAllocationFormState.value = formValidate(lockerAllocationFormState.value,)
                navigateBack()
            }


        }
    }


    private fun loadOfficeDetails() {
        viewModelScope.launch {
            loadAllocations()
        }
    }

//    private fun onStudentSelected(student: StudentRM) {
//
//        if(lockerAllocationFormState.value.studentId==student.id) {
//        return;
//        }
//
//        uiState = uiState.copy(
//            lockerAllocation = student.lockerAllocation,
//            lockerAllocationId = student.lockerAllocation?.lockerAllocationId
//        )
//        bindForm(lockerAllocation = student.lockerAllocation)
//
//        viewModelScope.launch {
//            loadAllocations()
//        }
//    }

    /* ***********************************************************************8*
     *              navigation
     *
     */

    fun onPopBackStack(entry: NavBackStackEntry?) {
        var resultArgs = getResultArgs()

        entry?.savedStateHandle?.set(LockerAllocationEditResultArg.RESULT_KEY, resultArgs)
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack(
            result = getResultArgs(),
            resultKey = LockerAllocationEditResultArg.RESULT_KEY
        )

    }

    fun getResultArgs(): LockerAllocationEditResultArg {
        return if (uiState.isDeleted) {

            LockerAllocationEditResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess,
                deleted = true,
                data = null

            )
        } else if (uiState.isUpdated) {

            LockerAllocationEditResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess,
                data = uiState.lockerAllocation,

                )
        } else {
            LockerAllocationEditResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultCanceled,
                data = uiState.lockerAllocation,
            )
        }
    }
    /* ********************************************************************
    *                              Domain
    */

    private suspend fun loadOffice(officeId: Int?) {
        if (officeId != null) {

            val resultOffice =
                officesRepository.byId(officeId)

            if (resultOffice is DomainResult.Success) {
                Timber.d("PaymentCreateViewModel loadOffice: ${resultOffice.value}")
                setOffice(resultOffice.value)
            } else {
                if (resultOffice is DomainResult.Failure) {
                    resultOffice.throwable?.printStackTrace()
                    resultOffice.throwable?.message?.let { triggerEventSnackbar(it) }
                }
            }
        }
    }

    private suspend fun loadLockerAllocation() {
        if (uiState.lockerAllocationId == null) return;
        var result = allocationsRepository.byId(uiState.lockerAllocationId!!)

        if (result is DomainResult.Success) {
            Timber.d("loadLockerAllocation: ${result.value}")
            uiState = uiState.copy(
                lockerAllocation = result.value
            )
            bindForm(lockerAllocation = result.value)


        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }
    }

    private suspend fun loadAllocations() {
        var officeId = uiState.office?.id;
        if (officeId == null) return;
        var result = allocationsRepository.getAllocations(officeId)

        if (result is DomainResult.Success) {
            Timber.d("loadLockerAllocation: ${result.value}")

            uiState = uiState.copy(
                allocations = result.value
            )

        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }
    }

    private suspend fun createLockerAllocation(
        dto: LockerAllocationEditDto
    ): LockerAllocationRM? {

        var result = allocationsRepository.create(dto)

        if (result is DomainResult.Success) {
            Timber.d("createLockerAllocation: ${result.value}")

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


    private suspend fun updateLockerAllocation(
        id: Int,
        dto: LockerAllocationEditDto
    ): LockerAllocationRM? {

        var result = allocationsRepository.update(id, dto)

        if (result is DomainResult.Success) {
            Timber.d("updateLockerAllocation: ${result.value}")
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

    private suspend fun deleteLockerAllocation(
        id: Int,
    ): Boolean? {

        var result = allocationsRepository.delete(id)

        if (result is DomainResult.Success) {
            Timber.d("loadLockerAllocation: ${result.value}")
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


    private suspend fun checkAvailability(
        dto: LockerAvailabilityReqDto
    ): LockerAvailabilityResDto? {

        var result = allocationsRepository.checkAvailability(dto)

        if (result is DomainResult.Success) {
            Timber.d("createLockerAllocation: ${result.value}")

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