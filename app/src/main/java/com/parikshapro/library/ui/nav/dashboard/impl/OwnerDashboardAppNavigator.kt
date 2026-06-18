package com.parikshapro.library.ui.nav.dashboard.impl

import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.nav.base.NavigationIntent
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.channels.Channel
import javax.inject.Inject

/**
 *Created by Niraj on 3-01-2025
 */
class OwnerDashboardAppNavigator @Inject constructor() :
    AppNavigator {

    override val navigationChannel = Channel<NavigationIntent>(
        capacity = Int.MAX_VALUE,
        onBufferOverflow = BufferOverflow.DROP_LATEST,
    )
    override suspend fun navigateBack(route: String?, inclusive: Boolean) {
        navigationChannel.send(
            NavigationIntent.NavigationIntentBack<Any?>(
                route = route,
                inclusive = inclusive,
                selfAppRoute = UiConstants.AppRoute.OWNER_DASHBOARD,
            )
        )
    }

    override fun <T> tryNavigateBack(route: String?, inclusive: Boolean, result: T?,

                                     resultKey: String?) {
        navigationChannel.trySend(
            NavigationIntent.NavigationIntentBack(
                route = route,
                inclusive = inclusive,
                selfAppRoute = UiConstants.AppRoute.OWNER_DASHBOARD,
                result =  result,
                resultKey = resultKey

            )
        )
    }


    override suspend fun navigateToInApp(
        route: String,
        popUpToRoute: String?,
        inclusive: Boolean,
        isSingleTop: Boolean
    ) {

        navigationChannel.send(
            NavigationIntent.NavigationIntentInApp(
                route = route,

                popUpToRoute = popUpToRoute,
                inclusive = inclusive,
                isSingleTop = isSingleTop,
                selfAppRoute = UiConstants.AppRoute.OWNER_DASHBOARD
            )
        )


    }

    override suspend fun navigateToOtherApp(
        route: String?,
        startRoute: String?,
        appRoute: String?,
        popUpToRoute: String?,
        inclusive: Boolean,
        isSingleTop: Boolean
    ) {
        navigationChannel.send(
            NavigationIntent.NavigationIntentOtherApp(
                route = route,
                startRoute = startRoute,
                popUpToInRoute = popUpToRoute,
                appRoute = appRoute,
                inclusive = inclusive,
                isSingleTop = isSingleTop,
                selfAppRoute = UiConstants.AppRoute.OWNER_DASHBOARD
            )
        )
    }

    override fun tryNavigateToInApp(
        route: String,
        popUpToRoute: String?,
        inclusive: Boolean,
        isSingleTop: Boolean
    ) {
        navigationChannel.trySend(
            NavigationIntent.NavigationIntentInApp(
                route = route,

                popUpToRoute = popUpToRoute,
                inclusive = inclusive,
                isSingleTop = isSingleTop,
                selfAppRoute = UiConstants.AppRoute.OWNER_DASHBOARD
            )
        )
    }

    override  fun tryNavigateToOtherApp(
        route: String?,
        startRoute: String?,
        appRoute: String?,
        popUpToRoute: String?,
        inclusive: Boolean,
        isSingleTop: Boolean
    ) {
        navigationChannel.trySend(
            NavigationIntent.NavigationIntentOtherApp(
                route = route,
                startRoute = startRoute,
                popUpToInRoute = popUpToRoute,
                appRoute = appRoute,
                inclusive = inclusive,
                isSingleTop = isSingleTop,
                selfAppRoute = UiConstants.AppRoute.OWNER_DASHBOARD
            )
        )
    }
}