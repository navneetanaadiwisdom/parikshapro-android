package com.parikshapro.library.ui.pages.students.details

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.offices.edit.OfficeEditResultArg
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeAddressFormState
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeInfoFormState
import com.parikshapro.library.ui.pages.students.args.StudentResultArg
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
 * Created by Niraj on 11/07/2025
 */

data class StudentDetailsUiState(
    val state: Int = 0,
    val studentId: Int? = null,

//    val office: OfficeRM? = null,
    val student: StudentRM? = null,
    val isInProgress: Boolean = false,
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val editResultArgs: StudentResultArg? = null

)

@HiltViewModel
class StudentDetailsViewModel @Inject constructor(

    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
//    val gamerBySelfUseCase: GamerBySelfUseCase,
//    val mediaUploadImageUseCase: MediaUploadImageUseCase,
//    val gamerUpdateUseCase: GamerUpdateUseCase,

    @ApplicationContext var context: Context,

    savedStateHandle: SavedStateHandle,
    val studentsRepository: StudentsRepository,

    ) : ViewModel() {

    var uiState by mutableStateOf(
        StudentDetailsUiState(
            studentId = savedStateHandle.getNonBlankOrNullString(
                "id"
            )?.toIntOrNull(),
        )
    )
        private set

//
//    var officeInfoFormState = mutableStateOf(OfficeInfoFormState())
//
//    var officeAddressFormState = mutableStateOf(OfficeAddressFormState())

//    val id: String? = savedStateHandle["id"]

    init {
        observeFormChanges()

    }

    private fun observeFormChanges() {

    }

    fun loadStates(isUpdated: Boolean) {

        Timber.d("#stateLockerUpdate Student details loadState on update")
        uiState = uiState.copy(
//            editResultArgs = resultArgs,
            isUpdated = isUpdated
        )
        if(isUpdated){
            loadStates()
        }
    }

    fun loadStates() {

        Timber.d("#deallocate loadStates: ${uiState.studentId}")
        viewModelScope.launch {
            // loadEntity()
            loadEntity()

        }
    }

    fun navigateToEdit() {
        /*entity: StudentRM?*/
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsApp.StudentEdits.route}${uiState.studentId ?: ""}",
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToSeatAllocation() {

        if(uiState.student?.seatAllocation!=null &&  uiState.student?.seatAllocation?.isActive==true){
            appNavigator.tryNavigateToInApp(
                "${NavDirectionsApp.SeatAllocationEdit.route}${uiState.student?.seatAllocation?.seatAllocationId}",
                popUpToRoute = null,
                inclusive = false
            )
        }else {
            appNavigator.tryNavigateToInApp(
                "${NavDirectionsApp.SeatAllocationEdit.route}${""}?studentId=${uiState.studentId}",
                popUpToRoute = null,
                inclusive = false
            )
        }

    }

    fun navigateToLockerAllocation() {
        if(uiState.student?.lockerAllocation!=null &&  uiState.student?.lockerAllocation?.isActive==true){
            appNavigator.tryNavigateToInApp(
                "${NavDirectionsApp.LockerAllocationEdit.route}${uiState.student?.lockerAllocation?.lockerAllocationId}",
                popUpToRoute = null,
                inclusive = false
            )
        }else {
            appNavigator.tryNavigateToInApp(
                "${NavDirectionsApp.LockerAllocationEdit.route}${""}?studentId=${uiState.studentId}",
                popUpToRoute = null,
                inclusive = false
            )
        }
    }

    fun navigateToPaymentHistory() {
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsApp.PaymentHistory.route}${uiState.studentId?: ""}",
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack(
            result = getResultArgs(),
            resultKey = StudentResultArg.RESULT_KEY
        )

    }

    fun getResultArgs(): StudentResultArg? {
        return if (uiState.isUpdated) {

            Timber.d("getResultArgs: ${uiState.isUpdated}")
            StudentResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess,
                data = uiState.student,
            )
        } else {
            null
        }
    }

    fun onPopBackStack(entry: NavBackStackEntry?) {
//        var resultArgs = if (uiState.isUpdated) {
//
//            OfficeEditResultArg(
//                resultArg = UiConstants.NavigationResultArgs.resultSuccess,
//                data = uiState.student,
//            )
//        } else {
//            OfficeEditResultArg(
//                resultArg = UiConstants.NavigationResultArgs.resultCanceled,
//                data = uiState.student,
//            )
//        }
//
//        entry?.savedStateHandle?.set(OfficeEditResultArg.RESULT_KEY, resultArgs)
    }

//    fun navigateBack() {
//        appNavigator.tryNavigateBack(
//            result = getResultArgs(),
//            resultKey = OfficeEditResultArg.RESULT_KEY
//        )
//
//    }
//
//    fun getResultArgs(): OfficeEditResultArg {
//        return if (uiState.isUpdated) {
//
//            OfficeEditResultArg(
//                resultArg = UiConstants.NavigationResultArgs.resultSuccess,
//                data = uiState.office,
//            )
//        } else {
//            OfficeEditResultArg(
//                resultArg = UiConstants.NavigationResultArgs.resultCanceled,
//                data = uiState.office,
//            )
//        }
//    }


    /* ********************************************************************
    *                              Domain
    */

    private suspend fun loadEntity() {
        if (uiState.studentId == null) return;
        var result = studentsRepository.byId(uiState.studentId!!)

        if (result is DomainResult.Success) {
            Timber.d("#deallocate  loadEntity: ${result.value}")
            uiState = uiState.copy(
                student = result.value,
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
        uiState = uiState.copy()
    }

    fun triggerEventSnackbar(message: String) {
        uiState = uiState.copy(eventSnackbar = triggered(message))
    }




}