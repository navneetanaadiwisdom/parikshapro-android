package com.parikshapro.library.ui.nav

import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.parikshapro.library.ui.nav.base.NavigationIntent
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow


/**
 * Created by Niraj on 18-06-2026
 */


@Composable
fun NavigationEffects(
    navigationChannel: Channel<NavigationIntent>,
//    navHostController: NavHostController
) {
    val activity = (LocalActivity.current)
    LaunchedEffect(activity, navigationChannel) {
        navigationChannel.receiveAsFlow().collect { intent ->
            if (activity?.isFinishing == true) {
                return@collect
            }
            when (intent) {
                is NavigationIntent.NavigationIntentBack<*> -> {

                    NavigationHelper.navigateBack(intent)
                }

                is NavigationIntent.NavigationIntentInApp -> {
                    NavigationHelper.navigationIntentInApp(intent)
                }

                is NavigationIntent.NavigationIntentOtherApp -> {
                    NavigationHelper.navigationIntentOtherApp(intent)
                }
            }
        }
    }
}