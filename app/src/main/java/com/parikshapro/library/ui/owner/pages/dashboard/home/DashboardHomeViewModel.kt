package com.parikshapro.library.ui.owner.pages.dashboard.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.owner.seats.OWSeatRequestRepository
import com.parikshapro.library.domain.parts.payments.PaymentsRepository
import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import com.parikshapro.library.domain.parts.students.OWJoinLibraryRepository
import com.parikshapro.library.types.dashboard.StudentPendingPaymentRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 *Created by Niraj on 7-01-2025
 */
data class DashboardHomeUiState(
    val state: Int = 0,
    val studentsPendingPayments: List<StudentPendingPaymentRM> = emptyList(),
    val totalMonthlyDue: Double? = null,
    val lockerPendingPayments: List<StudentPendingPaymentRM> = emptyList(),
    val totalLockerDue: Double? = null,

    val office: OfficeRM? = null,

    val shifts: List<ShiftRM> = emptyList(),
    val activeShifts: List<ShiftRM> = emptyList(),
    val joiningRequestsCount: Int = 0,
    val joiningRequestAvatars: List<String?> = emptyList(),
    val seatRequestsCount: Int = 0,
    val seatRequestAvatars: List<String?> = emptyList(),
    val lockerRequestsCount: Int = 0,
    val lockerRequestAvatars: List<String?> = emptyList(),
    val seatPaymentRequestsCount: Int = 0,
    val seatPaymentRequestAvatars: List<String?> = emptyList(),
    val lockerPaymentRequestsCount: Int = 0,
    val lockerPaymentRequestAvatars: List<String?> = emptyList(),
    val isInProgress: Boolean = false,
    val pendingPaymentsLoaded: Boolean = false,
    val isMock: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed(),


//    val dayCycle: DayCycle

)

@HiltViewModel
class DashboardHomeViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_OWNER_DASHBOARD) val appNavigator: AppNavigator,
    val sharedOwnerRepository: SharedOwnerRepository,
    val mPaymentsRepository: PaymentsRepository,
    val mJoinLibraryRepository: OWJoinLibraryRepository,
    val mSeatRequestRepository: OWSeatRequestRepository,
    val mLockerRequestRepository: com.parikshapro.library.domain.owner.lockers.OWLockerRequestRepository,
    val mPaymentRequestRepository: com.parikshapro.library.domain.owner.payments.OWPaymentRequestRepository,
    val preferenceStorage: PreferenceStorage
