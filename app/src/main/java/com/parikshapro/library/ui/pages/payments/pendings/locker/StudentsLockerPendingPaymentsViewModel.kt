package com.parikshapro.library.ui.pages.payments.pendings.locker

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.parts.payments.PaymentsRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.types.dashboard.StudentPendingPaymentRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.payments.pendings.StudentsPendingPaymentArgs
import com.parikshapro.library.utils.UtilDate
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import java.util.Calendar
import java.util.Date
import javax.inject.Inject
import javax.inject.Named


/**
 * Created by Niraj on 25-08-2025
 */

data class StudentsLockerPendingPaymentsUiState(
    val state: Int = 0,
    val isInProgress: Boolean = false,

    val dueDate: Date= Calendar.getInstance().time,
    val selectedOffice: OfficeRM? = null,
    val isUpdated: Boolean = false,
//    val searchQuery: String = "",
//    val search: String = "",
    val isEnabled: Boolean = true,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val eventCompleted: StateEventWithContent<Boolean> = consumed(),
) {
    fun getDueDateFormatted(): String {


        // return date of dateTo
        return UtilDate.formatJsDate(dueDate)


    }
}

@HiltViewModel
class StudentsLockerPendingPaymentsViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    val paymentsRepository: PaymentsRepository,
    val studentRepository: StudentsRepository,

    @ApplicationContext var context: Context,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {


    var uiState by mutableStateOf(StudentsLockerPendingPaymentsUiState())
        private set

    private val _pagingDataState: MutableStateFlow<PagingData<StudentPendingPaymentRM>> =
        MutableStateFlow(value = PagingData.empty())
    val pagingDataState: MutableStateFlow<PagingData<StudentPendingPaymentRM>> get() = _pagingDataState

    private var recentJob: Job? = null


//    private val refreshTrigger = MutableStateFlow(Unit)

    init {

        Timber.d("init: ..........")

        loadPager()


    }

    fun loadStates(isUpdated: Boolean) {
        uiState = uiState.copy(
//            editResultArgs = resultArgs,
            isUpdated = isUpdated
        )
        if(isUpdated){
            loadStates()
        }
    }

    fun loadStates() {
        viewModelScope.launch {
            // loadOffice()
            loadPager()
        }
    }

    fun navigateToDetail(entity: StudentRM) {
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsApp.StudentDetails.route}${entity.id}",
        )
    }

    fun navigateToPaymentEdit(studentId: Int) {
        appNavigator.tryNavigateToOtherApp(
            "${NavDirectionsApp.PaymentCreateForStudent.route}${studentId}?paymentType=${DataConstants.Payment.TYPE_LOCKER_FEE}",
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack(
            result = getResultArgs(),
            resultKey = StudentsPendingPaymentArgs.RESULT_KEY
        )

    }

    fun getResultArgs(): StudentsPendingPaymentArgs {
        return if (uiState.isUpdated) {

            Timber.d("getResultArgs: ${uiState.isUpdated}")

            StudentsPendingPaymentArgs(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess,
            )
        } else {
            StudentsPendingPaymentArgs(
                resultArg = UiConstants.NavigationResultArgs.resultCanceled,
            )
        }
    }

    fun getShareableMessageForPending(
        pendingPayment: StudentPendingPaymentRM,
        student: StudentRM
    ): String? {
        return paymentsRepository.getShareableMessageForPending(pendingPayment, student, "locker")
    }

    fun getShareableMessageForPendingSeat(
        pendingPayment: StudentPendingPaymentRM,
        student: StudentRM,
        shifts: List<ShiftRM>
    ) : String? {
        var breakdown  = "Dear ${student.getFullName()},\n\n"

        breakdown += "This is a friendly reminder about seat pending payment.\n\n"

        breakdown += "*Allocation Details:*\n\n"
        breakdown += "- Office: ${pendingPayment.officeName}\n"
        if (pendingPayment.seatNumber != null) {
            breakdown += "Seat No: ${pendingPayment.seatNumber}\n"
        }
        breakdown += "\n"

        breakdown += "*Payment Details:*\n\n"
        breakdown += "- Due Amount: ${pendingPayment.amountDueFormatted}\n"
        breakdown += "Due Date: ${pendingPayment.dueDateDisplay}\n"

        breakdown += "\n"

        breakdown += "Please make the payment at your earliest convenience.\n\n"

        breakdown += "Thank you for your cooperation!\n\n"


        breakdown += "Best regards,\n"
        breakdown += "Library Management Team\n"



        return breakdown
    }



    fun onFilterDueDateChange(dueDate: Date) {
        uiState = uiState.copy(dueDate = dueDate)
        loadPager() // refresh list
    }

    fun onFilterOfficeChange(office: OfficeRM?) {
        uiState = uiState.copy(selectedOffice = office)
        loadPager() // refresh list
    }


    /* ********************************************************************
     *                              Domain
     */

    private fun loadPager() {
        recentJob?.cancel()
        recentJob = viewModelScope.launch {
//            Timber.d("SearchFriendsViewModel ${uiState.search}")
            val result = paymentsRepository.searchStudentsLockerPendingAllPager(
                dueDate = uiState.getDueDateFormatted(),
                officeId = uiState.selectedOffice?.id
            )
            result.cachedIn(viewModelScope).collect {
                _pagingDataState.value = it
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