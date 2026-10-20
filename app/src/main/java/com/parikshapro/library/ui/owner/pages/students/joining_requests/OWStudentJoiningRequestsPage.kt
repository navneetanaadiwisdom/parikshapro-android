package com.parikshapro.library.ui.owner.pages.students.joining_requests

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import androidx.compose.ui.Modifier
import com.parikshapro.library.ui.owner.pages.students.joining_requests.parts.OWJoiningRequestItem
import com.parikshapro.library.ui.owner.pages.students.joining_requests.parts.OWStudentJoiningRequestAlerts
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 26-08-2026
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OWStudentJoiningRequestsPage(
    viewModel: OWStudentJoiningRequestsViewModel,
    onOpenStudent: (Int) -> Unit
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    OWStudentJoiningRequestAlerts(
        successRequest = uiState.successRequest,
        onOpenStudent = onOpenStudent,
        onDismiss = {
            viewModel.onDismissSuccess()
            viewModel.navigateBack()
        }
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
                    IconButton(onClick = viewModel::navigateBack) {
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
                        onAccept = { viewModel.approveRequest(request) },
                        onReject = viewModel::rejectRequest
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
