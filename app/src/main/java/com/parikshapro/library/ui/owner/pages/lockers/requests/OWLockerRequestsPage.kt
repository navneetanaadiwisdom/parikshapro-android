package com.parikshapro.library.ui.owner.pages.lockers.requests

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.branch.owner.OWLockerRequestRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.nav.LocalNavigationState
import com.parikshapro.library.ui.owner.pages.lockers.requests.args.OWLockerRequestsArgsResultWatcher
import com.parikshapro.library.ui.owner.pages.lockers.requests.parts.OWLockerRequestItem
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 18-09-2026
 */
@Composable
fun OWLockerRequestsPage(
    viewModel: OWLockerRequestsViewModel
) {
    val uiState = viewModel.uiState
    val navController = LocalNavigationState.rootNavigation.getNavController

    BackHandler(enabled = true) {
        viewModel.navigateBack()
    }

    OWLockerRequestsArgsResultWatcher(navController.currentBackStackEntry) {
        viewModel.reloadRequests()
    }

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedSnackbar
    ) {
        // Handled via state event
    }

    OWLockerRequestsScreen(
        uiState = uiState,
        onBackClick = viewModel::navigateBack,
        onApproveRequest = viewModel::approveRequest,
        onRejectRequest = viewModel::rejectRequest,
        onChangeLocker = viewModel::navigateToLockerAllocationEdit
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OWLockerRequestsScreen(
    uiState: OWLockerRequestsUiState,
    onBackClick: () -> Unit = {},
    onApproveRequest: (OWLockerRequestRM) -> Unit = {},
    onRejectRequest: (OWLockerRequestRM) -> Unit = {},
    onChangeLocker: (OWLockerRequestRM) -> Unit = {}
) {
    var requestToRemove by remember { mutableStateOf<OWLockerRequestRM?>(null) }

    if (requestToRemove != null) {
        OWLockerRemoveConfirmDialog(
            request = requestToRemove!!,
            offices = uiState.officesMap,
            onDismiss = { requestToRemove = null },
            onConfirm = {
                onApproveRequest(requestToRemove!!)
                requestToRemove = null
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Locker Related Requests",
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            /*OfficeSelector(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = TdResDimens.dp16, vertical = TdResDimens.dp8),
                isMock = true
            )
*/
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(TdResDimens.dp16),
                verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
            ) {
                items(uiState.requests, key = { it.id ?: it.hashCode() }) { request ->
                    OWLockerRequestItem(
                        request = request,
                        offices = uiState.officesMap,
                        onApprove = {
                            if (request.requestType == "REMOVE") {
                                requestToRemove = request
                            } else {
                                onApproveRequest(request)
                            }
                        },
                        onReject = {
                            onRejectRequest(request)
                        },
                        onChangeLocker = {
                            onChangeLocker(request)
                        }
                    )
                }

                if (uiState.requests.isEmpty() && !uiState.isLoading) {
                    item {
                        Box(modifier = Modifier.fillParentMaxSize(), contentAlignment = Alignment.Center) {
                            Text("No pending requests", style = TdResTextStyles.p1, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                        }
                    }
                }
            }
        }

        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
    }
}

@Composable
fun OWLockerRemoveConfirmDialog(
    request: OWLockerRequestRM,
    offices: Map<Int, OfficeRM> = emptyMap(),
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    val student = request.student
    val currentOfficeName = request.currentOfficeId?.let { offices[it]?.name }
    val hasCurrentLockerInfo = request.currentLockerNumber != null || !currentOfficeName.isNullOrBlank()

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(TdResDimens.dp24),
                verticalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
            ) {
                Text(
                    text = "Are you sure want to remove the locker.",
                    style = TdResTextStyles.h5SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.04f), shape = RoundedCornerShape(16.dp))
                        .padding(TdResDimens.dp12),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StudentAvatarWidget(
                        photoPath = student?.photoPath,
                        size = 40.dp,
                        name = student?.getFullName(),
                        isCircular = true
                    )
                    Column {
                        Text(
                            text = student?.getFirstAndLastName() ?: "Student",
                            style = TdResTextStyles.p1.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = student?.getContactInfo() ?: "",
                            style = TdResTextStyles.caption,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }

                if (hasCurrentLockerInfo) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(width = 1.dp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f), shape = RoundedCornerShape(16.dp))
                            .padding(TdResDimens.dp16)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                painter = painterResource(id = com.parikshapro.library.R.drawable.ic_if_lock),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Locker",
                                style = TdResTextStyles.p2,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                        }
                        if (!currentOfficeName.isNullOrBlank()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = currentOfficeName,
                                style = TdResTextStyles.h6Medium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        if (request.currentLockerNumber != null) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Box(
                                modifier = Modifier
                                    .size(28.dp)
                                    .background(color = TdResColors.CameraBlue, shape = CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${request.currentLockerNumber}",
                                    style = TdResTextStyles.buttonSmall,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
                ) {
                    TextButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .weight(1f)
                            .height(TdResDimens.dp48),
                        shape = RoundedCornerShape(TdResDimens.dp16)
                    ) {
                        Text(
                            text = "Cancel",
                            style = TdResTextStyles.button,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }

                    Button(
                        onClick = onConfirm,
                        modifier = Modifier
                            .weight(1f)
                            .height(TdResDimens.dp48),
                        colors = ButtonDefaults.buttonColors(containerColor = TdResColors.StateErrorRed),
                        shape = RoundedCornerShape(TdResDimens.dp16)
                    ) {
                        Text("Remove", style = TdResTextStyles.button, color = Color.White)
                    }
                }
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
fun OWLockerRequestsPagePreview() {
    com.parikshapro.library.ui.theme.ParikshaProLibraryTheme {
        OWLockerRequestsScreen(
            uiState = OWLockerRequestsUiState(
                isLoading = false,
                requests = listOf(
                    OWLockerRequestRM(
                        id = 1,
                        requestType = "CHANGE",
                        requestedLockerNumber = 19,
                        student = DummyDataStudent.STUDENT
                    ),
                    OWLockerRequestRM(
                        id = 2,
                        requestType = "REMOVE",
                        currentLockerNumber = 18,
                        student = DummyDataStudent.STUDENT
                    )
                )
            )
        )
    }
}
