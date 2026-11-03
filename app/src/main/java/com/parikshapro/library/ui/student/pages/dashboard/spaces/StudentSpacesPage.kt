package com.parikshapro.library.ui.student.pages.dashboard.spaces

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.Observer
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.branch.student.STDummyDataTenant
import com.parikshapro.library.types.branch.student.STTenantRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.LocalNavigationState
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.student.pages.allocations.lockers.STLockerAllocationEditResultArg
import com.parikshapro.library.ui.student.pages.allocations.seats.STSeatAllocationEditResultArg
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.v2.buttons.AppIconButtonV2Widget
import com.parikshapro.library.ui.widgets.v2.buttons.SolidButtonV2Widget
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj on 20-06-2026
 */

@Composable
fun StudentSpacesPage(
    viewModel: StudentSpacesViewModel = hiltViewModel()
) {
    val navController = LocalNavigationState.rootNavigation.getNavController

    val backStackEntry = navController.currentBackStackEntry
    if (backStackEntry != null) {
        DisposableEffect(backStackEntry) {
            val saved = backStackEntry.savedStateHandle
            val seatAllocationLive = saved.getLiveData<STSeatAllocationEditResultArg>(
                STSeatAllocationEditResultArg.RESULT_KEY
            )
            val lockerAllocationLive = saved.getLiveData<STLockerAllocationEditResultArg>(
                STLockerAllocationEditResultArg.RESULT_KEY
            )

            val seatObserver = Observer<STSeatAllocationEditResultArg?> { result ->
                if (result != null) {
                    saved.remove<STSeatAllocationEditResultArg>(STSeatAllocationEditResultArg.RESULT_KEY)
                    if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                        viewModel.loadSpaces()
                    }
                }
            }

            val lockerObserver = Observer<STLockerAllocationEditResultArg?> { result ->
                if (result != null) {
                    saved.remove<STLockerAllocationEditResultArg>(STLockerAllocationEditResultArg.RESULT_KEY)
                    if (result.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                        viewModel.loadSpaces()
                    }
                }
            }

            seatAllocationLive.observeForever(seatObserver)
            lockerAllocationLive.observeForever(lockerObserver)

            onDispose {
                seatAllocationLive.removeObserver(seatObserver)
                lockerAllocationLive.removeObserver(lockerObserver)
            }
        }
    }

    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        var isInitial = true
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                if (isInitial) {
                    isInitial = false
                } else {
                    viewModel.loadSpaces()
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    val snackbarHostState = remember { SnackbarHostState() }

    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    StudentSpacesScreen(
        uiState = viewModel.uiState,
        snackbarHostState = snackbarHostState,
        onAddSpace = viewModel::onAddSpace,
        onChangeSeat = viewModel::onChangeSeat,
        onAddSeat = viewModel::onAddSeat,
        onChangeLocker = viewModel::onChangeLocker,
        onAddLocker = viewModel::onAddLocker,
        onPayNow = viewModel::onPayNow,
        onCancelJoin = viewModel::onCancelJoin,
        onCancelSeatPending = viewModel::onCancelSeatPending,
        onCancelLockerPending = viewModel::onCancelLockerPending
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentSpacesScreen(
    uiState: StudentSpacesUiState,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    onAddSpace: () -> Unit = {},
    onChangeSeat: (String) -> Unit = {},
    onAddSeat: (String) -> Unit = {},
    onChangeLocker: (String) -> Unit = {},
    onAddLocker: (String) -> Unit = {},
    onPayNow: () -> Unit = {},
    onCancelJoin: (STTenantRM) -> Unit = {},
    onCancelSeatPending: (STTenantRM) -> Unit = {},
    onCancelLockerPending: (STTenantRM) -> Unit = {}
) {
    val lazyListState = rememberLazyListState()
    val isScrolled by remember {
        derivedStateOf {
            lazyListState.firstVisibleItemIndex > 0 || lazyListState.firstVisibleItemScrollOffset > 0
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {

            val backgroundColor by animateColorAsState(
                targetValue = if (isScrolled) MaterialTheme.colorScheme.surface else Color.Transparent,
                label = "topBarBackground"
            )

            TopAppBar(
                title = {
                    Text(
                        text = "Spaces",
                        style = TdResTextStyles.h3SemiBold
                    )
                },
                actions = {
                    AppIconButtonV2Widget(
                        icon = {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_if_add),
                                contentDescription = "Add Space",
                                modifier = Modifier.size(TdResDimens.dp24)
                            )
                        },
                        enabled = true,
                        onClick = onAddSpace
                    )
                    Spacer(modifier = Modifier.width(TdResDimens.dp24))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = backgroundColor,
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                    actionIconContentColor = MaterialTheme.colorScheme.onSurface
                ),
            )
        }
    ) { paddingValues ->
        if (uiState.isLoading && uiState.spaces.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = TdResColors.ParikshaProPurple)
            }
        } else if (uiState.spaces.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = TdResDimens.dp24),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .clip(RoundedCornerShape(TdResDimens.dp24))
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(
                                        TdResColors.ParikshaProPurple.copy(alpha = 0.1f),
                                        TdResColors.ParikshaProPurple.copy(alpha = 0.05f)
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_if_book_saved),
                            contentDescription = null,
                            tint = TdResColors.ParikshaProPurple,
                            modifier = Modifier.size(TdResDimens.dp40)
                        )
                    }

                    Spacer(modifier = Modifier.height(TdResDimens.dp24))

                    Text(
                        text = "No Spaces Added Yet",
                        style = TdResTextStyles.h4SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(TdResDimens.dp8))

                    Text(
                        text = "Join a library by scanning their QR code or entering their library code to access your seat, locker, and payment details.",
                        style = TdResTextStyles.p1,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(TdResDimens.dp32))

                    SolidButtonV2Widget(
                        label = "Join Library",
                        colorPrimary = TdResColors.ParikshaProPurple,
                        enabled = true,
                        onClick = onAddSpace,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                state = lazyListState,
                contentPadding = PaddingValues(
                    start = TdResDimens.dp24,
                    end = TdResDimens.dp24,
                    top = paddingValues.calculateTopPadding(),
                    bottom = TdResDimens.dp24
                ),
                verticalArrangement = Arrangement.spacedBy(TdResDimens.dp24)
            ) {
                items(uiState.spaces) { tenant ->
                    StudentSpaceItemV2(
                        tenant = tenant,
                        onCancelJoin = { onCancelJoin(tenant) },
                        onChangeSeat = {
                            tenant.tenantId?.let { id ->
                                onChangeSeat(id)
                            }
                        },
                        onAddSeat = {
                            tenant.tenantId?.let { id ->
                                onAddSeat(id)
                            }
                        },
                        onCancelSeatPending = { onCancelSeatPending(tenant) },
                        onCancelSeatRemove = { onCancelSeatPending(tenant) },
                        onEditSeatPending = {
                            tenant.tenantId?.let { id ->
                                onChangeSeat(id)
                            }
                        },
                        onChangeLocker = {
                            tenant.tenantId?.let { id ->
                                onChangeLocker(id)
                            }
                        },
                        onAddLocker = {
                            tenant.tenantId?.let { id ->
                                onAddLocker(id)
                            }
                        },
                        onCancelLockerPending = { onCancelLockerPending(tenant) },
                        onCancelLockerRemove = { onCancelLockerPending(tenant) },
                        onEditLockerPending = {
                            tenant.tenantId?.let { id ->
                                onChangeLocker(id)
                            }
                        },
                        onPayNow = onPayNow
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudentSpacesPagePreview() {
    ParikshaProLibraryTheme {
        StudentSpacesScreen(
            uiState = StudentSpacesUiState(
                spaces = STDummyDataTenant.TENANTS
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StudentSpacesPageDarkPreview() {
    ParikshaProLibraryTheme(darkTheme = true) {
        StudentSpacesScreen(
            uiState = StudentSpacesUiState(
                spaces = STDummyDataTenant.TENANTS
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StudentSpacesPageEmptyPreview() {
    ParikshaProLibraryTheme {
        StudentSpacesScreen(
            uiState = StudentSpacesUiState(
                spaces = emptyList()
            )
        )
    }
}
