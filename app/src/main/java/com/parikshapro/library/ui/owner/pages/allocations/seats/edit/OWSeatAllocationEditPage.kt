package com.parikshapro.library.ui.owner.pages.allocations.seats.edit

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.ui.nav.LocalNavigationState
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.types.branch.owner.OWSeatRequestRM
import com.parikshapro.library.ui.pages.allocations.seats.edit.SeatAllocationArgsResultWatcher
import com.parikshapro.library.ui.owner.pages.allocations.seats.edit.forms.OWSeatAllocationFormState
import com.parikshapro.library.ui.owner.pages.allocations.seats.edit.forms.OWSeatAllocationFormWidget
import com.parikshapro.library.ui.owner.pages.seats.requests.list.OWSeatRequestsViewModel
import com.parikshapro.library.ui.owner.pages.seats.requests.list.args.OWSeatRequestsArgsResultWatcher
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.notifications.isDecidedRequestStatus
import de.palm.composestateevents.EventEffect
import timber.log.Timber

/**
 * Created by Niraj Agent on 28-08-2026
 */
@Composable
fun OWSeatAllocationEditPage(
    entry: NavBackStackEntry,
    viewModel: OWSeatAllocationEditViewModel = hiltViewModel()
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.loadStates()
    }
    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    BackHandler(enabled = true) {
        viewModel.navigateBack()
    }

    SeatAllocationArgsResultWatcher(entry) {
        viewModel.loadStates(true)
    }

    OWSeatRequestsArgsResultWatcher(entry) {
        viewModel.loadStates(true)
    }

    Box {
        OWSeatAllocationEditScreen(
            uiState = viewModel.uiState,
            snackbarHostState = snackbarHostState,
            formState = viewModel.formState,
            navigateBack = { viewModel.navigateBack() },
            onSubmit = { viewModel.bFormSubmit() },
            onDelete = { viewModel.bFormDelete() },
            onRejectRequest = { viewModel.onRejectRequest() },
            onConfirmRequest = { viewModel.onConfirmRequest() },
            onAddShift = { viewModel.navigateToAddShift() },
            onViewRequests = { conflicts ->
                Timber.d("#seatRequests OWSeatAllocationEditPage onViewRequests count: ${conflicts.size}")
                val navController = LocalNavigationState.rootNavigation.getNavController
                
                // Set data on the CURRENT handle (which will be the PREVIOUS for the next screen)
                navController.currentBackStackEntry?.savedStateHandle?.set(
                    OWSeatRequestsViewModel.KEY_SPECIAL_REQUESTS,
                    conflicts
                )
                
                navController.navigate(NavDirectionsOwnerApp.OWSeatRequests.route)
                Timber.d("onViewRequests: navigation triggered")
            },
            resetSeatSelections = { viewModel.resetSeatSelections() }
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
                CircularProgressIndicator(modifier = Modifier.width(64.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OWSeatAllocationEditScreen(
    uiState: OWSeatAllocationEditUiState,
    snackbarHostState: SnackbarHostState,
    formState: MutableState<OWSeatAllocationFormState>,
    navigateBack: () -> Unit = {},
    onSubmit: () -> Unit = {},
    onDelete: () -> Unit = {},
    onRejectRequest: () -> Unit = {},
    onConfirmRequest: () -> Unit = {},
    onAddShift: () -> Unit = {},
    onViewRequests: (List<OWSeatRequestRM>) -> Unit = {},
    resetSeatSelections: () -> Unit = {},
) {
    val lazyListState = rememberLazyListState()
    Scaffold(
        modifier = Modifier.fillMaxSize().imePadding(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Seat Allocation") },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                    }
                }
            )
        },
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().consumeWindowInsets(paddingValues),
            contentPadding = paddingValues,
            state = lazyListState
        ) {
            item {
                Spacer(Modifier.height(8.dp))
            }
            item {
                OWSeatAllocationFormWidget(
                    formState = formState,
                    office = uiState.office,
                    student = uiState.student,
                    shifts = uiState.shifts,
                    allocations = uiState.allocations,
                    seatRequests = uiState.seatRequests.filter { it.requestedOfficeId == uiState.office?.id || it.currentOfficeId == uiState.office?.id },
                    isMock = uiState.isMock,
                    onSubmit = onSubmit,
                    onCancel = navigateBack,
                    onDelete = onDelete,
                    onViewRequests = onViewRequests,
                    onAddShift = onAddShift,
                    resetSeatSelections = resetSeatSelections,
                    showRequestActions = uiState.allocationRequestId != null,
                    hideFooterActions = uiState.allocationRequestId != null && isDecidedRequestStatus(uiState.seatRequest?.status),
                    requestConfirmLabel = if (uiState.seatRequest?.requestType == DataConstants.SeatAllocationRequest.TYPE_REMOVE) "Remove" else "Confirm",
                    isRemoveRequest = uiState.seatRequest?.requestType == DataConstants.SeatAllocationRequest.TYPE_REMOVE,
                    requestActionsEnabled = !uiState.isInProgress,
                    onRejectRequest = onRejectRequest,
                    onConfirmRequest = onConfirmRequest,
                )
            }
            item {
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@Preview()
@Composable
fun OWSeatAllocationEditScreenPreview() {
    val formState = remember {
        mutableStateOf(OWSeatAllocationFormState())
    }
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        OWSeatAllocationEditScreen(
            uiState = OWSeatAllocationEditUiState(),
            snackbarHostState = snackbarHostState,
            formState = formState
        )
    }
}
