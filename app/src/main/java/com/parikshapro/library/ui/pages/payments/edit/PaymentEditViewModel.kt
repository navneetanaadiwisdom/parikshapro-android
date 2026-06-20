package com.parikshapro.library.ui.pages.payments.edit

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.payments.dto.PaymentEditDto
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.payments.PaymentsRepository
import com.parikshapro.library.domain.parts.permission.PermissionRepository
import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.types.offices.OfficePaymentSettingRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.payments.edit.forms.PaymentEditFormState
import com.parikshapro.library.ui.pages.payments.edit.parts.PaymentEditAlertsController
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


data class PaymentEditUiState(
    val state: Int = 0,
    val paymentId: Int? = null,
    val studentId: Int? = null,

    val payment: PaymentRM? = null,
    val student: StudentRM? = null,
    val seatOffice: OfficeRM? = null,
    val lockerOffice: OfficeRM? = null,
    val shifts: List<ShiftRM> = emptyList(),
    val isOfficeSelectorOpen: Boolean = false,
    val isInProgress: Boolean = false,
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class PaymentEditViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    savedStateHandle: SavedStateHandle,
    val paymentsRepository: PaymentsRepository,
    val officesRepository: OfficesRepository,
    val studentsRepository: StudentsRepository,
    val permissionRepository: PermissionRepository,
    val sharedOwnerRepository: SharedOwnerRepository,
) : ViewModel() {

    var uiState by mutableStateOf(
        PaymentEditUiState(
            paymentId = savedStateHandle.getNonBlankOrNullString(
                "id"
            )?.toIntOrNull(),
            studentId = savedStateHandle.getNonBlankOrNullString(
                "studentId"
            )?.toIntOrNull(),
        )
    )
        private set


    var paymentEditFormState = mutableStateOf(PaymentEditFormState())

    val alertsController = PaymentEditAlertsController(
        scope = viewModelScope,
        permissionRepository = permissionRepository,
        onVerified = {
            bFormSubmitInternal()
        }
    )

    init {
        observeFormChanges()

        val paymentType = savedStateHandle.getNonBlankOrNullString(
            "paymentType"
        )
        viewModelScope.launch {
            Timber.d("#22 loadStatesForPaymentType: $paymentType")
            loadStatesForPaymentType(paymentType)
        }


    }

    fun loadStates(isUpdated: Boolean) {

        Timber.d("#lockerAllocate loadStates $isUpdated")

        uiState = uiState.copy(
//            editResultArgs = resultArgs,
            isUpdated = isUpdated
        )
        if (isUpdated) {
            viewModelScope.launch {
                val paymentType = paymentEditFormState.value.paymentType
                loadStatesForPaymentType(paymentType)
            }

        }
    }


    suspend fun loadStatesForPaymentType(paymentType: String?) {

        Timber.d("#lockerAllocate loadStates: $paymentType")

        // loadSeatAllocation()
        uiState = uiState.copy(isInProgress = true)
//            loadSeatAllocation()
        paymentEditFormState.value = paymentEditFormState.value.copy(
            studentId = uiState.studentId,
            initialStudentId = uiState.studentId
        )

        loadStudent()
        loadOffice()

        if (uiState.paymentId != null) {
            loadPayment()
        }

        //paymentType
        onPaymentTypeChanged(paymentType ?: paymentEditFormState.value.paymentType)


        uiState = uiState.copy(isInProgress = false)

    }


    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { paymentEditFormState.value }
                .map { state ->
                    formValidate(state, uiState.payment)
                }
                .distinctUntilChanged()
                .collect { newState ->
                    paymentEditFormState.value = newState
                    Timber.d("#101 observeFormChanges collect: $newState")
                }
        }


    }


    fun formValidate(
        state: PaymentEditFormState,
        payment: PaymentRM?
    ): PaymentEditFormState {

        val isValid =
            state.isValid()


        val isModified = state.isModified(payment) // If creating new, it's considered modified

        Timber.d("formValidate: $isValid , $isModified")
        Timber.d("formValidate 2: $state")

        return state.copy(

            isEnabled = isValid && isModified,
        )
    }


    private fun bindForm(payment: PaymentRM) {

        paymentEditFormState.value = paymentEditFormState.value.bind(payment)
    }

    private fun bindForm(student: StudentRM) {

        paymentEditFormState.value = paymentEditFormState.value.bindStudent(student)
    }


    fun bFormSubmit() {
        if (uiState.paymentId != null) {
            alertsController.showOtpVerification(uiState.paymentId)
        } else {
            bFormSubmitInternal()
        }
    }

    private fun bFormSubmitInternal() {
        viewModelScope.launch {
            val dto = paymentEditFormState.value.toDto()
            uiState = uiState.copy(isInProgress = true)

            var result: PaymentRM? = null
            if (uiState.paymentId == null) {
                result = createPayment(dto)
            } else {
                result = updatePayment(uiState.paymentId!!, dto)
            }
            uiState = uiState.copy(
                isInProgress = false,
                payment = result ?: uiState.payment,
                isUpdated = uiState.isUpdated || result != null
            )
            result?.let {

                Toast.makeText(context, "Payment Done", Toast.LENGTH_SHORT).show()
                paymentEditFormState.value = formValidate(paymentEditFormState.value, it)
                navigateBack()
            }
        }
    }
    fun formSetCurrentOffice(office: OfficeRM?) {
        paymentEditFormState.value = paymentEditFormState.value.bindOffice(office)
    }
    fun openOfficeSelector() {
        uiState = uiState.copy(isOfficeSelectorOpen = true)
    }

    fun closeOfficeSelector() {
        uiState = uiState.copy(isOfficeSelectorOpen = false)
    }


    private fun addPaymentSetting(setting: OfficePaymentSettingRM) {
        paymentEditFormState.value = paymentEditFormState.value.addPaymentSetting(setting)
    }

    fun onPaymentTypeChanged(paymentType: String) {
        viewModelScope.launch {
            if (paymentEditFormState.value.paymentType == paymentType && paymentEditFormState.value.transactionAmount != null) {
                return@launch
            }
            paymentEditFormState.value = paymentEditFormState.value.copy(paymentType = paymentType)

            // TODO LOAD_OFFICE
            if (paymentEditFormState.value.paymentTypeSettings[paymentType] == null
                && paymentType != DataConstants.Payment.TYPE_MONTHLY_FEE
            ) {
                loadPaymentTypeSetting(paymentType)
            } else {
                paymentEditFormState.value =
                    paymentEditFormState.value.updateAmountForPaymentType(paymentType)
            }
        }
    }

    fun onPaymentModeChanged(paymentMode: String) {
        paymentEditFormState.value = paymentEditFormState.value.copy(paymentMode = paymentMode)
    }

    /* **************************************************************************************
    *                                       navigation
    */

    fun navigateToPaymentHistory() {
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsOwnerApp.PaymentHistory.route}${uiState.studentId ?: ""}",
            popUpToRoute = null,
            inclusive = false
        )
    }


    fun navigateToSeatAllocation() {

        if (uiState.student?.seatAllocation != null  && uiState.student?.seatAllocation?.isActive == true) {
            appNavigator.tryNavigateToInApp(
                "${NavDirectionsOwnerApp.SeatAllocationEdit.route}${uiState.student?.seatAllocation?.seatAllocationId}",
                popUpToRoute = null,
                inclusive = false
            )
        } else {
            appNavigator.tryNavigateToInApp(
                "${NavDirectionsOwnerApp.SeatAllocationEdit.route}${""}?studentId=${uiState.studentId}",
                popUpToRoute = null,
                inclusive = false
            )
        }

    }

    fun navigateToLockerAllocation() {
        if (uiState.student?.lockerAllocation != null && uiState.student?.lockerAllocation?.isActive == true) {
            appNavigator.tryNavigateToInApp(
                "${NavDirectionsOwnerApp.LockerAllocationEdit.route}${uiState.student?.lockerAllocation?.lockerAllocationId}",
                popUpToRoute = null,
                inclusive = false
            )
        } else {
            appNavigator.tryNavigateToInApp(
                "${NavDirectionsOwnerApp.LockerAllocationEdit.route}${""}?studentId=${uiState.studentId}",
                popUpToRoute = null,
                inclusive = false
            )
        }
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack(
            result = getResultArgs(),
            resultKey = PaymentEditResultArg.RESULT_KEY
        )

    }

    fun getResultArgs(): PaymentEditResultArg {
        return if (uiState.isUpdated) {

            PaymentEditResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess,
                data = uiState.payment,
            )
        } else {
            PaymentEditResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultCanceled,
                data = uiState.payment,
            )
        }
    }

    /* ********************************************************************
   *                              Domain
   */

    private suspend fun loadPaymentTypeSetting(paymentType: String) {

        if (paymentType == DataConstants.Payment.TYPE_MONTHLY_FEE) return
        val office =
            if (paymentType == DataConstants.Payment.TYPE_LOCKER_FEE) uiState.lockerOffice else uiState.seatOffice
        if (office == null) return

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

    private suspend fun loadOffice() {
        if (uiState.student?.seatAllocation?.officeId != null) {

            val resultOfficeSeat =
                officesRepository.byId(uiState.student?.seatAllocation?.officeId!!)

            if (resultOfficeSeat is DomainResult.Success) {
                Timber.d("PaymentEditViewModel loadOffice: ${resultOfficeSeat.value}")
                uiState = uiState.copy(
                    shifts = resultOfficeSeat.value.shifts ?: emptyList(),
                    seatOffice = resultOfficeSeat.value,
                )
                paymentEditFormState.value = paymentEditFormState.value.bindOffice(resultOfficeSeat.value)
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
                Timber.d("PaymentEditViewModel loadOffice: ${resultOfficeLocker.value}")
                uiState = uiState.copy(
                    shifts = resultOfficeLocker.value.shifts ?: emptyList(),
                    lockerOffice = resultOfficeLocker.value
                )
                paymentEditFormState.value = paymentEditFormState.value.bindOffice(resultOfficeLocker.value)
            } else {
                if (resultOfficeLocker is DomainResult.Failure) {
                    resultOfficeLocker.throwable?.printStackTrace()
                    resultOfficeLocker.throwable?.message?.let { triggerEventSnackbar(it) }
                }
            }


        }
    }

    private suspend fun loadStudent() {
        if (uiState.studentId == null) return
        val result = studentsRepository.byId(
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


    private suspend fun loadPayment() {
        if (uiState.paymentId == null) return
        val result = paymentsRepository.byId(uiState.paymentId!!)

        if (result is DomainResult.Success) {
            uiState = uiState.copy(payment = result.value)
            bindForm(result.value)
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

        val result = paymentsRepository.create(dto)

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

    private suspend fun updatePayment(
        id: Int,
        dto: PaymentEditDto
    ): PaymentRM? {

        val result = paymentsRepository.update(id, dto)

        if (result is DomainResult.Success) {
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
