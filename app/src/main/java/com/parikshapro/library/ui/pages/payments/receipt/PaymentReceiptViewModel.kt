package com.parikshapro.library.ui.pages.payments.receipt

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.payments.PaymentsRepository
import com.parikshapro.library.domain.parts.shared.SharedRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.types.allocations.PaymentHistoryRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.payments.edit.PaymentEditResultArg
import com.parikshapro.library.ui.pages.payments.edit.PaymentEditUiState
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
 * Created by Niraj on 14-09-2025
 */
data class PaymentReceiptUiState(
    val state: Int = 0,
    val studentId: Int? = null,

    val payment: PaymentHistoryRM? = null,
    val student: StudentRM? = null,

    val isInProgress: Boolean = false,
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class PaymentReceiptViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    savedStateHandle: SavedStateHandle,
    val studentsRepository: StudentsRepository,
    val sharedRepository: SharedRepository,
) : ViewModel() {

    private val paymentArg: PaymentHistoryRM? = savedStateHandle.get<PaymentHistoryRM>("payment")

    var uiState by mutableStateOf(
        PaymentReceiptUiState(
            payment = paymentArg,
            studentId = paymentArg?.studentId
        )
    )
        private set

    fun loadStates(isUpdated: Boolean) {
        uiState = uiState.copy(
//            editResultArgs = resultArgs,
            isUpdated = isUpdated
        )
        if (isUpdated) {
            viewModelScope.launch {
//                val paymentType = paymentFormState.value.paymentType
                loadStudent()

                /*if(paymentFormState.value.paymentType!=paymentType){
                    onPaymentTypeChanged(paymentType)
                }*/
            }

        }
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack<Any>(
            resultKey = PaymentEditResultArg.RESULT_KEY
        )

    }

    /* *********************************************************************
     *                                            Domain
     */


    private suspend fun loadStudent() {
        if (uiState.studentId == null) return;
        var result = studentsRepository.byId(
            uiState.studentId!!,
            false
        )

        if (result is DomainResult.Success) {
            Timber.d("loadSeatAllocation: ${result.value}")
            uiState = uiState.copy(
                student = result.value
            )
//            bindForm(student = result.value)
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