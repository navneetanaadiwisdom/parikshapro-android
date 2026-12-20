package com.parikshapro.library.ui.owner.pages.lockers.requests.args

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.lifecycle.Observer
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.owner.pages.lockers.requests.OWLockerRequestsResultArg
import com.parikshapro.library.ui.pages.allocations.locker.edit.LockerAllocationEditResultArg

@Composable
fun OWLockerRequestsArgsResultWatcher(
    entry: NavBackStackEntry?,
    onReloadRequested: () -> Unit
) {
    if (entry == null) return
    val onReload by rememberUpdatedState(onReloadRequested)

    DisposableEffect(entry) {
        val saved = entry.savedStateHandle
        val lockerAllocationLive = saved.getLiveData<LockerAllocationEditResultArg>(
            LockerAllocationEditResultArg.RESULT_KEY
        )
        val lockerRequestsLive = saved.getLiveData<OWLockerRequestsResultArg>(
            OWLockerRequestsResultArg.RESULT_KEY
        )

        val lockerObserver = Observer<LockerAllocationEditResultArg?> { result ->
            if (result != null) {
                saved.remove<LockerAllocationEditResultArg>(LockerAllocationEditResultArg.RESULT_KEY)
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

        lockerAllocationLive.observeForever(lockerObserver)
        lockerRequestsLive.observeForever(lockerRequestsObserver)

        onDispose {
            lockerAllocationLive.removeObserver(lockerObserver)
            lockerRequestsLive.removeObserver(lockerRequestsObserver)
        }
    }
}
