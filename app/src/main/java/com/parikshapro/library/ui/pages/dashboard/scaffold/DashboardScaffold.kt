package com.parikshapro.library.ui.pages.dashboard.scaffold

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.SnackbarHostState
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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.window.core.layout.WindowWidthSizeClass
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.pages.dashboard.scaffold.DashboardTabItem
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import timber.log.Timber


/**
 * Created by Niraj on 6/01/2025
 */

@Composable
fun DashboardScaffold(

    modifier: Modifier = Modifier,
    drawerState: DrawerState = rememberDrawerState(DrawerValue.Closed),
    currentTabRoute: String? = null,
    tabList: List<DashboardNavigationItem> =  listOf(),
    otherList: List<DashboardNavigationItem> = listOf(),

    onRouteSelected: (tab: DashboardNavigationItem) -> Unit = {},
    onClickInstruction: () -> Unit = {},
//    onTabSelected: (tab: DashboardNavigationItem) -> Unit = {},
    content: @Composable () -> Unit,

    ) {

    DashboardScaffoldLayout(drawerState, sideContent = {
        DashboardScaffoldDrawer(
            tabList = tabList,
            otherList= otherList,
            onRouteSelected = onRouteSelected,
            selectedRoute = currentTabRoute,
            onClickInstruction= onClickInstruction,
//            onRouteSelected =
        )
    }) {
        DashboardScaffoldInner(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.ime),
            currentTabRoute = currentTabRoute,
            onTabSelected = onRouteSelected,
            tabList = tabList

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
    tabList: List<DashboardNavigationItem> =  listOf(),

    onTabSelected: (tab: DashboardNavigationItem) -> Unit = {},
    content: @Composable () -> Unit,

    ) {

    Timber.d("windowAdaptiveInfo: ${windowAdaptiveInfo.windowPosture}")
    Timber.d("windowAdaptiveInfo: ${windowAdaptiveInfo.windowSizeClass}")

    val layoutTypeTab = NavigationSuiteScaffoldDefaults
        .calculateFromAdaptiveInfoForTab(windowAdaptiveInfo)

    val navigationSelectedItemColor = MaterialTheme.colorScheme.onPrimaryContainer;

    val navigationContentColor = MaterialTheme.colorScheme.onSurfaceVariant
    val navigationIndicatorColor = MaterialTheme.colorScheme.primaryContainer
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

//    val navigation = UiConstants.DashboardRoutes.TABS.map {
//        DashboardTabItem(
//            tabName = UiConstants.DashboardRoutes.ROUTE_NAMES.getOrDefault(it, ""),
//            inApp = true, tabRoute = it
//        )
//    }

//    val tabNavigation = UiConstants.DashboardRoutes.TAB_ITEMS

    NavigationSuiteScaffold(


        navigationSuiteItems = {
            tabList.forEach {

                item(
                    selected = currentTabRoute == it.route,
                    icon = {
                        UiConstants.DashboardRoutes.ROUTE_ICONS[it.route]?.let { icon ->
                            Icon(painterResource(icon), contentDescription = it.label)
                        }
                    },
                    label = {
                        Text(
                            UiConstants.DashboardRoutes.ROUTE_NAMES.getOrDefault(
                                key = it.route,
                                defaultValue = ""
                            )
                        )

                    },
                    onClick = {
                        onTabSelected(it)
                    }
                )
            }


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





fun NavigationSuiteScaffoldDefaults.calculateFromAdaptiveInfoForPermanentDrawer(adaptiveInfo: WindowAdaptiveInfo): NavigationSuiteType {


//
    var layoutType = calculateFromAdaptiveInfo(adaptiveInfo);
    with(adaptiveInfo) {
        if (layoutType == NavigationSuiteType.NavigationRail && windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED
        ) {
            layoutType = NavigationSuiteType.NavigationDrawer
        }
    }

    return layoutType

}


fun NavigationSuiteScaffoldDefaults.calculateFromAdaptiveInfoForTab(adaptiveInfo: WindowAdaptiveInfo): NavigationSuiteType {

    return with(adaptiveInfo) {
        if (
            windowPosture.isTabletop ||
            windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.COMPACT
        ) {
            Timber.d("calculateFromAdaptiveInfoForTab: 1")
            NavigationSuiteType.NavigationBar
        } else if (windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.MEDIUM
        ) {
            Timber.d("calculateFromAdaptiveInfoForTab: 2")
            NavigationSuiteType.NavigationRail
        } else if (windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED
        ) {
            Timber.d("calculateFromAdaptiveInfoForTab: 2")
            NavigationSuiteType.None
        } else {
            Timber.d("calculateFromAdaptiveInfoForTab: 3")

            NavigationSuiteType.None
        }
    }

//    return  layoutType

}


@Preview(showBackground = true, widthDp = 1500)
@Composable
fun DashboardScaffoldPreview() {

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true)  {
        DashboardScaffold(

            tabList = UiConstants.DashboardTabs.TAB_ITEMS,
            drawerState = drawerState
        ) {

        }
    }
}