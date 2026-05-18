package com.parikshapro.library.ui.pages.dashboard

import android.annotation.SuppressLint
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.parikshapro.library.R
import com.parikshapro.library.domain.parts.auth.states.rememberLibraryId
import com.parikshapro.library.domain.parts.tenants.states.rememberTenantById
import com.parikshapro.library.domain.parts.users.states.rememberActiveUserDetails
import com.parikshapro.library.domain.parts.users.states.rememberActiveUserName
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.LocalNavigationState
import com.parikshapro.library.ui.nav.NavigationHelper
import com.parikshapro.library.ui.nav.base.NavigationIntent
import com.parikshapro.library.ui.nav.dashboard.NavDirectionsDashboard
import com.parikshapro.library.ui.nav.dashboard.dashboardGraph
import com.parikshapro.library.ui.pages.dashboard.scaffold.DashboardNavigationItem
import com.parikshapro.library.ui.pages.dashboard.scaffold.DashboardScaffold
import com.parikshapro.library.ui.pages.dashboard.scaffold.DashboardTabItem
import com.parikshapro.library.ui.resources.drawable.TdResDrawable
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import timber.log.Timber

/**
 * Created by Niraj on 6-01-2025.
 */
@SuppressLint("RestrictedApi")
@Composable
fun DashboardPage(
    viewModel: DashboardViewModel = hiltViewModel()
) {

    val snackbarHostState = remember { SnackbarHostState() }

    val context = LocalContext.current

    val navController = rememberNavController()
    LocalNavigationState.dashboardNavigation.setNavController(navController)


    LaunchedEffect(navController) {
        Timber.d("dashboardNavigation LaunchedEffect")
        LocalNavigationState.dashboardNavigation.getNavController.addOnDestinationChangedListener { controller, _, _ ->
            val routes = controller
                .currentDestination?.route
//                .map { it.destination.route }
//                .joinToString(", ")

            viewModel.onCurrentRouteChange(routes)

            /*if (routes == NavDirectionsDashboard.Others.route ||
                routes == NavDirectionsDashboard.Estra.route
            ) {
                viewModel.clearTabSelection()
            }*/


            /*if( routes == NavDirectionsDashboard.SubscriptionRequest.route){
                viewModel.onTabSelect()
            }*/

            // TODO add timer


            Timber.d("dashboardNavigation BackStack: $routes")
        }
    }
    SideEffect {
        Timber.d(" DashboardPage LocalNavigationState: ${LocalNavigationState.dashboardNavigation.getStartDestination}")
    }
    NavigationEffects(
        navigationChannel = viewModel.navigationChannel,
    )

    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    Box() {
        DashboardScreen(
            snackbarHostState, viewModel.uiState,
            onRouteSelected = { viewModel.onRouteSelected(it) },
            onClickInstruction = {viewModel.navigateToInstruction()},
            onClickAccount = {viewModel.navigateToAccount()},
            onClickExport = { viewModel.exportStudentsExcel(context) }
        )

        if (viewModel.uiState.isInProgress) {
            Column(
                Modifier
                    .fillMaxSize()
                    .clickable { }
                    .background(color = Color.Black.copy(alpha = 0.5f)),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.width(64.dp),
                )
            }
        }


    }


}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun DashboardScreen(
    snackbarHostState: SnackbarHostState,
    uiSate: DashboardUiState,
    navController: NavHostController? = null,
    colorScheme: ColorScheme = MaterialTheme.colorScheme,
    onRouteSelected: (tab: DashboardNavigationItem) -> Unit = {},
    onClickInstruction: () -> Unit = {},
    onClickAccount:() -> Unit = {},
    onClickExport: () -> Unit = {}
    ) {
    val lazyListState = rememberLazyListState()

    val scope = rememberCoroutineScope()

    val firstVisibleItemIndex = remember {
        lazyListState.firstVisibleItemIndex
    }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    val isInPreview = LocalInspectionMode.current
    var userDetails by rememberActiveUserDetails()

    var username by rememberActiveUserName()


    var tenantId by rememberLibraryId()
    var tenant by rememberTenantById(tenantId, isLocalFirst = true)

    DashboardScaffold(
        drawerState = drawerState,
        currentTabRoute = uiSate.activeTab,
        tabList = uiSate.navigationTabs,
        otherList = uiSate.drawerOtherRoutes,
        onRouteSelected = {
            if (drawerState.isOpen) {
                scope
                    .launch {
                        drawerState.close()
                    }
            }

            onRouteSelected.invoke(it)
        },
        onClickInstruction = onClickInstruction,
    ) {
        Scaffold(
            modifier = Modifier
//                .imePadding()
                .background(
                    TdResDrawable.surfaceRadialGradient(colorScheme)
                ),
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            topBar = {
                TopAppBar(


                    colors = if (firstVisibleItemIndex > 0) TopAppBarDefaults.topAppBarColors(

                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.1f), //Add your own color here, just to clarify.
                    ) else TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent //Add your own color here, just to clarify.
                    ),

//                TopAppBarDefaults.smallTopAppBarColors(
//                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f),
//                    titleContentColor = MaterialTheme.colorScheme.onSurface,
//                ),
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch {
                                if (drawerState.isClosed) {
                                    drawerState.open()
                                } else {
                                    drawerState.close()
                                }
                            }
                        }) {

                            Icon(
                                painterResource(R.drawable.ic_if_drawer_menu),
                                contentDescription = "Menu"
                            )
                        }
                    },
                    title = {

                        Text(tenant?.organizationName ?: tenantId ?: "",
                            style = TdResTextStyles.h4,)
                    },
                    actions = {
                        if (uiSate.activeTab == NavDirectionsDashboard.Students.route) {
                            IconButton(onClick = onClickExport) {
                                Icon(
                                    painterResource(id = R.drawable.ic_round_download_24),
                                    contentDescription = "Export"
                                )
                            }
                        }

                        StudentAvatarWidget(
                            modifier = Modifier.padding(horizontal = 12.dp).clickable {
                                onClickAccount.invoke()
                            },


                            size = 44.dp,

                            photoPath = userDetails?.photoPath,
                            name = userDetails?.getFullName()?:username
                        )
                    }
                )
            },
        ) { innerPadding ->


//        val modifier = Modifier.padding(innerPadding)


            if (!isInPreview) {
                NavHost(
                    modifier = Modifier
                        .fillMaxSize()
//                            .windowInsetsPadding(WindowInsets.ime.only(WindowInsetsSides.Bottom))
                        .padding(innerPadding)
                        .consumeWindowInsets(innerPadding)
//                            .imePadding()
//                            .consumeWindowInsets(innerPadding) // Prevent inset duplication
//                            .windowInsetsPadding(
//                                // Only apply IME (keyboard) bottom inset, not status/nav bar
//                                WindowInsets.ime.only(WindowInsetsSides.Bottom)
//                            )
//                        .fillMaxSize()
                        .background(
                            TdResDrawable.surfaceRadialGradient(colorScheme)
                        ),

//                        .padding(innerPadding)


                    navController = LocalNavigationState.dashboardNavigation.getNavController,
                    startDestination = UiConstants.AppRoute.DASHBOARD,
//            route = UiConstants.AppRoute.ROOT
                ) {
//            composable(NavDirectionsDashboard.Root.route) { DashboardRootPage() }

                    dashboardGraph(
                        LocalNavigationState.dashboardNavigation,
                        UiConstants.AppRoute.DASHBOARD,
                        snackbarHostState,
                        uiSate,
                    )
                }

            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {

    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        DashboardScreen(snackbarHostState = snackbarHostState, DashboardUiState())
    }
}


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