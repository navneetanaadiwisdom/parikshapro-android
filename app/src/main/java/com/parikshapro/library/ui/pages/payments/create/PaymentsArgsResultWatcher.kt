package com.parikshapro.library.ui.pages.payments.create

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.lifecycle.Observer
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.pages.allocations.locker.edit.LockerAllocationEditResultArg
import com.parikshapro.library.ui.pages.allocations.seats.edit.SeatAllocationEditResultArg
import com.parikshapro.library.ui.pages.students.args.StudentResultArg


/**
 * Created by Niraj on 29-08-2025
 */
@Composable
fun PaymentsArgsResultWatcher(
    entry: NavBackStackEntry,
    onReloadRequested: () -> Unit
) {

    val onReload by rememberUpdatedState(onReloadRequested)


    DisposableEffect(entry) {
        val saved = entry.savedStateHandle

        /*val shiftLive =
            saved.getLiveData<ShiftEditResultArg>(ShiftEditResultArg.RESULT_KEY)

        val shiftsLive =
            saved.getLiveData<ShiftsResultArg>(ShiftsResultArg.RESULT_KEY)
        val studentsPendingLive =
            saved.getLiveData<StudentsPendingPaymentArgs>(StudentsPendingPaymentArgs.RESULT_KEY)*/


        val studentLive =
            saved.getLiveData<StudentResultArg>(StudentResultArg.RESULT_KEY)
        val seatAllocationLive =
            saved.getLiveData<SeatAllocationEditResultArg>(
                SeatAllocationEditResultArg.RESULT_KEY
            )
        val lockerAllocationLive =
            saved.getLiveData<LockerAllocationEditResultArg>(
                LockerAllocationEditResultArg.RESULT_KEY
            )


        val studentObserver = Observer<StudentResultArg?> { result ->
            if (result != null) {
                saved.remove<StudentResultArg>(StudentResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        val seatAllocationObserver = Observer<SeatAllocationEditResultArg?> { result ->
            if (result != null) {
                saved.remove<SeatAllocationEditResultArg>(SeatAllocationEditResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        val lockerAllocationObserver = Observer<LockerAllocationEditResultArg?> { result ->
            if (result != null) {
                saved.remove<LockerAllocationEditResultArg>(LockerAllocationEditResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        studentLive.observeForever(studentObserver)
        seatAllocationLive.observeForever(seatAllocationObserver)
        lockerAllocationLive.observeForever(lockerAllocationObserver)

        onDispose {
            studentLive.removeObserver(studentObserver)
            seatAllocationLive.removeObserver(seatAllocationObserver)
            lockerAllocationLive.removeObserver(lockerAllocationObserver)
        }
    }
}
