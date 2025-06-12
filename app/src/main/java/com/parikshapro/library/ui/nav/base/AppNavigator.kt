package com.parikshapro.library.ui.nav.base

import kotlinx.coroutines.channels.Channel

/**
 *Created by Niraj on 03-01-2025
 */
interface AppNavigator {

    val navigationChannel: Channel<NavigationIntent>

    suspend fun navigateBack(
        route: String? = null,
        inclusive: Boolean = false,
    )


    fun tryNavigateBack(
        route: String? = null,
        inclusive: Boolean = false,
    )

    suspend fun navigateToInApp(
        route: String,
        popUpToRoute: String? = null,
        inclusive: Boolean = false,
        isSingleTop: Boolean = false,
    )

    suspend fun navigateToOtherApp(
        route: String?,
        startRoute: String?,
        appRoute: String? = null,
        popUpToRoute: String? = null,
        inclusive: Boolean = false,
        isSingleTop: Boolean = false,
    )


    fun tryNavigateToInApp(
        route: String,
        popUpToRoute: String? = null,
        inclusive: Boolean = false,
        isSingleTop: Boolean = false,
    )
    fun tryNavigateToOtherApp(
        route: String?,
        startRoute: String?,
        appRoute: String? = null,
        popUpToRoute: String? = null,
        inclusive: Boolean = false,
        isSingleTop: Boolean = false,
    )

}

sealed class NavigationIntent {
    data class NavigationIntentBack(
        val route: String? = null,
        val inclusive: Boolean = false,
        val selfAppRoute: String? = null,
    ) : NavigationIntent()

    data class NavigationIntentInApp(
        val route: String,
        val popUpToRoute: String? = null,
        val inclusive: Boolean = false,
        val isSingleTop: Boolean = false,

        val selfAppRoute: String? = null,
    ) : NavigationIntent()

    data class NavigationIntentOtherApp(
        val route: String?,
        val startRoute: String?,
        val appRoute: String? = null,
        val popUpToInRoute: String? = null,
        val inclusive: Boolean = false,
        val isSingleTop: Boolean = false,
        val selfAppRoute: String? = null,

        ) : NavigationIntent()
}