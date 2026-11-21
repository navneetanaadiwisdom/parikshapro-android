package com.parikshapro.library.ui.student.pages.allocations.lockers

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.student.sections.tenant.parts.STTenantAvatarWidget
import com.parikshapro.library.ui.student.pages.allocations.lockers.forms.STLockerAllocationFormState
import com.parikshapro.library.ui.student.pages.allocations.lockers.forms.STLockerAllocationFormWidget
import com.parikshapro.library.ui.student.pages.allocations.lockers.parts.STLockerAllocationAlerts
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 01-09-2026
 */

@Composable
fun STLockerAllocationEditPage(
    viewModel: STLockerAllocationEditViewModel = hiltViewModel()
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

    STLockerAllocationChangeScreen(
        uiState = uiState,
        formState = viewModel.formState,
        snackbarHostState = snackbarHostState,
        onBack = viewModel::navigateBack,
        onOfficeChanged = viewModel::onOfficeChanged,
        resetLockerSelections = viewModel::resetLockerSelections,
        onSubmitChange = viewModel::submitChange,
        onSubmitRemove = viewModel::submitRemove
    )

    STLockerAllocationAlerts(
        submittedRequestType = uiState.submittedRequestType,
        onOk = viewModel::onConfirmSubmittedAlert
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun STLockerAllocationChangeScreen(
    uiState: STLockerAllocationEditUiState,
    formState: MutableState<STLockerAllocationFormState>,
    snackbarHostState: SnackbarHostState,
    onBack: () -> Unit,
    onOfficeChanged: (com.parikshapro.library.types.offices.OfficeRM?) -> Unit,
    resetLockerSelections: () -> Unit,
    onSubmitChange: () -> Unit,
    onSubmitRemove: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize().imePadding(),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Locker Allocation", style = TdResTextStyles.h4Medium) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (uiState.tenant?.lockerAllocation != null) {
                        IconButton(onClick = onSubmitRemove) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_if_trash_outlined),
                                contentDescription = "Remove Locker",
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
                                     STTenantAvatarWidget(
                                         logoPath = tenant.logoPath,
                                         name = tenant.organizationName ?: "S",
                                         size = TdResDimens.dp48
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
                    STLockerAllocationFormWidget(
                        formState = formState,
                        allocations = uiState.allAllocations,
                        offices = uiState.offices,
                        onOfficeChanged = onOfficeChanged,
                        resetLockerSelections = resetLockerSelections,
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
