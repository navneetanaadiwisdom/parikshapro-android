package com.parikshapro.library.ui.owner.pages.seats.requests.detail

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.branch.owner.OWSeatRequestRM
import com.parikshapro.library.ui.nav.LocalNavigationState
import com.parikshapro.library.ui.owner.pages.seats.requests.list.OWSeatRemoveConfirmDialog
import com.parikshapro.library.ui.owner.pages.seats.requests.list.args.OWSeatRequestsArgsResultWatcher
import com.parikshapro.library.ui.owner.pages.seats.requests.parts.OWSeatRequestItem
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 21-09-2026
 */
@Composable
fun OWSeatRequestDetailPage(
    viewModel: OWSeatRequestDetailViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }
    val navController = LocalNavigationState.rootNavigation.getNavController

    BackHandler(enabled = true) {
        viewModel.navigateBack()
    }

    OWSeatRequestsArgsResultWatcher(navController.currentBackStackEntry) {
        viewModel.reloadRequest()
    }

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    OWSeatRequestDetailScreen(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        onBackClick = viewModel::navigateBack,
        onApproveRequest = viewModel::approveRequest,
        onRejectRequest = viewModel::rejectRequest,
        onChangeSeat = viewModel::navigateToSeatAllocationEdit
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OWSeatRequestDetailScreen(
    uiState: OWSeatRequestDetailUiState,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    onBackClick: () -> Unit = {},
    onApproveRequest: () -> Unit = {},
    onRejectRequest: () -> Unit = {},
    onChangeSeat: () -> Unit = {}
) {
    var showRemoveDialog by remember { mutableStateOf(false) }

    if (showRemoveDialog && uiState.request != null) {
        OWSeatRemoveConfirmDialog(
            request = uiState.request,
            offices = uiState.officesMap,
            onDismiss = { showRemoveDialog = false },
            onConfirm = {
                onApproveRequest()
                showRemoveDialog = false
            }
        )
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Seat Request Details",
                        style = TdResTextStyles.h5Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (uiState.request != null) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(TdResDimens.dp16)
                ) {
                    OWSeatRequestItem(
                        request = uiState.request,
                        offices = uiState.officesMap,
                        onApprove = {
                            if (uiState.request.requestType == "REMOVE") {
                                showRemoveDialog = true
                            } else {
                                onApproveRequest()
                            }
                        },
                        onReject = onRejectRequest,
                        onChangeSeat = onChangeSeat
                    )
                }
            } else if (!uiState.isLoading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Request not found", style = TdResTextStyles.p1, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                }
            }

            if (uiState.isLoading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OWSeatRequestDetailPagePreview() {
    ParikshaProLibraryTheme {
        OWSeatRequestDetailScreen(
            uiState = OWSeatRequestDetailUiState(
                isLoading = false,
                request = OWSeatRequestRM(
                    id = 12,
                    requestType = "CHANGE",
                    status = "PENDING",
                    currentSeatNumber = 23,
                    requestedSeatNumber = 12,
                    student = DummyDataStudent.STUDENT
                )
            )
        )
    }
}
