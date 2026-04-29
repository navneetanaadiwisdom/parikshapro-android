package com.parikshapro.library.ui.pages.payments.create

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.payments.dto.PaymentEditDto
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.payments.PaymentsRepository
import com.parikshapro.library.domain.parts.seats.SeatAllocationsRepository
import com.parikshapro.library.domain.parts.shared.SharedRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.types.offices.OfficePaymentSettingRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.payments.create.forms.PaymentCreateFormState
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
 * Created by Niraj on 28-07-2025
 */


data class PaymentCreateUiState(
    val state: Int = 0,
    val paymentId: Int? = null,
    val studentId: Int? = null,

    val payment: PaymentRM? = null,
    val student: StudentRM? = null,
    val lastPayment: PaymentRM? = null,
    val seatOffice: OfficeRM? = null,
    val lockerOffice: OfficeRM? = null,
    val shifts: List<ShiftRM> = emptyList(),
    val isOfficeSelectorOpen: Boolean = false,
    val isInProgress: Boolean = false,
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class PaymentCreateViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    savedStateHandle: SavedStateHandle,
    val paymentsRepository: PaymentsRepository,
    val officesRepository: OfficesRepository,
    val studentsRepository: StudentsRepository,
    val sharedRepository: SharedRepository,
) : ViewModel() {

    var uiState by mutableStateOf(
        PaymentCreateUiState(
            paymentId = savedStateHandle.getNonBlankOrNullString(
                "id"
            )?.toIntOrNull(),
            studentId = savedStateHandle.getNonBlankOrNullString(
                "studentId"
            )?.toIntOrNull(),
        )
    )
        private set


    var paymentCreateFormState = mutableStateOf(PaymentCreateFormState())

    init {
        observeFormChanges()

        var paymentType = savedStateHandle.getNonBlankOrNullString(
            "paymentType"
        )
        viewModelScope.launch {
            Timber.d("#22 loadStatesForPaymentType: ${paymentType}")
            loadStatesForPaymentType(paymentType)
        }


    }

    fun loadStates(isUpdated: Boolean) {

        Timber.d("#lockerAllocate loadStates ${isUpdated}")

        uiState = uiState.copy(
//            editResultArgs = resultArgs,
            isUpdated = isUpdated
        )
        if (isUpdated) {
            viewModelScope.launch {
                val paymentType = paymentCreateFormState.value.paymentType
                loadStatesForPaymentType(paymentType)
            }

        }
    }


    suspend fun loadStatesForPaymentType(paymentType: String?) {

        Timber.d("#lockerAllocate loadStates: ${paymentType}")

        // loadSeatAllocation()
        uiState = uiState.copy(isInProgress = true)
//            loadSeatAllocation()
        paymentCreateFormState.value = paymentCreateFormState.value.copy(
            uiState.studentId,
            initialStudentId = uiState.studentId
        )
        loadStudent()
        loadOffice()
        //paymentType
        onPaymentTypeChanged(paymentType ?: paymentCreateFormState.value.paymentType)
        if(paymentCreateFormState.value.office==null && uiState.lastPayment?.officeId!=null){
            loadOffice(officeId = uiState.lastPayment!!.officeId)
        }


        uiState = uiState.copy(isInProgress = false)

    }


    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { paymentCreateFormState.value }
                .map { state ->
                    formValidate(state, uiState.payment)
                }
                .distinctUntilChanged()
                .collect { newState ->
                    paymentCreateFormState.value = newState
                    Timber.d("#101 observeFormChanges collect: ${newState}")
                }
        }


    }


    fun formValidate(
        state: PaymentCreateFormState,
        payment: PaymentRM?
    ): PaymentCreateFormState {

        val isValid =
            state.isValid()


        val isModified = state.isModified(payment) // If creating new, it's considered modified

        Timber.d("formValidate: ${isValid} , ${isModified}")
        Timber.d("formValidate 2: ${state}")

        return state.copy(

            isEnabled = isValid && isModified,
        )
    }


    private fun bindForm(payment: PaymentRM) {

        paymentCreateFormState.value = paymentCreateFormState.value.bind(payment)
    }

    private fun bindForm(student: StudentRM) {

        paymentCreateFormState.value = paymentCreateFormState.value.bindStudent(student)
    }


    fun bFormSubmit() {
        viewModelScope.launch {
            var dto = paymentCreateFormState.value.toDto()
            uiState = uiState.copy(isInProgress = true)

            var result: PaymentRM? = null
            if (uiState.paymentId == null) {
                result = createPayment(dto)
            }
            uiState = uiState.copy(
                isInProgress = false,
                payment = result ?: uiState.payment,
                isUpdated = uiState.isUpdated || result != null
            )
            result?.let {

                Toast.makeText(context, "Payment Done", Toast.LENGTH_SHORT).show()
                paymentCreateFormState.value = formValidate(paymentCreateFormState.value, it)
                navigateBack()
            }
        }
    }
    fun formSetCurrentOffice(office: OfficeRM?) {
        paymentCreateFormState.value = paymentCreateFormState.value.bindOffice(office)
    }
    fun openOfficeSelector() {
        uiState = uiState.copy(isOfficeSelectorOpen = true)
    }

    fun closeOfficeSelector() {
        uiState = uiState.copy(isOfficeSelectorOpen = false)
    }


    private fun addPaymentSetting(setting: OfficePaymentSettingRM) {
        paymentCreateFormState.value = paymentCreateFormState.value.addPaymentSetting(setting)
    }

    fun onPaymentTypeChanged(paymentType: String) {
        viewModelScope.launch {
            paymentCreateFormState.value = paymentCreateFormState.value.copy(paymentType = paymentType)

            // TODO LOAD_OFFICE
            if (paymentCreateFormState.value.paymentTypeSettings[paymentType] == null
                && paymentType != DataConstants.Payment.TYPE_MONTHLY_FEE
            ) {
                loadPaymentTypeSetting(paymentType)
            } else {
                paymentCreateFormState.value =
                    paymentCreateFormState.value.updateAmountForPaymentType(paymentType)
            }
            loadLastPayment()
        }
    }

    fun onPaymentModeChanged(paymentMode: String) {
        paymentCreateFormState.value = paymentCreateFormState.value.copy(paymentMode = paymentMode)
    }

    /* **************************************************************************************
    *                                       navigation
    */

    fun navigateToPaymentHistory() {
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsApp.PaymentHistory.route}${uiState.studentId ?: ""}",
            popUpToRoute = null,
            inclusive = false
        )
    }


    fun navigateToSeatAllocation() {

        if (uiState.student?.seatAllocation != null  && uiState.student?.seatAllocation?.isActive == true) {
            appNavigator.tryNavigateToInApp(
                "${NavDirectionsApp.SeatAllocationEdit.route}${uiState.student?.seatAllocation?.seatAllocationId}",
                popUpToRoute = null,
                inclusive = false
            )
        } else {
            appNavigator.tryNavigateToInApp(
                "${NavDirectionsApp.SeatAllocationEdit.route}${""}?studentId=${uiState.studentId}",
                popUpToRoute = null,
                inclusive = false
            )
        }

    }

    fun navigateToLockerAllocation() {
        if (uiState.student?.lockerAllocation != null && uiState.student?.lockerAllocation?.isActive == true) {
            appNavigator.tryNavigateToInApp(
                "${NavDirectionsApp.LockerAllocationEdit.route}${uiState.student?.lockerAllocation?.lockerAllocationId}",
                popUpToRoute = null,
                inclusive = false
            )
        } else {
            appNavigator.tryNavigateToInApp(
                "${NavDirectionsApp.LockerAllocationEdit.route}${""}?studentId=${uiState.studentId}",
                popUpToRoute = null,
                inclusive = false
            )
        }
    }

    fun onPopBackStack(entry: NavBackStackEntry?) {
        val resultArgs = if (uiState.isUpdated) {

            PaymentCreateResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess,
                data = uiState.payment,
            )
        } else {
            PaymentCreateResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultCanceled,
                data = uiState.payment,
            )
        }

        entry?.savedStateHandle?.set(PaymentCreateResultArg.RESULT_KEY, resultArgs)
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack(
            result = getResultArgs(),
            resultKey = PaymentCreateResultArg.RESULT_KEY
        )

    }

    fun getResultArgs(): PaymentCreateResultArg {
        return if (uiState.isUpdated) {

            PaymentCreateResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess,
                data = uiState.payment,
            )
        } else {
            PaymentCreateResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultCanceled,
                data = uiState.payment,
            )
        }
    }

    /* ********************************************************************
   *                              Domain
   */

    private suspend fun loadPaymentTypeSetting(paymentType: String) {

        if (paymentType == DataConstants.Payment.TYPE_MONTHLY_FEE) return;
        val office =
            if (paymentType == DataConstants.Payment.TYPE_LOCKER_FEE) uiState.lockerOffice else uiState.seatOffice
        if (office == null) return;

        val result = officesRepository.getPaymentSetting(
            office.id, paymentType
        )

        if (result is DomainResult.Success) {
            Timber.d("loadSeatAllocation: ${result.value}")
            addPaymentSetting(result.value)
        } else {
            if (result is DomainResult.Failure) {
                result.throwable?.printStackTrace()
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }
    }

    private suspend fun loadLastPayment() {
        if (uiState.studentId == null) return;

        var paymentType = paymentCreateFormState.value.paymentType.ifBlank { null }

        Timber.d("#22 loadLastPayment ${paymentType}")
        if (paymentType == null) {
            uiState = uiState.copy(
                lastPayment = null
            )
            return;
        }
        var result = paymentsRepository.lastByStudentIdPreferredType(
            uiState.studentId!!,
            paymentCreateFormState.value.paymentType.ifBlank { null })

        if (result is DomainResult.Success) {
            Timber.d("loadSeatAllocation: ${result.value}")
            uiState = uiState.copy(
                lastPayment = result.value
            )
        } else {
            if (result is DomainResult.Failure) {
                result.throwable?.printStackTrace()
            }
        }
    }

    private suspend fun loadOffice(officeId: Int) {

            val resultOffice =
                officesRepository.byId(officeId)

            if (resultOffice is DomainResult.Success) {
                paymentCreateFormState.value = paymentCreateFormState.value.bindOffice(resultOffice.value)
            } else {
                if (resultOffice is DomainResult.Failure) {
                    resultOffice.throwable?.printStackTrace()
                    resultOffice.throwable?.message?.let { triggerEventSnackbar(it) }
                }
            }

    }

    private suspend fun loadOffice() {
        if (uiState.student?.seatAllocation?.officeId != null) {

            val resultOfficeSeat =
                officesRepository.byId(uiState.student?.seatAllocation?.officeId!!)

            if (resultOfficeSeat is DomainResult.Success) {
                Timber.d("PaymentCreateViewModel loadOffice: ${resultOfficeSeat.value}")
                uiState = uiState.copy(
                    shifts = resultOfficeSeat.value.shifts ?: emptyList(),
                    seatOffice = resultOfficeSeat.value,
                )
                paymentCreateFormState.value = paymentCreateFormState.value.bindOffice(resultOfficeSeat.value)
            } else {
                if (resultOfficeSeat is DomainResult.Failure) {
                    resultOfficeSeat.throwable?.printStackTrace()
                    resultOfficeSeat.throwable?.message?.let { triggerEventSnackbar(it) }
                }
            }
        }

        if (uiState.student?.lockerAllocation?.officeId != null) {

            val resultOfficeLocker =
                officesRepository.byId(uiState.student?.lockerAllocation?.officeId!!)

            if (resultOfficeLocker is DomainResult.Success) {
                Timber.d("PaymentCreateViewModel loadOffice: ${resultOfficeLocker.value}")
                uiState = uiState.copy(
                    shifts = resultOfficeLocker.value.shifts ?: emptyList(),
                    lockerOffice = resultOfficeLocker.value
                )
                paymentCreateFormState.value = paymentCreateFormState.value.bindOffice(resultOfficeLocker.value)
            } else {
                if (resultOfficeLocker is DomainResult.Failure) {
                    resultOfficeLocker.throwable?.printStackTrace()
                    resultOfficeLocker.throwable?.message?.let { triggerEventSnackbar(it) }
                }
            }


        }
    }

    private suspend fun loadStudent() {
        if (uiState.studentId == null) return;
        var result = studentsRepository.byId(
            uiState.studentId!!,
            false
        )

        if (result is DomainResult.Success) {
            Timber.d("#lockerAllocate loadStudent: ${result.value}")
            uiState = uiState.copy(
                student = result.value
            )
            bindForm(student = result.value)
        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }
    }


    private suspend fun createPayment(
        dto: PaymentEditDto
    ): PaymentRM? {

        var result = paymentsRepository.create(dto)

        if (result is DomainResult.Success) {
            Timber.d("loadSeatAllocation: ${result.value}")

            return result.value


        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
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
