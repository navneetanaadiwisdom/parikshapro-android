package com.parikshapro.library.ui.pages.dashboard

import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.layoutId
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastFirst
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

    onTabSelected: (tab: DashboardTabItem) -> Unit = {},
    content: @Composable () -> Unit,

    ) {

    DashboardScaffoldLayout(drawerState, sideContent = {
        DashboardScaffoldDrawer()
    }) {
        DashboardScaffoldInner(
            currentTabRoute = currentTabRoute,
            onTabSelected = onTabSelected

        ) {
            content()
        }
    }

}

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
            val looseConstraints = constraints.copy(minWidth = 0, minHeight = 0)
            // Find the navigation suite composable through it's layoutId tag
            val navigationPlaceable =
                measurables
                    .fastFirst { it.layoutId == DashboardLayoutSideIdTag }
                    .measure(looseConstraints)
            val isNavigationDrawer = layoutTypeDrawer == NavigationSuiteType.NavigationDrawer
            val layoutHeight = constraints.maxHeight
            val layoutWidth = constraints.maxWidth
            // Find the content composable through it's layoutId tag
            val contentPlaceable =
                measurables
                    .fastFirst { it.layoutId == DashboardLayoutContentIdTag }
                    .measure(
                        if (isNavigationDrawer) {
                            constraints.copy(
                                minWidth = layoutWidth - navigationPlaceable.width,
                                maxWidth = layoutWidth - navigationPlaceable.width
                            )

                        } else {
                            constraints
                        }
                    )

            layout(layoutWidth, layoutHeight) {
                if (isNavigationDrawer) {
                    // Place the navigation component at the start of the screen.
                    navigationPlaceable.placeRelative(0, 0)
                    // Place content to the side of the navigation component.
                    contentPlaceable.placeRelative((navigationPlaceable.width), 0)
                } else {
                    // Place the navigation component at the start of the screen.
                    navigationPlaceable.placeRelative(0, 0)
                    // Place content to the side of the navigation component.
                    contentPlaceable.placeRelative((navigationPlaceable.width), 0)
                }
            }
        }
    }

}


@Composable
fun DashboardScaffoldInner(

    modifier: Modifier = Modifier,
    windowAdaptiveInfo: WindowAdaptiveInfo = currentWindowAdaptiveInfo(),

    currentTabRoute: String? = null,

    onTabSelected: (tab: DashboardTabItem) -> Unit = {},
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

    val navigation = UiConstants.DashboardRoutes.TABS.map {
        DashboardTabItem(
            tabName = UiConstants.DashboardRoutes.ROUTE_NAMES.getOrDefault(it, ""),
            inApp = true, tabRoute = it
        )
    }

    NavigationSuiteScaffold(


        navigationSuiteItems = {
            navigation.forEach {

                item(
                    selected = currentTabRoute == it.tabRoute,
                    icon = {
                        UiConstants.DashboardRoutes.ROUTE_ICONS[it.tabRoute]?.let { icon ->
                            Icon(painterResource(icon), contentDescription = it.tabName)
                        }
                    },
                    label = {
                        Text(
                            UiConstants.DashboardRoutes.ROUTE_NAMES.getOrDefault(
                                key = it.tabRoute,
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


@Composable
fun DashboardScaffoldDrawer(
) {
    ModalDrawerSheet {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(Modifier.height(12.dp))
            Text(
                "Drawer Title",
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.titleLarge
            )
            HorizontalDivider()

            Text(
                "Section 1",
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(12.dp))
        }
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


private const val DashboardLayoutSideIdTag = "navigationSuite"
private const val DashboardLayoutContentIdTag = "content"

