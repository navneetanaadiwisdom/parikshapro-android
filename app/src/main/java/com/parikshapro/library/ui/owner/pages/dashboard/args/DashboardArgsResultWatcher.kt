package com.parikshapro.library.ui.owner.pages.dashboard.args

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.lifecycle.Observer
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.pages.allocations.locker.edit.LockerAllocationEditResultArg
import com.parikshapro.library.ui.pages.allocations.seats.edit.SeatAllocationEditResultArg
import com.parikshapro.library.ui.pages.lockers.LockersResultArg
import com.parikshapro.library.ui.pages.offices.list.OfficesResultArg
import com.parikshapro.library.ui.pages.payments.create.PaymentCreateResultArg
import com.parikshapro.library.ui.pages.payments.edit.PaymentEditResultArg
import com.parikshapro.library.ui.pages.payments.pendings.StudentsPendingPaymentArgs
import com.parikshapro.library.ui.pages.shifts.edit.ShiftEditResultArg
import com.parikshapro.library.ui.pages.shifts.list.ShiftsResultArg
import com.parikshapro.library.ui.pages.students.args.StudentResultArg
import com.parikshapro.library.ui.owner.pages.students.joining_requests.OWStudentJoiningRequestsResultArg
import com.parikshapro.library.ui.owner.pages.notifications.OWNotificationsResultArg
import com.parikshapro.library.ui.owner.pages.lockers.requests.OWLockerRequestsResultArg
import com.parikshapro.library.ui.owner.pages.payments.requests.OWPaymentRequestsResultArg
import com.parikshapro.library.ui.owner.pages.seats.requests.list.OWSeatRequestsResultArg


/**
 * Created by Niraj on 25-08-2025
 */
