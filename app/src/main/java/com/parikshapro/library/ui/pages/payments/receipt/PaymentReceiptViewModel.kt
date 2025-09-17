package com.parikshapro.library.ui.pages.payments.receipt

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.payments.PaymentsRepository
import com.parikshapro.library.domain.parts.shared.SharedRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.domain.parts.tenants.TenantsRepository
import com.parikshapro.library.types.allocations.PaymentHistoryRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.types.tenants.TenantRM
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
    val officeId: Int? = null,
    val office: OfficeRM? = null,
    val shifts: List<ShiftRM>? = null,

    val paymentHistoryId: Int? =null,
    val payment: PaymentHistoryRM? = null,
    val tenant: TenantRM? = null,
    val student: StudentRM? = null,
    val tenantId: String? = null,

    val isLoading: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class PaymentReceiptViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    savedStateHandle: SavedStateHandle,
    val studentsRepository: StudentsRepository,
    val officesRepository: OfficesRepository,
    val tenantsRepository: TenantsRepository,
    val paymentsRepository: PaymentsRepository,
    val sharedRepository: SharedRepository,
) : ViewModel() {

//    private val paymentArg: PaymentHistoryRM? = savedStateHandle.get<PaymentHistoryRM>("payment")

    var uiState by mutableStateOf(
        PaymentReceiptUiState(
            paymentHistoryId = savedStateHandle.getNonBlankOrNullString(
                "paymentHistoryId"
            )?.toIntOrNull(),
            studentId = savedStateHandle.getNonBlankOrNullString(
                "studentId"
            )?.toIntOrNull(),
//            payment = paymentArg,
//            studentId = paymentArg?.studentId,
//            officeId =  paymentArg?.officeId
        )
    )
        private set

    fun loadStates() {

        Timber.d("PaymentReceiptViewModel: ${uiState.studentId} ${uiState.paymentHistoryId}")
            viewModelScope.launch {
//                val paymentType = paymentFormState.value.paymentType
                uiState = uiState.copy(isLoading = true,
                    tenantId = sharedRepository.getTenantId(),
                    )
                loadPaymentHistory()
                loadOffice()
                loadStudent()
                loadTenant()
                uiState = uiState.copy(
                    isLoading = false,
                )
                    /*if(paymentFormState.value.paymentType!=paymentType){
                        onPaymentTypeChanged(paymentType)
                    }*/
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

    private suspend fun loadOffice() {
        if (uiState.officeId == null) return;
        var result = officesRepository.byId(
            uiState.officeId!!,
            true
        )

        if (result is DomainResult.Success) {
            Timber.d("loadOffice: ${result.value}")
            uiState = uiState.copy(
                office = result.value,
//                shifts = uiState.payment.paymentType == DataConstants.Payment.TYPE_MONTHLY_FEE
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

    private suspend fun loadPaymentHistory() {
        if (uiState.paymentHistoryId == null || uiState.studentId==null) return;
        var result = paymentsRepository.getHistoryById(
            uiState.studentId!!,
            uiState.paymentHistoryId!!
        )

        if (result is DomainResult.Success) {
            Timber.d("loadPaymentHistory: ${result.value}")
            uiState = uiState.copy(
                payment = result.value,
                officeId = result.value.officeId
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

    private suspend fun loadStudent() {
        if (uiState.studentId == null) return;
        var result = studentsRepository.byId(
            uiState.studentId!!,
            true
        )

        if (result is DomainResult.Success) {
            Timber.d("loadStudent: ${result.value}")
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

    private suspend fun loadTenant() {
        if (uiState.tenantId == null) return;


        var result = tenantsRepository.byId(uiState.tenantId!!, isLocalFirst = true)

        if (result is DomainResult.Success) {
            Timber.d("loadStudent: ${result.value}")
            uiState = uiState.copy(
                tenant = result.value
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