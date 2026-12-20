package com.parikshapro.library.ui.owner.pages.lockers.requests.detail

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
import com.parikshapro.library.types.branch.owner.OWLockerRequestRM
import com.parikshapro.library.ui.nav.LocalNavigationState
import com.parikshapro.library.ui.owner.pages.lockers.requests.OWLockerRemoveConfirmDialog
import com.parikshapro.library.ui.owner.pages.lockers.requests.args.OWLockerRequestsArgsResultWatcher
import com.parikshapro.library.ui.owner.pages.lockers.requests.parts.OWLockerRequestItem
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 21-09-2026
 */
@Composable
fun OWLockerRequestDetailPage(
    viewModel: OWLockerRequestDetailViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }
    val navController = LocalNavigationState.rootNavigation.getNavController

    BackHandler(enabled = true) {
        viewModel.navigateBack()
    }

    OWLockerRequestsArgsResultWatcher(navController.currentBackStackEntry) {
        viewModel.reloadRequest()
    }

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    OWLockerRequestDetailScreen(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        onBackClick = viewModel::navigateBack,
        onApproveRequest = viewModel::approveRequest,
        onRejectRequest = viewModel::rejectRequest,
        onChangeLocker = viewModel::navigateToLockerAllocationEdit
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OWLockerRequestDetailScreen(
    uiState: OWLockerRequestDetailUiState,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    onBackClick: () -> Unit = {},
    onApproveRequest: () -> Unit = {},
    onRejectRequest: () -> Unit = {},
    onChangeLocker: () -> Unit = {}
) {
    var showRemoveDialog by remember { mutableStateOf(false) }

    if (showRemoveDialog && uiState.request != null) {
        OWLockerRemoveConfirmDialog(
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
                        "Locker Request Details",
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
                    OWLockerRequestItem(
                        request = uiState.request,
                        offices = uiState.officesMap,
                        onApprove = {
                            if (uiState.request.requestType == "REMOVE") {
                                showRemoveDialog = true
                            } else {
                                onApproveRequest()
                            }
                        },
                        onReject = {
                            onRejectRequest()
                        },
                        onChangeLocker = onChangeLocker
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
fun OWLockerRequestDetailPagePreview() {
    ParikshaProLibraryTheme {
        OWLockerRequestDetailScreen(
            uiState = OWLockerRequestDetailUiState(
                isLoading = false,
                request = OWLockerRequestRM(
                    id = 8,
                    requestType = "BOOKING",
                    status = "PENDING",
                    requestedLockerNumber = 5,
                    student = DummyDataStudent.STUDENT
                )
            )
        )
    }
}
