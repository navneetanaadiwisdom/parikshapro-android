package com.parikshapro.library.ui.pages.allocations.seats.edit

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.lifecycle.Observer
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.pages.shifts.edit.ShiftEditResultArg


/**
 * Created by Niraj on 31-10-2025
 */
@Composable
fun SeatAllocationArgsResultWatcher (
    entry: NavBackStackEntry,
    onReloadRequested: () -> Unit
) {

    val onReload by rememberUpdatedState(onReloadRequested)


    DisposableEffect(entry) {
        val saved = entry.savedStateHandle


        val shiftLive =
            saved.getLiveData<ShiftEditResultArg>(ShiftEditResultArg.RESULT_KEY)

        val shiftObserver = Observer<ShiftEditResultArg?> { result ->
            if (result != null) {
                saved.remove<ShiftEditResultArg>(ShiftEditResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }




        shiftLive.observeForever(shiftObserver)

        onDispose {
            shiftLive.removeObserver(shiftObserver)
        }
    }
}