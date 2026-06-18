package com.parikshapro.library.ui.owner.pages.dashboard.scaffold

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.adaptive.WindowAdaptiveInfo
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.layoutId
import androidx.compose.ui.util.fastFirst
import timber.log.Timber


/**
 * Created by Niraj on 29-07-2025
 */

@Composable
fun DashboardScaffoldLayout(
    drawerState: DrawerState = rememberDrawerState(DrawerValue.Closed),
    windowAdaptiveInfo: WindowAdaptiveInfo = currentWindowAdaptiveInfo(),
    sideContent: @Composable () -> Unit,
    content: @Composable () -> Unit,
) {
    val layoutTypeDrawer = NavigationSuiteScaffoldDefaults
        .calculateFromAdaptiveInfoForPermanentDrawer(windowAdaptiveInfo)
    val isNavigationDrawerPermanent = layoutTypeDrawer == NavigationSuiteType.NavigationDrawer

Timber.d("#99 isNavigationDrawerPermanent: ${isNavigationDrawerPermanent}")
    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = !isNavigationDrawerPermanent,
        drawerContent = {
            if (!isNavigationDrawerPermanent) sideContent()
        },
    ) {

//    DashboardScaffoldDrawer
        Layout({
            // Wrap the navigation suite and content composables each in a Box to not propagate the
            // parent's (Surface) min constraints to its children (see b/312664933).
            Box(Modifier.layoutId(DashboardLayoutSideIdTag)) {

                if (isNavigationDrawerPermanent) sideContent()
            }
            Box(Modifier.layoutId(DashboardLayoutContentIdTag)) { content() }
        }) { measurables, constraints ->
            val looseSideConstraints = constraints.copy(minWidth = 0, minHeight = 0)
            // Find the navigation suite composable through it's layoutId tag
            val navigationPlaceable =
                measurables
                    .fastFirst { it.layoutId == DashboardLayoutSideIdTag }
                    .measure(looseSideConstraints)
//            val isNavigationDrawer = layoutTypeDrawer == NavigationSuiteType.NavigationDrawer
            val layoutHeight = constraints.maxHeight
            val layoutWidth = constraints.maxWidth


            // Find the content composable through it's layoutId tag
            val contentPlaceable =
                measurables
                    .fastFirst { it.layoutId == DashboardLayoutContentIdTag }
                    .measure(

                        if (isNavigationDrawerPermanent) {
                        Timber.d("navigationPlaceable.width: ${navigationPlaceable.width}")
                            constraints.copy(
                                minWidth = layoutWidth - navigationPlaceable.width,
                                maxWidth = layoutWidth - navigationPlaceable.width
                            )

                        } else {
                            constraints
                        }
                    )

            layout(layoutWidth, layoutHeight) {
                if (isNavigationDrawerPermanent) {
                    // Place the navigation component at the start of the screen.
                    navigationPlaceable.placeRelative(0, 0)
                    // Place content to the side of the navigation component.
                    contentPlaceable.placeRelative((navigationPlaceable.width), 0)
                } else {
                    // Place the navigation component at the start of the screen.
                    navigationPlaceable.placeRelative(0, 0)
                    // Place content to the side of the navigation component.
                    contentPlaceable.placeRelative(0, 0)
//                    contentPlaceable.placeRelative((navigationPlaceable.width), 0)
                }
            }
        }
    }

}



private const val DashboardLayoutSideIdTag = "navigationSuite"
private const val DashboardLayoutContentIdTag = "content"