package com.parikshapro.library.ui.owner.pages.seats.requests.list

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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.branch.owner.OWSeatRequestRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.nav.LocalNavigationState
import com.parikshapro.library.ui.owner.pages.seats.requests.list.args.OWSeatRequestsArgsResultWatcher
import com.parikshapro.library.ui.owner.pages.seats.requests.parts.OWSeatRequestItem
import com.parikshapro.library.ui.owner.pages.seats.requests.parts.resolveShiftNames
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 28-08-2026
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OWSeatRequestsPage(
    viewModel: OWSeatRequestsViewModel
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }
    val navController = LocalNavigationState.rootNavigation.getNavController

    BackHandler(enabled = true) {
        viewModel.navigateBack()
    }

    OWSeatRequestsArgsResultWatcher(navController.currentBackStackEntry) {
        viewModel.reloadRequests()
    }

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    OWSeatRequestsScreen(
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
fun OWSeatRequestsScreen(
    uiState: OWSeatRequestsUiState,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    onBackClick: () -> Unit = {},
    onApproveRequest: (OWSeatRequestRM) -> Unit = {},
    onRejectRequest: (OWSeatRequestRM) -> Unit = {},
    onChangeSeat: (OWSeatRequestRM) -> Unit = {}
) {
    var requestToRemove by remember { mutableStateOf<OWSeatRequestRM?>(null) }

    if (requestToRemove != null) {
        OWSeatRemoveConfirmDialog(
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
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Seat Related Requests",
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
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(TdResDimens.dp16),
                verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
            ) {
                items(uiState.requests, key = { it.id ?: it.hashCode() }) { request ->
                    OWSeatRequestItem(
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
                        onChangeSeat = {
                            onChangeSeat(request)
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
fun OWSeatRemoveConfirmDialog(
    request: OWSeatRequestRM,
    offices: Map<Int, OfficeRM> = emptyMap(),
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    val student = request.student
    val currentOffice = request.currentOfficeId?.let { offices[it] }
    val currentOfficeName = currentOffice?.name
    val currentShiftNames = resolveShiftNames(request.getCurrentShiftIds(), currentOffice, offices)
    val hasCurrentSeatInfo = request.currentSeatNumber != null ||
        !currentOfficeName.isNullOrBlank() ||
        currentShiftNames.isNotEmpty()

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
                    text = "Are you sure want to remove the seat.",
                    style = TdResTextStyles.h5SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                // Student Info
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

                // Seat Info
                if (hasCurrentSeatInfo) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(width = 1.dp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f), shape = RoundedCornerShape(16.dp))
                            .padding(TdResDimens.dp16)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_if_seats),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Seat",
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
                        if (request.currentSeatNumber != null) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Box(
                                modifier = Modifier
                                    .size(28.dp)
                                    .background(color = TdResColors.ParikshaProPink, shape = CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${request.currentSeatNumber}",
                                    style = TdResTextStyles.buttonSmall,
                                    color = Color.White
                                )
                            }
                        }
                        if (currentShiftNames.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                currentShiftNames.forEach { shift ->
                                    Box(
                                        modifier = Modifier
                                            .background(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f), shape = RoundedCornerShape(8.dp))
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text(text = shift, style = TdResTextStyles.caption, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f))
                                    }
                                }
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

@Preview(showBackground = true)
@Composable
fun OWSeatRequestsPagePreview() {
    ParikshaProLibraryTheme {
        OWSeatRequestsScreen(
            uiState = OWSeatRequestsUiState(
                isLoading = false,
                requests = listOf(
                    OWSeatRequestRM(
                        id = 1,
                        requestType = "CHANGE",
                        requestedSeatNumber = 21,
                        student = DummyDataStudent.STUDENT
                    ),
                    OWSeatRequestRM(
                        id = 2,
                        requestType = "REMOVE",
                        currentSeatNumber = 7,
                        student = DummyDataStudent.STUDENT
                    )
                )
            )
        )
    }
}
