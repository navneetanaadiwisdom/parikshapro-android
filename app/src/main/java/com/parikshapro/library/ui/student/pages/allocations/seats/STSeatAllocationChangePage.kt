package com.parikshapro.library.ui.student.pages.allocations.seats

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.branch.student.STDummyDataTenant
import com.parikshapro.library.types.branch.student.STTenantRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.student.pages.allocations.seats.forms.STSeatAllocationFormState
import com.parikshapro.library.ui.student.pages.allocations.seats.parts.STSeatAllocationFormWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 27-08-2026
 */

@Composable
fun STSeatAllocationChangePage(
    viewModel: STSeatAllocationChangeViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    BackHandler {
        viewModel.navigateBack()
    }

    STSeatAllocationChangeScreen(
        uiState = uiState,
        formState = viewModel.formState,
        snackbarHostState = snackbarHostState,
        onBack = viewModel::navigateBack,
        onOfficeChanged = viewModel::onOfficeChanged,
        resetSeatSelections = viewModel::resetSeatSelections,
        onSubmitChange = viewModel::submitChange,
        onSubmitRemove = viewModel::submitRemove
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun STSeatAllocationChangeScreen(
    uiState: STSeatAllocationChangeUiState,
    formState: MutableState<STSeatAllocationFormState>,
    snackbarHostState: SnackbarHostState,
    onBack: () -> Unit,
    onOfficeChanged: (com.parikshapro.library.types.offices.OfficeRM?) -> Unit,
    resetSeatSelections: () -> Unit,
    onSubmitChange: () -> Unit,
    onSubmitRemove: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize().imePadding(),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Seat Allocation", style = TdResTextStyles.h4Medium) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (uiState.tenant?.seatAllocation != null) {
                        IconButton(onClick = onSubmitRemove) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_if_trash_outlined),
                                contentDescription = "Remove Seat",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().consumeWindowInsets(paddingValues),
                contentPadding = paddingValues,
                state = rememberLazyListState()
            ) {
                item {
                    Spacer(Modifier.height(8.dp))
                }

                // Student Header
                item {
                    uiState.tenant?.let { tenant ->
                        Box(modifier = Modifier.padding(horizontal = TdResDimens.dp20)) {
                             Surface(
                                 modifier = Modifier.fillMaxWidth(),
                                 shape = RoundedCornerShape(TdResDimens.dp20),
                                 color = MaterialTheme.colorScheme.surface
                             ) {
                                 Row(
                                     modifier = Modifier.padding(TdResDimens.dp16),
                                     verticalAlignment = Alignment.CenterVertically,
                                     horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
                                 ) {
                                     StudentAvatarWidget(
                                         photoPath = null, // We might need to fetch student details separately if not in tenant
                                         size = TdResDimens.dp48,
                                         name = tenant.organizationName ?: "S",
                                         isCircular = true
                                     )
                                     Column {
                                         Text(
                                             text = tenant.organizationName ?: "My Library",
                                             style = TdResTextStyles.h5Medium,
                                             color = MaterialTheme.colorScheme.onSurface
                                         )
                                         Text(
                                             text = "${tenant.contact ?: ""}${if(!tenant.emailId.isNullOrBlank()) " " + tenant.emailId else ""}",
                                             style = TdResTextStyles.p2,
                                             color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                         )
                                     }
                                 }
                             }
                        }
                    }
                }

                item {
                    STSeatAllocationFormWidget(
                        formState = formState,
                        shifts = uiState.currentShifts,
                        allocations = uiState.allAllocations,
                        offices = uiState.offices,
                        onOfficeChanged = onOfficeChanged,
                        resetSeatSelections = resetSeatSelections,
                        onCancel = onBack,
                        onSubmit = onSubmitChange
                    )
                }
            }

            if (uiState.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun STSeatAllocationChangeScreenPreview() {
    val mockTenant = STDummyDataTenant.ALLOCATED
    val formState = remember {
        mutableStateOf(STSeatAllocationFormState().bind(mockTenant))
    }
    
    ParikshaProLibraryTheme(darkTheme = true) {
        STSeatAllocationChangeScreen(
            uiState = STSeatAllocationChangeUiState(
                tenant = mockTenant,
                currentShifts = mockTenant.seatAllocation?.office?.shifts?.map { 
                    com.parikshapro.library.types.shifts.ShiftRM(
                        id = it.id ?: 0,
                        shiftName = it.shiftName ?: "",
                        startTime = it.startTime ?: "",
                        endTime = it.endTime ?: "",
                        amountPerMonth = it.amountPerMonth ?: 0.0,
                        isActive = true
                    )
                } ?: emptyList()
            ),
            formState = formState,
            snackbarHostState = remember { SnackbarHostState() },
            onBack = {},
            onOfficeChanged = {},
            resetSeatSelections = {},
            onSubmitChange = {},
            onSubmitRemove = {}
        )
    }
}
