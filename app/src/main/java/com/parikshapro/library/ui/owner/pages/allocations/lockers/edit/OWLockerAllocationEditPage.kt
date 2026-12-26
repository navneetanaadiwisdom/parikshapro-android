package com.parikshapro.library.ui.owner.pages.allocations.lockers.edit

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
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.types.branch.owner.OWLockerRequestRM
import com.parikshapro.library.ui.nav.LocalNavigationState
import com.parikshapro.library.ui.owner.pages.allocations.lockers.edit.forms.OWLockerAllocationFormState
import com.parikshapro.library.ui.owner.pages.allocations.lockers.edit.forms.OWLockerAllocationFormWidget
import com.parikshapro.library.ui.owner.pages.lockers.requests.args.OWLockerRequestsArgsResultWatcher
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.notifications.isDecidedRequestStatus
import de.palm.composestateevents.EventEffect
import timber.log.Timber

/**
 * Created by Niraj Agent on 01-09-2026
 */
@Composable
fun OWLockerAllocationEditPage(
    viewModel: OWLockerAllocationEditViewModel = hiltViewModel()
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val navController = LocalNavigationState.rootNavigation.getNavController

    OWLockerRequestsArgsResultWatcher(navController.currentBackStackEntry) {
        viewModel.loadStates(true)
    }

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

    Box {
        OWLockerAllocationEditScreen(
            uiState = viewModel.uiState,
            snackbarHostState = snackbarHostState,
            formState = viewModel.formState,
            navigateBack = { viewModel.navigateBack() },
            onSubmit = { viewModel.bFormSubmit() },
            onDelete = { viewModel.bFormDelete() },
            onRejectRequest = { viewModel.onRejectRequest() },
            onConfirmRequest = { viewModel.onConfirmRequest() },
            onOfficeChanged = { viewModel.loadStates() }, // Reload when office changes if needed
            onViewRequests = { requests ->
                Timber.d("onViewRequests: $requests")
                viewModel.navigateToLockerRequests()
            },
            resetLockerSelections = { viewModel.resetLockerSelections() }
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
fun OWLockerAllocationEditScreen(
    uiState: OWLockerAllocationEditUiState,
    snackbarHostState: SnackbarHostState,
    formState: MutableState<OWLockerAllocationFormState>,
    navigateBack: () -> Unit = {},
    onSubmit: () -> Unit = {},
    onDelete: () -> Unit = {},
    onRejectRequest: () -> Unit = {},
    onConfirmRequest: () -> Unit = {},
    onOfficeChanged: () -> Unit = {},
    onViewRequests: (List<OWLockerRequestRM>) -> Unit = {},
    resetLockerSelections: () -> Unit = {},
) {
    val lazyListState = rememberLazyListState()
    Scaffold(
        modifier = Modifier.fillMaxSize().imePadding(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Locker Allocation") },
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
                OWLockerAllocationFormWidget(
                    formState = formState,
                    office = uiState.office,
                    student = uiState.student,
                    allocations = uiState.allocations,
                    lockerRequests = uiState.lockerRequests.filter {  it.requestedOfficeId == uiState.office?.id || it.currentOfficeId == uiState.office?.id  },
                    isMock = uiState.isMock,
                    onSubmit = onSubmit,
                    onCancel = navigateBack,
                    onDelete = onDelete,
                    onViewRequests = onViewRequests,
                    resetLockerSelections = resetLockerSelections,
                    showRequestActions = uiState.allocationRequestId != null,
                    hideFooterActions = uiState.allocationRequestId != null && isDecidedRequestStatus(uiState.lockerRequest?.status),
                    requestConfirmLabel = if (uiState.lockerRequest?.requestType == DataConstants.LockerAllocationRequest.TYPE_REMOVE) "Remove" else "Confirm",
                    isRemoveRequest = uiState.lockerRequest?.requestType == DataConstants.LockerAllocationRequest.TYPE_REMOVE,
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
fun OWLockerAllocationEditScreenPreview() {
    val formState = remember {
        mutableStateOf(OWLockerAllocationFormState())
    }
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        OWLockerAllocationEditScreen(
            uiState = OWLockerAllocationEditUiState(),
            snackbarHostState = snackbarHostState,
            formState = formState
        )
    }
}