//    private val authVerifyUseCase: AuthVerifyUseCase

) : ViewModel() {

    var uiState by mutableStateOf(DashboardHomeUiState())
        private set

    init {
        Timber.tag("gjkf").d("init DashboardHomeViewModel $uiState")
        uiState = uiState.copy(state = 1)


        Timber.d("init DashboardHomeViewModel  : : $uiState")

        viewModelScope.launch {
            preferenceStorage.isMockMode.collect { result ->
                uiState = uiState.copy(isMock = result ?: false)
            }
        }

        viewModelScope.launch {
            sharedOwnerRepository.selectedOfficeFlow.collect { result ->
                Timber.d("sharedOwnerRepository.selectedOfficeFlow collect: $result")
                uiState = uiState.copy(
                    shifts = result?.shifts ?: emptyList(),
                    activeShifts = result?.shifts ?: emptyList(),
                    office = result,

//                    selectedOffice = result
                )

               /* if (result != null) {
                    loadStates()
                } else {
                    uiState = uiState.copy(
                        allocations = emptyList()
                    )

                }*/


                Timber.d("Office: .......... $result")


            }
        }
        loadStates()
    }

    fun loadStates() {
        Timber.d("#homeDashboard loadStates")
        uiState = uiState.copy(pendingPaymentsLoaded = false)
        viewModelScope.launch {
//            loadAllocations()
            val job1 = loadStudentsPendingPayments()
            val job2 = loadLockerPendingPayments()
            val job3 = loadJoiningRequests()
            val job4 = loadSeatRequests()
            val job5 = loadLockerRequests()
            val job6 = loadSeatPaymentRequests()
            val job7 = loadLockerPaymentRequests()
            joinAll(job1, job2, job3, job4, job5, job6, job7)
            uiState = uiState.copy(pendingPaymentsLoaded = true)
        }
    }

    /* ************************************************************************
                                 navigation
  */
    fun navigateToAddOffice() {
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsOwnerApp.OfficeEdit.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToAddShift() {
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsOwnerApp.ShiftEdit.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToPaymentEdit(studentId: Int) {
        appNavigator.tryNavigateToOtherApp(
            "${NavDirectionsOwnerApp.PaymentCreateForStudent.route}${studentId}?paymentType=${DataConstants.Payment.TYPE_MONTHLY_FEE}",
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToLockerPaymentEdit(studentId: Int) {
        appNavigator.tryNavigateToOtherApp(
            "${NavDirectionsOwnerApp.PaymentCreateForStudent.route}${studentId}?paymentType=${DataConstants.Payment.TYPE_LOCKER_FEE}",
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToPendingPayment() {
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsOwnerApp.StudentsPendingPayments.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToLockerPendingPayment(){
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsOwnerApp.StudentsLockerPendingPayments.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToJoiningRequests() {
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsOwnerApp.StudentJoiningRequests.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToSeatRequests() {
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsOwnerApp.OWSeatRequests.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToLockerRequests() {
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsOwnerApp.OWLockerRequests.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToOWSeatAllocationEdit() {
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsOwnerApp.OWSeatAllocationEdit.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToOWLockerAllocationEdit() {
        appNavigator.tryNavigateToOtherApp(
            NavDirectionsOwnerApp.OWLockerAllocationEdit.route,
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToSeatPaymentRequests() {
        navigateToPaymentRequests(DataConstants.PaymentRequest.KIND_SEAT)
    }

    fun navigateToLockerPaymentRequests() {
        navigateToPaymentRequests(DataConstants.PaymentRequest.KIND_LOCKER)
    }

    fun navigateToPaymentRequests(kind: String) {
        appNavigator.tryNavigateToOtherApp(
            "${NavDirectionsOwnerApp.OWPaymentRequests.route}?kind=$kind",
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToDetail(entity: StudentRM) {
        appNavigator.tryNavigateToOtherApp(
            "${NavDirectionsOwnerApp.StudentDetails.route}${entity.id}",
            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }



    fun getShareableMessageForPending(
        pendingPayment: StudentPendingPaymentRM,
        student: StudentRM
    ): String? {
        var breakdown = "Dear ${student.getFullName()},\n\n"

        breakdown += "This is a friendly reminder about seat pending payment.\n\n"

        breakdown += "*Allocation Details:*\n"
        breakdown += "- Office: ${pendingPayment.officeName}\n"
        if (pendingPayment.seatNumber != null) {
            breakdown += "- Seat No: ${pendingPayment.seatNumber}\n"
        }
        if (pendingPayment.lockerNumber != null) {
            breakdown += "- Locker No: ${pendingPayment.lockerNumber}\n"
        }
        breakdown += "\n"

        breakdown += "*Payment Details:*\n"
        breakdown += "- Due Amount: ${pendingPayment.amountDueFormatted}\n"
        breakdown += "- Due Date: ${pendingPayment.dueDateDisplayFull}\n"

        breakdown += "\n"

        breakdown += "Please make the payment at your earliest convenience.\n\n"

        breakdown += "Thank you for your cooperation!\n\n"

        breakdown += "Best regards,\n"
        breakdown += "Library Management Team\n"

        return breakdown
    }

    fun onActiveShiftsChanged(activeShifts: List<ShiftRM>) {
        uiState = uiState.copy(
            activeShifts = activeShifts
        )
    }


    /* ************************************************************************
     *                  Domain
     */

    fun loadStudentsPendingPayments() = viewModelScope.launch {

            val studentPendingResult = mPaymentsRepository.getStudentsPendingFirstPage()
            if (studentPendingResult is DomainResult.Success) {
                uiState = uiState.copy(
                    studentsPendingPayments = studentPendingResult.value.data,
                    totalMonthlyDue = studentPendingResult.value.total
                )
            }

        }

    fun loadLockerPendingPayments() = viewModelScope.launch {

            val lockerPendingResult = mPaymentsRepository.getStudentsLockerPendingFirstPage()
            if (lockerPendingResult is DomainResult.Success) {
                uiState = uiState.copy(
                    lockerPendingPayments = lockerPendingResult.value.data,
                    totalLockerDue = lockerPendingResult.value.total
                )
            }

        }

    fun loadJoiningRequests() = viewModelScope.launch {
        when (val result = mJoinLibraryRepository.getPendingRequests()) {
            is DomainResult.Success -> {
                uiState = uiState.copy(
                    joiningRequestsCount = result.value.size,
                    joiningRequestAvatars = result.value.take(3).map { it.student?.photoPath }
                )
            }
            is DomainResult.Failure -> {
                // Silent failure or log
            }
        }
    }

    fun loadSeatRequests() = viewModelScope.launch {
        val requestTypes = listOf(
            DataConstants.SeatAllocationRequest.TYPE_BOOKING,
            DataConstants.SeatAllocationRequest.TYPE_CHANGE,
            DataConstants.SeatAllocationRequest.TYPE_REMOVE
        )
        when (val result = mSeatRequestRepository.getPendingRequests(requestTypes)) {
            is DomainResult.Success -> {
                uiState = uiState.copy(
                    seatRequestsCount = result.value.size,
                    seatRequestAvatars = result.value.take(3).map { it.student?.photoPath }
                )
            }
            is DomainResult.Failure -> {
                // Silent failure or log
            }
        }
    }

    fun loadLockerRequests() = viewModelScope.launch {
        val requestTypes = listOf(
            DataConstants.LockerAllocationRequest.TYPE_BOOKING,
            DataConstants.LockerAllocationRequest.TYPE_CHANGE,
            DataConstants.LockerAllocationRequest.TYPE_REMOVE
        )
        when (val result = mLockerRequestRepository.getPendingRequests(requestTypes)) {
            is DomainResult.Success -> {
                uiState = uiState.copy(
                    lockerRequestsCount = result.value.size,
                    lockerRequestAvatars = result.value.take(3).map { it.student?.photoPath }
                )
            }
            is DomainResult.Failure -> {
                // Silent failure or log
            }
        }
    }

    fun loadSeatPaymentRequests() = viewModelScope.launch {
        when (val result = mPaymentRequestRepository.getPendingRequests(kind = DataConstants.PaymentRequest.KIND_SEAT)) {
            is DomainResult.Success -> {
                uiState = uiState.copy(
                    seatPaymentRequestsCount = result.value.size,
                    seatPaymentRequestAvatars = result.value.take(3).map { it.student?.photoPath }
                )
            }
            is DomainResult.Failure -> {}
        }
    }

    fun loadLockerPaymentRequests() = viewModelScope.launch {
        when (val result = mPaymentRequestRepository.getPendingRequests(kind = DataConstants.PaymentRequest.KIND_LOCKER)) {
            is DomainResult.Success -> {
                uiState = uiState.copy(
                    lockerPaymentRequestsCount = result.value.size,
                    lockerPaymentRequestAvatars = result.value.take(3).map { it.student?.photoPath }
                )
            }
            is DomainResult.Failure -> {}
        }
    }


    /* *******************************************************************
     *                               Firebase
     */


    /* ******************************************************************************
        *                            Event
        */

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }


    fun triggerEventSnackbar(message: String) {
        uiState = uiState.copy(eventSnackbar = triggered(message))
    }




}