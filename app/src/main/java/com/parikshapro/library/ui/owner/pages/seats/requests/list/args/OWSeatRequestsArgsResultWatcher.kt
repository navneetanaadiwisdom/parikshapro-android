package com.parikshapro.library.ui.owner.pages.seats.requests.list.args

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.lifecycle.Observer
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.pages.allocations.seats.edit.SeatAllocationEditResultArg

@Composable
fun OWSeatRequestsArgsResultWatcher(
    entry: NavBackStackEntry?,
    onReloadRequested: () -> Unit
) {
    if (entry == null) return
    val onReload by rememberUpdatedState(onReloadRequested)

    DisposableEffect(entry) {
        val saved = entry.savedStateHandle
        val seatAllocationLive = saved.getLiveData<SeatAllocationEditResultArg>(
            SeatAllocationEditResultArg.RESULT_KEY
        )

        val seatObserver = Observer<SeatAllocationEditResultArg?> { result ->
            if (result != null) {
                saved.remove<SeatAllocationEditResultArg>(SeatAllocationEditResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        seatAllocationLive.observeForever(seatObserver)

        onDispose {
            seatAllocationLive.removeObserver(seatObserver)
        }
    }
}
