package com.parikshapro.library.ui.student.pages.dashboard.home.args

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.lifecycle.Observer
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.student.pages.notifications.STNotificationsResultArg

/**
 * Created by Niraj Agent on 20-10-2026
 */
@Composable
fun STStudentHomeArgsResultWatcher(
    entry: NavBackStackEntry?,
    onNotificationResult: (STNotificationsResultArg) -> Unit
) {
    if (entry == null) return
    val onResult by rememberUpdatedState(onNotificationResult)

    DisposableEffect(entry) {
        val saved = entry.savedStateHandle
        val notificationsLive =
            saved.getLiveData<STNotificationsResultArg>(STNotificationsResultArg.RESULT_KEY)

        val notificationsObserver = Observer<STNotificationsResultArg?> { result ->
            if (result != null) {
                saved.remove<STNotificationsResultArg>(STNotificationsResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onResult(result)
                }
            }
        }

        notificationsLive.observeForever(notificationsObserver)

        onDispose {
            notificationsLive.removeObserver(notificationsObserver)
        }
    }
}
