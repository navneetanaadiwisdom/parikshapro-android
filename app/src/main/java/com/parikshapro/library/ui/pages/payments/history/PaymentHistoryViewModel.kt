package com.parikshapro.library.ui.pages.payments.history

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.payments.PaymentsRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.types.allocations.PaymentHistoryRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.nav.owner.NavDirectionsOwnerApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.utils.getNonBlankOrNullString
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named


/**
 * Created by Niraj on 24-08-2025
 */


data class PaymentHistoryUiState(
    val state: Int = 0,
    val isInProgress: Boolean = false,
    val isEnabled: Boolean = true,
    val studentId: Int? = null,
    val allocations: List<PaymentHistoryRM> = listOf<PaymentHistoryRM>(),
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val eventCompleted: StateEventWithContent<Boolean> = consumed(),
)

@HiltViewModel
class PaymentHistoryViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    val paymentsRepository: PaymentsRepository,
    val studentRepository: StudentsRepository,

    @ApplicationContext var context: Context,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    /*var uiState by mutableStateOf(PaymentHistoryUiState())
        private set*/

    var uiState by mutableStateOf(
        PaymentHistoryUiState(
            studentId = savedStateHandle.getNonBlankOrNullString(
                "studentId"
            )?.toIntOrNull(),
        )
    )
        private set

    private var recentJob: Job? = null

    init {

        Timber.d("init: ..........")
        viewModelScope.launch {
//            sharedRepository.selectedStudentFlow.collect { result ->
//                uiState = uiState.copy(
//                    selectedStudent = result
//                )
//
//
//                Timber.d("Office 1: .......... $result")
//            }
        }
    }


    fun clearStates() {
        uiState = PaymentHistoryUiState()
//        loadGamer()
    }

    fun loadStates() {

        viewModelScope.launch {
            // loadOffice()
           loadAllocated()

        }
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack<Any>(

        )

    }

    fun navigateToReceipt(paymentHistory: PaymentHistoryRM) {
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsOwnerApp.PaymentReceipt.route}${paymentHistory.studentId}/${paymentHistory.id}",
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToEdit(paymentHistory: PaymentHistoryRM) {
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsOwnerApp.PaymentEdit.route}${paymentHistory.paymentId}?studentId=${paymentHistory.studentId}",
            popUpToRoute = null,
            inclusive = false
        )
    }

    private fun updateOffices(students: List<StudentRM>) {
        /* uiState = uiState.copy(
             students = students
         )*/
    }



    /* ********************************************************************
     *                              Domain
     */



    private suspend fun loadAllocated() {
        if(uiState.studentId==null)return
        var studentsResult = paymentsRepository.getHistory(uiState.studentId!!)
        if (studentsResult is DomainResult.Success) {
           uiState = uiState.copy(
                allocations = studentsResult.value
            )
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