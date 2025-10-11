package com.parikshapro.library.ui.pages.payments.edit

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
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAllocationEditDto
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.payments.PaymentsRepository
import com.parikshapro.library.domain.parts.seats.SeatAllocationsRepository
import com.parikshapro.library.domain.parts.shared.SharedRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.domain.parts.upload.UploadImageRepository
import com.parikshapro.library.types.offices.OfficePaymentSettingRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.payments.edit.forms.PaymentFormState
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
class PaymentEditViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    savedStateHandle: SavedStateHandle,
    val paymentsRepository: PaymentsRepository,
    val officesRepository: OfficesRepository,
    val studentsRepository: StudentsRepository,
    val sharedRepository: SharedRepository,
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


    var paymentFormState = mutableStateOf(PaymentFormState())

    init {
        observeFormChanges()

        /* viewModelScope.launch {
             sharedRepository.selectedOfficeFlow.collect { result ->
                 uiState = uiState.copy(
                     shifts = result?.shifts ?: emptyList(),
                     office = result,

 //                    selectedOffice = result
                 )
 //                paymentFormState.value = paymentFormState.value.copy(officeId = result?.id)
                 result?.let { paymentFormState.value = paymentFormState.value.bindOffice(it) }

                 loadPaymentTypeSetting(paymentFormState.value.paymentType)

 //                if (result != null) {
 //                    loadOfficeDetails()
 //                }else {
 //                    uiState = uiState.copy(
 //                        allocations = emptyList()
 //                    )
 //
 //                }


                 Timber.d("Office 1: .......... $result")


             }
         }*/

        var paymentType = savedStateHandle.getNonBlankOrNullString(
            "paymentType"
        )
        viewModelScope.launch {
            Timber.d("#22 loadStatesForPaymentType: ${paymentType}")
            loadStatesForPaymentType(paymentType)
            /* if(!paymentType.isNullOrEmpty()){
                 onPaymentTypeChanged(paymentType)
             }*/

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
                val paymentType = paymentFormState.value.paymentType
                loadStatesForPaymentType(paymentType)
                /*if(paymentFormState.value.paymentType!=paymentType){
                    onPaymentTypeChanged(paymentType)
                }*/
            }

        }
    }


    suspend fun loadStatesForPaymentType(paymentType: String?) {

        Timber.d("#lockerAllocate loadStates: ${paymentType}")
        /*viewModelScope.launch {
            // loadSeatAllocation()
            uiState = uiState.copy(isInProgress = true)
            loadSeatAllocation()

            uiState = uiState.copy(isInProgress = false)
        }*/

        // loadSeatAllocation()
        uiState = uiState.copy(isInProgress = true)
//            loadSeatAllocation()
        paymentFormState.value = paymentFormState.value.copy(
            uiState.studentId,
            initialStudentId = uiState.studentId
        )
        loadStudent()
        loadOffice()
        //paymentType
        onPaymentTypeChanged(paymentType ?: paymentFormState.value.paymentType)
        if(paymentFormState.value.office==null && uiState.lastPayment?.officeId!=null){
            loadOffice(officeId = uiState.lastPayment!!.officeId)
        }
//        loadPaymentTypeSetting(paymentType ?: paymentFormState.value.paymentType)
//            loadPaymentTypeSetting(paymentFormState.value.paymentType)


        uiState = uiState.copy(isInProgress = false)

    }


    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { paymentFormState.value }
                .map { state ->
                    formValidate(state, uiState.payment)
                }
                .distinctUntilChanged()
                .collect { newState ->
                    paymentFormState.value = newState
                    Timber.d("#101 observeFormChanges collect: ${newState}")


//             TODO       loadPaymentTypeSetting(paymentFormState.value.paymentType)
                }
        }


    }


    fun formValidate(
        state: PaymentFormState,
        payment: PaymentRM?
    ): PaymentFormState {

        val isValid =
            state.isValid()


        val isModified = state.isModified(payment) // If creating new, it's considered modified

        Timber.d("formValidate: ${isValid} , ${isModified}")
        Timber.d("formValidate 2: ${state}")

        return state.copy(

            isEnabled = isValid && isModified,
//            isDeleteEnabled = state.isForDelete()
//                        usernameError = usernameError
        )
    }


    private fun bindForm(payment: PaymentRM) {

        paymentFormState.value = paymentFormState.value.bind(payment)
    }

    private fun bindForm(student: StudentRM) {

        paymentFormState.value = paymentFormState.value.bindStudent(student)
    }


    fun bFormSubmit() {
        viewModelScope.launch {
            var dto = paymentFormState.value.toDto()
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
                paymentFormState.value = formValidate(paymentFormState.value, it)
                navigateBack()
            }
        }
    }
    fun formSetCurrentOffice(office: OfficeRM?) {
        paymentFormState.value = paymentFormState.value.bindOffice(office)
    }
    fun openOfficeSelector() {
        uiState = uiState.copy(isOfficeSelectorOpen = true)
    }

    fun closeOfficeSelector() {
        uiState = uiState.copy(isOfficeSelectorOpen = false)
    }


    private fun addPaymentSetting(setting: OfficePaymentSettingRM) {
        paymentFormState.value = paymentFormState.value.addPaymentSetting(setting)
    }

    fun onPaymentTypeChanged(paymentType: String) {
        viewModelScope.launch {
            paymentFormState.value = paymentFormState.value.copy(paymentType = paymentType)

            // TODO LOAD_OFFICE
            if (paymentFormState.value.paymentTypeSettings[paymentType] == null
                && paymentType != DataConstants.Payment.TYPE_MONTHLY_FEE
            ) {
                loadPaymentTypeSetting(paymentType)
            } else {
                paymentFormState.value =
                    paymentFormState.value.updateAmountForPaymentType(paymentType)
            }
            loadLastPayment()
        }
    }

    fun onPaymentModeChanged(paymentMode: String) {
        paymentFormState.value = paymentFormState.value.copy(paymentMode = paymentMode)

        /*if (paymentFormState.value.paymentTypeSettings[paymentMode] == null
            && paymentMode != DataConstants.Payment.TYPE_MONTHLY_FEE
        ) {
            viewModelScope.launch { loadPaymentTypeSetting(paymentMode) }
        } else {
            paymentFormState.value = paymentFormState.value.updateAmountForPaymentType(paymentMode)
        }*/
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

        entry?.savedStateHandle?.set(PaymentEditResultArg.RESULT_KEY, resultArgs)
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

//        if (paymentType != null || uiState.office == null) return;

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
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }
    }

    private suspend fun loadLastPayment() {
        if (uiState.studentId == null) return;

        var paymentType = paymentFormState.value.paymentType.ifBlank { null }

        Timber.d("#22 loadLastPayment ${paymentType}")
        if (paymentType == null) {
            uiState = uiState.copy(
                lastPayment = null
            )
            return;
        }
        var result = paymentsRepository.lastByStudentIdPreferredType(
            uiState.studentId!!,
            paymentFormState.value.paymentType.ifBlank { null })

        if (result is DomainResult.Success) {
            Timber.d("loadSeatAllocation: ${result.value}")
            uiState = uiState.copy(
                lastPayment = result.value
            )


//            bindForm(payment = result.value)
        } else {
            if (result is DomainResult.Failure) {
                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
//                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }
    }

    private suspend fun loadOffice(officeId: Int) {

            val resultOffice =
                officesRepository.byId(officeId)

            if (resultOffice is DomainResult.Success) {
                paymentFormState.value = paymentFormState.value.bindOffice(resultOffice.value)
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
                Timber.d("PaymentEditViewModel loadOffice: ${resultOfficeSeat.value}")
                uiState = uiState.copy(
                    shifts = resultOfficeSeat.value.shifts ?: emptyList(),
                    seatOffice = resultOfficeSeat.value,
                )
                paymentFormState.value = paymentFormState.value.bindOffice(resultOfficeSeat.value)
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
                paymentFormState.value = paymentFormState.value.bindOffice(resultOfficeLocker.value)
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
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }
    }

    /* private suspend fun loadAllocations() {
         var officeId = uiState.office?.id;
         if (officeId == null) return;
         var result = paymentsRepository.getAllocations(officeId)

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
     }*/


    private suspend fun createPayment(
        dto: PaymentEditDto
    ): PaymentRM? {

        var result = paymentsRepository.create(dto)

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


