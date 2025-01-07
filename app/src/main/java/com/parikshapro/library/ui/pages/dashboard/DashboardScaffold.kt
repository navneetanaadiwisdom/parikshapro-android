package com.parikshapro.library.ui.pages.dashboard

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.WindowAdaptiveInfo
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteItemColors
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowHeightSizeClass
import androidx.window.core.layout.WindowWidthSizeClass
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.pages.dashboard.tabs.DashboardTabItem
import timber.log.Timber


/**
 * Created by Niraj on 6/01/2025
 */

@Composable
fun DashboardScaffold(

    modifier: Modifier = Modifier,
    drawerState: DrawerState = rememberDrawerState(DrawerValue.Closed),
    currentTabRoute: String? = null,

    content: @Composable () -> Unit,
){

    DashboardScaffoldDrawer(drawerState) {
        DashboardScaffoldInner(
            currentTabRoute = currentTabRoute
        ) {
            content()
        }
    }

}


@Composable
fun DashboardScaffoldInner(

    modifier: Modifier = Modifier,
    windowAdaptiveInfo: WindowAdaptiveInfo = currentWindowAdaptiveInfo(),

    currentTabRoute: String? = null,

    content: @Composable () -> Unit,
){

    Timber.d("windowAdaptiveInfo: ${windowAdaptiveInfo.windowPosture}")
    Timber.d("windowAdaptiveInfo: ${windowAdaptiveInfo.windowSizeClass}")

    val layoutTypeTab = NavigationSuiteScaffoldDefaults
        .calculateFromAdaptiveInfoForTab(windowAdaptiveInfo)

    val navigationSelectedItemColor = MaterialTheme.colorScheme.onPrimaryContainer;

    val navigationContentColor = MaterialTheme.colorScheme.onSurfaceVariant
    val  navigationIndicatorColor = MaterialTheme.colorScheme.primaryContainer
    val navigationSuiteItemColors = NavigationSuiteItemColors(
        navigationBarItemColors = NavigationBarItemDefaults.colors(
            selectedIconColor = navigationSelectedItemColor,
            unselectedIconColor = navigationContentColor,
            selectedTextColor = navigationSelectedItemColor,
            unselectedTextColor = navigationContentColor,
            indicatorColor = navigationIndicatorColor,
        ),
        navigationRailItemColors = NavigationRailItemDefaults.colors(
            selectedIconColor = navigationSelectedItemColor,
            unselectedIconColor = navigationContentColor,
            selectedTextColor = navigationSelectedItemColor,
            unselectedTextColor = navigationContentColor,
            indicatorColor = navigationIndicatorColor,
        ),
        navigationDrawerItemColors = NavigationDrawerItemDefaults.colors(
            selectedIconColor = navigationSelectedItemColor,
            unselectedIconColor = navigationContentColor,
            selectedTextColor = navigationSelectedItemColor,
            unselectedTextColor = navigationContentColor,
        ),
    )

    val navigation = UiConstants.DashboardRoutes.TABS.map { DashboardTabItem(tabName = UiConstants.DashboardRoutes.ROUTE_NAMES.getOrDefault(it, ""),
        inApp = true, tabRoute = it) }

    NavigationSuiteScaffold(


        navigationSuiteItems = {
            navigation.forEach {

                item(
                    selected = currentTabRoute== it.tabRoute,
                    icon = {
                        UiConstants.DashboardRoutes.ROUTE_ICONS[it.tabRoute]?.let {
                            icon -> Icon(painterResource(icon), contentDescription = it.tabName)
                        }
                    },
                    label = {
                    Text(UiConstants.DashboardRoutes.ROUTE_NAMES.getOrDefault(
                        key = it.tabRoute,
                        defaultValue = ""
                    ))

                    },
                    onClick = {

                    }

                )

            }

            /*
            item(
                selected = selected,
                onClick = { appState.navigateToTopLevelDestination(destination) },
                icon = {
                    Icon(
                        imageVector = destination.unselectedIcon,
                        contentDescription = null,
                    )
                },
                selectedIcon = {
                    Icon(
                        imageVector = destination.selectedIcon,
                        contentDescription = null,
                    )
                },
                label = { Text(stringResource(destination.iconTextId)) },
                modifier =
                Modifier
                    .testTag("NiaNavItem")
                    .then(if (hasUnread) Modifier.notificationDot() else Modifier),
            )


             */
//            NiaNavigationSuiteScope(
//                navigationSuiteScope = this,
//                navigationSuiteItemColors = navigationSuiteItemColors,
//            ).run(navigationSuiteItems)
        },
        layoutType = layoutTypeTab,
        containerColor = Color.Transparent,
        navigationSuiteColors = NavigationSuiteDefaults.colors(
            navigationBarContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
//            navigationBarContentColor = navigationContentColor,
            navigationRailContainerColor = Color.Transparent,
        ),

        modifier = modifier,
    ) {
        content()
    }



}


@Composable
fun DashboardScaffoldDrawer(
    drawerState: DrawerState = rememberDrawerState(DrawerValue.Closed),
    windowAdaptiveInfo: WindowAdaptiveInfo = currentWindowAdaptiveInfo(),

    content: @Composable () -> Unit,
){
    val layoutTypeDrawer = NavigationSuiteScaffoldDefaults
        .calculateFromAdaptiveInfoForDrawer(windowAdaptiveInfo)


    ModalNavigationDrawer(

        drawerContent = {
            ModalDrawerSheet {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Spacer(Modifier.height(12.dp))
                    Text("Drawer Title", modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.titleLarge)
                    HorizontalDivider()

                    Text("Section 1", modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.titleMedium)

                    Spacer(Modifier.height(12.dp))
                }
            }
        },
        drawerState = drawerState
    ) {

        content()

    }

}

fun NavigationSuiteScaffoldDefaults.calculateFromAdaptiveInfoForDrawer(adaptiveInfo: WindowAdaptiveInfo) : NavigationSuiteType {

//    var layoutType =  with(adaptiveInfo) {
//        if (
//            windowPosture.isTabletop ||
//            windowSizeClass.windowHeightSizeClass == WindowHeightSizeClass.COMPACT
//        ) {
//            NavigationSuiteType.NavigationBar
//        } else if (
//            windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED ||
//            windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.MEDIUM
//        ) {
//            NavigationSuiteType.NavigationRail
//        } else {
//            NavigationSuiteType.NavigationDrawer
//        }
//    }
//
    var layoutType =  calculateFromAdaptiveInfo(adaptiveInfo);

    if(layoutType== NavigationSuiteType.NavigationBar){
        return NavigationSuiteType.NavigationDrawer
    }

    return  layoutType

}


fun NavigationSuiteScaffoldDefaults.calculateFromAdaptiveInfoForTab(adaptiveInfo: WindowAdaptiveInfo) : NavigationSuiteType {

    return   with(adaptiveInfo) {
        if (
            windowPosture.isTabletop ||
            windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.COMPACT
        ) {
            Timber.d("calculateFromAdaptiveInfoForTab: 1")
            NavigationSuiteType.NavigationBar
        } else if ( windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.MEDIUM
        ) {
            Timber.d("calculateFromAdaptiveInfoForTab: 2")
            NavigationSuiteType.NavigationRail
        } else {
            Timber.d("calculateFromAdaptiveInfoForTab: 3")

            NavigationSuiteType.None
        }
    }

//    return  layoutType

}


