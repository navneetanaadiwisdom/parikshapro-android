package com.parikshapro.library.ui.student.pages.dashboard.spaces.args

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.lifecycle.Observer
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.student.pages.allocations.lockers.STLockerAllocationEditResultArg
import com.parikshapro.library.ui.student.pages.allocations.seats.STSeatAllocationEditResultArg

@Composable
fun STStudentSpacesArgsResultWatcher(
    entry: NavBackStackEntry?,
    onReloadRequested: () -> Unit
) {
    if (entry == null) return
    val onReload by rememberUpdatedState(onReloadRequested)

    DisposableEffect(entry) {
        val saved = entry.savedStateHandle
        val seatAllocationLive = saved.getLiveData<STSeatAllocationEditResultArg>(
            STSeatAllocationEditResultArg.RESULT_KEY
        )
        val lockerAllocationLive = saved.getLiveData<STLockerAllocationEditResultArg>(
            STLockerAllocationEditResultArg.RESULT_KEY
        )

        val seatObserver = Observer<STSeatAllocationEditResultArg?> { result ->
            if (result != null) {
                saved.remove<STSeatAllocationEditResultArg>(STSeatAllocationEditResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        val lockerObserver = Observer<STLockerAllocationEditResultArg?> { result ->
            if (result != null) {
                saved.remove<STLockerAllocationEditResultArg>(STLockerAllocationEditResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        seatAllocationLive.observeForever(seatObserver)
        lockerAllocationLive.observeForever(lockerObserver)

        onDispose {
            seatAllocationLive.removeObserver(seatObserver)
            lockerAllocationLive.removeObserver(lockerObserver)
        }
    }
}
