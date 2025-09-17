package com.parikshapro.library.ui.pages.allocations.seats.edit

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAllocationEditDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAvailabilityReqDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAvailabilityResDto
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.seats.SeatAllocationsRepository
import com.parikshapro.library.domain.parts.shared.SharedRepository
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.allocations.seats.edit.forms.SeatAllocationFormState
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
import kotlin.collections.mapNotNull
import kotlin.text.toIntOrNull


/**
 * Created by Niraj on 22-07-2025
 */

data class SeatAllocationEditUiState(
    val state: Int = 0,
    val seatAllocationId: Int? = null,

    val seatAllocation: SeatAllocationRM? = null,

    val office: OfficeRM? = null,
    val shifts: List<ShiftRM> = emptyList(),

    val allocations: List<SeatAllocationRM> = emptyList(),

    val isInProgress: Boolean = false,
    val isUpdated: Boolean = false,
    val isDeleted: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()

) {

}

@HiltViewModel
class SeatAllocationEditViewModel @Inject constructor(

    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
//    val gamerBySelfUseCase: GamerBySelfUseCase,
//    val mediaUploadImageUseCase: MediaUploadImageUseCase,
//    val gamerUpdateUseCase: GamerUpdateUseCase,

    @ApplicationContext var context: Context,

    savedStateHandle: SavedStateHandle,
    val allocationsRepository: SeatAllocationsRepository,
    val sharedRepository: SharedRepository,

    ) : ViewModel() {

    var uiState by mutableStateOf(
        SeatAllocationEditUiState(
            seatAllocationId = savedStateHandle.getNonBlankOrNullString(
                "id"
            )?.toIntOrNull()
        )
    )
        private set


    var seatAllocationFormState = mutableStateOf(SeatAllocationFormState())


//    val id: String? = savedStateHandle["id"]

    init {


        var selectedShiftIds = savedStateHandle.getNonBlankOrNullString(
            "shiftIds"
        )?.split(",")?.mapNotNull { id ->
            id.toIntOrNull()
        } ?: emptyList()
//            ?:seatAllocationFormState.value.selectedShiftIds


        var seatNumber = savedStateHandle.getNonBlankOrNullString(
            "seatNumber"
        )?.toIntOrNull()

        var studentId = savedStateHandle.getNonBlankOrNullString(
            "studentId"
        )?.toIntOrNull()
//             ?:seatAllocationFormState.value.seatNumber
        var officeId = savedStateHandle.getNonBlankOrNullString(
            "officeId"
        )?.toIntOrNull()

        if (seatNumber != null && selectedShiftIds.isNotEmpty()) {
            seatAllocationFormState.value = seatAllocationFormState.value.setInitialArgs(
                selectedShiftIds = selectedShiftIds,
                seatNumber = seatNumber
            )
        }

        if(studentId!=null){
            seatAllocationFormState.value = seatAllocationFormState.value.setInitialStudentIdArg(
                studentId = studentId,

            )
        }


        if(officeId!=null){
            seatAllocationFormState.value = seatAllocationFormState.value.copy(
                officeId = officeId,
            )
        }




        observeFormChanges()

        viewModelScope.launch {
            sharedRepository.selectedOfficeFlow.collect { result ->
                uiState = uiState.copy(
                    shifts = result?.shifts ?: emptyList(),
                    office = result,

//                    selectedOffice = result
                )


                if (seatAllocationFormState.value.officeId == null) {
                    seatAllocationFormState.value = seatAllocationFormState.value.copy(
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
        }

    }


    fun loadStates() {

        Timber.d("loadStates: ${uiState.seatAllocationId}")
        viewModelScope.launch {
            // loadSeatAllocation()
            uiState = uiState.copy(isInProgress = true)
            loadSeatAllocation()

            uiState = uiState.copy(isInProgress = false)
        }
    }


    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { seatAllocationFormState.value }
                .map { state ->

                    formValidate(state, uiState.seatAllocation)


                }
                .distinctUntilChanged()
                .collect { newState ->
                    seatAllocationFormState.value = newState
                }
        }


    }

    fun formValidate(
        state: SeatAllocationFormState,
        office: SeatAllocationRM?
    ): SeatAllocationFormState {

        val isValid =
            state.isValid()

        val isModified = state.isModified(office) // If creating new, it's considered modified

        return state.copy(

            isEnabled = isValid && isModified,
            isDeleteEnabled = state.isForDelete()
//                        usernameError = usernameError
        )
    }


    private fun bindForm(seatAllocation: SeatAllocationRM) {

        seatAllocationFormState.value = seatAllocationFormState.value.bind(seatAllocation)
    }

    fun bFormSubmit() {
        viewModelScope.launch {
            var dto = seatAllocationFormState.value.toDto()

            if (dto == null) {
                return@launch
            }
            uiState = uiState.copy(isInProgress = true)


            var result: SeatAllocationRM? = null
            if (uiState.seatAllocationId != null) {
                val availabilityDto = SeatAvailabilityReqDto(
                    uiState.seatAllocationId!!, officeId = dto.officeId,
                    seatNumber = dto.seatNumber,
                    shiftIds = seatAllocationFormState.value.selectedShiftIds
                )

                val availabilityResult = checkAvailability(availabilityDto)

                if (availabilityResult == null) {
                    uiState = uiState.copy(
                        isInProgress = false
                    )
                    return@launch
                }

                result = updateSeatAllocation(uiState.seatAllocationId!!, dto)
            } else {
                result = createSeatAllocation(dto)
            }
            uiState = uiState.copy(
                isInProgress = false,
                seatAllocation = result ?: uiState.seatAllocation,

                isUpdated = uiState.isDeleted || result != null
            )
            result?.let {
                seatAllocationFormState.value = formValidate(seatAllocationFormState.value, it)
                navigateBack()
            }


        }
    }

    fun bFormDelete() {
        viewModelScope.launch {
//            var dto = seatAllocationFormState.value.toDto()
            uiState = uiState.copy(isInProgress = true)

            var result: Boolean? = null
            if (uiState.seatAllocationId != null) {
                result = deleteSeatAllocation(uiState.seatAllocationId!!)
            }
            uiState = uiState.copy(
                isInProgress = false,
                isUpdated = uiState.isDeleted || result == true
            )
            result?.let {
//                seatAllocationFormState.value = formValidate(seatAllocationFormState.value,)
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
//        if(seatAllocationFormState.value.studentId==student.id) {
//        return;
//        }
//
//        uiState = uiState.copy(
//            seatAllocation = student.seatAllocation,
//            seatAllocationId = student.seatAllocation?.seatAllocationId
//        )
//        bindForm(seatAllocation = student.seatAllocation)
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

        entry?.savedStateHandle?.set(SeatAllocationEditResultArg.RESULT_KEY, resultArgs)
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack(
            result = getResultArgs(),
            resultKey = SeatAllocationEditResultArg.RESULT_KEY
        )

    }

    fun getResultArgs(): SeatAllocationEditResultArg {
        return if (uiState.isDeleted) {

            SeatAllocationEditResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess,
                deleted = true,
                data = null

            )
        } else if (uiState.isUpdated) {

            SeatAllocationEditResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess,
                data = uiState.seatAllocation,

                )
        } else {
            SeatAllocationEditResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultCanceled,
                data = uiState.seatAllocation,
            )
        }
    }
    /* ********************************************************************
    *                              Domain
    */

    private suspend fun loadSeatAllocation() {
        if (uiState.seatAllocationId == null) return;
        var result = allocationsRepository.byId(uiState.seatAllocationId!!)

        if (result is DomainResult.Success) {
            Timber.d("loadSeatAllocation: ${result.value}")
            uiState = uiState.copy(
                seatAllocation = result.value
            )
            bindForm(seatAllocation = result.value)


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
            Timber.d("loadSeatAllocation: ${result.value}")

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

    private suspend fun createSeatAllocation(
        dto: SeatAllocationEditDto
    ): SeatAllocationRM? {

        var result = allocationsRepository.create(dto)

        if (result is DomainResult.Success) {
            Timber.d("createSeatAllocation: ${result.value}")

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


    private suspend fun updateSeatAllocation(
        id: Int,
        dto: SeatAllocationEditDto
    ): SeatAllocationRM? {

        var result = allocationsRepository.update(id, dto)

        if (result is DomainResult.Success) {
            Timber.d("updateSeatAllocation: ${result.value}")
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

    private suspend fun deleteSeatAllocation(
        id: Int,
    ): Boolean? {

        var result = allocationsRepository.delete(id)

        if (result is DomainResult.Success) {
            Timber.d("loadSeatAllocation: ${result.value}")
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
        dto: SeatAvailabilityReqDto
    ): SeatAvailabilityResDto? {

        var result = allocationsRepository.checkAvailability(dto)

        if (result is DomainResult.Success) {
            Timber.d("createSeatAllocation: ${result.value}")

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