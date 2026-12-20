package com.parikshapro.library.ui.owner.pages.students.joining_requests

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.data.dummy.branch.owner.OWDummyDataSeatAllocation
import com.parikshapro.library.types.branch.owner.OWJoinLibraryRequestRM
import com.parikshapro.library.ui.owner.pages.students.joining_requests.parts.OWJoiningRequestItem
import com.parikshapro.library.ui.owner.pages.students.joining_requests.parts.OWStudentJoiningRequestAlerts
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 26-08-2026
 */

@Composable
fun OWStudentJoiningRequestsPage(
    viewModel: OWStudentJoiningRequestsViewModel
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

    BackHandler(enabled = true) {
        viewModel.navigateBack()
    }

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    OWStudentJoiningRequestsScreen(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        onBackClick = viewModel::navigateBack,
        onApproveRequest = { viewModel.approveRequest(it) },
        onRejectRequest = viewModel::rejectRequest,
        onOpenStudent = viewModel::onOpenStudent,
        onDismissSuccess = {
            viewModel.onDismissSuccess()
            viewModel.navigateBack()
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OWStudentJoiningRequestsScreen(
    uiState: OWStudentJoiningRequestsUiState,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    onBackClick: () -> Unit = {},
    onApproveRequest: (OWJoinLibraryRequestRM) -> Unit = {},
    onRejectRequest: (OWJoinLibraryRequestRM) -> Unit = {},
    onOpenStudent: (Int) -> Unit = {},
    onDismissSuccess: () -> Unit = {}
) {
    OWStudentJoiningRequestAlerts(
        successRequest = uiState.successRequest,
        onOpenStudent = onOpenStudent,
        onDismiss = onDismissSuccess
    )

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Student Joining Requests",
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
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(TdResDimens.dp16),
                verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
            ) {
                items(uiState.requests, key = { it.id ?: 0 }) { request ->
                    OWJoiningRequestItem(
                        request = request,
                        onAccept = { onApproveRequest(request) },
                        onReject = onRejectRequest
                    )
                }

                if (uiState.requests.isEmpty() && !uiState.isLoading) {
                    item {
                        Box(
                            modifier = Modifier.fillParentMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "No pending joining requests",
                                style = TdResTextStyles.p1,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                            )
                        }
                    }
                }
            }

            if (uiState.isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OWStudentJoiningRequestsPagePreview() {
    ParikshaProLibraryTheme {
        OWStudentJoiningRequestsScreen(
            uiState = OWStudentJoiningRequestsUiState(
                isLoading = false,
                requests = OWDummyDataSeatAllocation.JOIN_REQUESTS
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun OWStudentJoiningRequestsPageEmptyPreview() {
    ParikshaProLibraryTheme {
        OWStudentJoiningRequestsScreen(
            uiState = OWStudentJoiningRequestsUiState(
                isLoading = false,
                requests = emptyList()
            )
        )
    }
}
