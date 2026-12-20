package com.parikshapro.library.ui.owner.pages.payments.requests.args

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.lifecycle.Observer
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.owner.pages.payments.requests.OWPaymentRequestsResultArg

@Composable
fun OWPaymentRequestsArgsResultWatcher(
    entry: NavBackStackEntry?,
    onReloadRequested: () -> Unit
) {
    if (entry == null) return
    val onReload by rememberUpdatedState(onReloadRequested)

    DisposableEffect(entry) {
        val saved = entry.savedStateHandle
        val paymentRequestsLive = saved.getLiveData<OWPaymentRequestsResultArg>(
            OWPaymentRequestsResultArg.RESULT_KEY
        )

        val observer = Observer<OWPaymentRequestsResultArg?> { result ->
            if (result != null) {
                saved.remove<OWPaymentRequestsResultArg>(OWPaymentRequestsResultArg.RESULT_KEY)
                if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    onReload()
                }
            }
        }

        paymentRequestsLive.observeForever(observer)

        onDispose {
            paymentRequestsLive.removeObserver(observer)
        }
    }
}