@Composable
fun DashboardArgsResultWatcher(
    entry: NavBackStackEntry,
    onReloadRequested: () -> Unit
) {
    val onReload by rememberUpdatedState(onReloadRequested)


    DisposableEffect(entry) {
        val saved = entry.savedStateHandle

        val shiftLive =
            saved.getLiveData<ShiftEditResultArg>(ShiftEditResultArg.RESULT_KEY)
        val shiftsLive =
            saved.getLiveData<ShiftsResultArg>(ShiftsResultArg.RESULT_KEY)
        val officesLive =
            saved.getLiveData<OfficesResultArg>(OfficesResultArg.RESULT_KEY)

        val studentsPendingLive =
            saved.getLiveData<StudentsPendingPaymentArgs>(StudentsPendingPaymentArgs.RESULT_KEY)

        val lockersLive =
            saved.getLiveData<LockersResultArg>(LockersResultArg.RESULT_KEY)

        val studentLive =
            saved.getLiveData<StudentResultArg>(StudentResultArg.RESULT_KEY)

        val seatAllocationEditLive =
            saved.getLiveData<SeatAllocationEditResultArg>(SeatAllocationEditResultArg.RESULT_KEY)


        val lockerAllocationEditLive =
            saved.getLiveData<LockerAllocationEditResultArg>(LockerAllocationEditResultArg.RESULT_KEY)

        val paymentEditLive =
            saved.getLiveData<PaymentCreateResultArg>(PaymentCreateResultArg.RESULT_KEY)

        val paymentUpdateLive =
            saved.getLiveData<PaymentEditResultArg>(PaymentEditResultArg.RESULT_KEY)

        val studentJoiningRequestsLive =
            saved.getLiveData<OWStudentJoiningRequestsResultArg>(OWStudentJoiningRequestsResultArg.RESULT_KEY)

        val notificationsLive =
            saved.getLiveData<OWNotificationsResultArg>(OWNotificationsResultArg.RESULT_KEY)

        val paymentRequestsLive =
            saved.getLiveData<OWPaymentRequestsResultArg>(OWPaymentRequestsResultArg.RESULT_KEY)

        val seatRequestsLive =
            saved.getLiveData<OWSeatRequestsResultArg>(OWSeatRequestsResultArg.RESULT_KEY)

        val lockerRequestsLive =
            saved.getLiveData<OWLockerRequestsResultArg>(OWLockerRequestsResultArg.RESULT_KEY)

        val shiftObserver = Observer<ShiftEditResultArg?> { result ->
            if (result != null) {
                saved.remove<ShiftEditResultArg>(ShiftEditResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        val shiftsObserver = Observer<ShiftsResultArg?> { result ->
            if (result != null) {
                saved.remove<ShiftsResultArg>(ShiftsResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        val officesObserver = Observer<OfficesResultArg?> { result ->
            if (result != null) {
                saved.remove<OfficesResultArg>(OfficesResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        val studentsPendingObserver = Observer<StudentsPendingPaymentArgs?> { result ->
            if (result != null) {
                saved.remove<StudentsPendingPaymentArgs>(StudentsPendingPaymentArgs.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        val lockersObserver = Observer<LockersResultArg?> { result ->
            if (result != null) {
                saved.remove<LockersResultArg>(LockersResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        val studentObserver = Observer<StudentResultArg?> { result ->
            if (result != null) {
                saved.remove<StudentResultArg>(StudentResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        val seatAllocationEditObserver = Observer<SeatAllocationEditResultArg?> { result ->
            if (result != null) {
                saved.remove<SeatAllocationEditResultArg>(SeatAllocationEditResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        val lockerAllocationEditObserver = Observer<LockerAllocationEditResultArg?> { result ->
            if (result != null) {
                saved.remove<LockerAllocationEditResultArg>(LockerAllocationEditResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }


        val paymentEditObserver = Observer<PaymentCreateResultArg?> { result ->
            if (result != null) {
                saved.remove<PaymentCreateResultArg>(PaymentCreateResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        val paymentUpdateObserver = Observer<PaymentEditResultArg?> { result ->
            if (result != null) {
                saved.remove<PaymentEditResultArg>(PaymentEditResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        val studentJoiningRequestsObserver = Observer<OWStudentJoiningRequestsResultArg?> { result ->
            if (result != null) {
                saved.remove<OWStudentJoiningRequestsResultArg>(OWStudentJoiningRequestsResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        val notificationsObserver = Observer<OWNotificationsResultArg?> { result ->
            if (result != null) {
                saved.remove<OWNotificationsResultArg>(OWNotificationsResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        val paymentRequestsObserver = Observer<OWPaymentRequestsResultArg?> { result ->
            if (result != null) {
                saved.remove<OWPaymentRequestsResultArg>(OWPaymentRequestsResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        val seatRequestsObserver = Observer<OWSeatRequestsResultArg?> { result ->
            if (result != null) {
                saved.remove<OWSeatRequestsResultArg>(OWSeatRequestsResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        val lockerRequestsObserver = Observer<OWLockerRequestsResultArg?> { result ->
            if (result != null) {
                saved.remove<OWLockerRequestsResultArg>(OWLockerRequestsResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }



        shiftLive.observeForever(shiftObserver)
        shiftsLive.observeForever(shiftsObserver)
        officesLive.observeForever(officesObserver)
        studentsPendingLive.observeForever(studentsPendingObserver)
        lockersLive.observeForever(lockersObserver)
        studentLive.observeForever(studentObserver)
        seatAllocationEditLive.observeForever(seatAllocationEditObserver)
        lockerAllocationEditLive.observeForever(lockerAllocationEditObserver)
        paymentEditLive.observeForever(paymentEditObserver)
        paymentUpdateLive.observeForever(paymentUpdateObserver)
        studentJoiningRequestsLive.observeForever(studentJoiningRequestsObserver)
        notificationsLive.observeForever(notificationsObserver)
        paymentRequestsLive.observeForever(paymentRequestsObserver)
        seatRequestsLive.observeForever(seatRequestsObserver)
        lockerRequestsLive.observeForever(lockerRequestsObserver)

        onDispose {
            shiftLive.removeObserver(shiftObserver)
            shiftsLive.removeObserver(shiftsObserver)
            officesLive.removeObserver(officesObserver)
            studentsPendingLive.removeObserver(studentsPendingObserver)
            lockersLive.removeObserver(lockersObserver)
            studentLive.removeObserver(studentObserver)
            seatAllocationEditLive.removeObserver(seatAllocationEditObserver)
            lockerAllocationEditLive.removeObserver(lockerAllocationEditObserver)
            paymentEditLive.removeObserver(paymentEditObserver)
            paymentUpdateLive.removeObserver(paymentUpdateObserver)
            studentJoiningRequestsLive.removeObserver(studentJoiningRequestsObserver)
            notificationsLive.removeObserver(notificationsObserver)
            paymentRequestsLive.removeObserver(paymentRequestsObserver)
            seatRequestsLive.removeObserver(seatRequestsObserver)
            lockerRequestsLive.removeObserver(lockerRequestsObserver)

        }
    }
}