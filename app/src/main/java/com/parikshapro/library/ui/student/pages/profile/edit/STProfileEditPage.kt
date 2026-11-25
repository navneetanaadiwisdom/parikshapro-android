package com.parikshapro.library.ui.student.pages.profile.edit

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
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.types.branch.student.STProfileRM
import com.parikshapro.library.ui.pages.students.edit.forms.StudentAddressFormWidget
import com.parikshapro.library.ui.pages.students.edit.forms.StudentDocumentFormWidget
import com.parikshapro.library.ui.pages.students.edit.forms.StudentInfoFormWidget
import com.parikshapro.library.ui.pages.students.parts.StudentAddressCard
import com.parikshapro.library.ui.pages.students.parts.StudentDocumentsCard
import com.parikshapro.library.ui.pages.students.parts.StudentInfoCard
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.line.DottedLine
import com.parikshapro.library.types.students.StudentRM
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 16-09-2026
 */
@Composable
fun STProfileEditPage(
    viewModel: STProfileEditViewModel = hiltViewModel()
) {
    val snackbarHostState = remember { SnackbarHostState() }

    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    BackHandler {
        viewModel.navigateBack()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        STProfileEditScreen(
            uiState = viewModel.uiState,
            snackbarHostState = snackbarHostState,
            infoFormState = viewModel.studentInfoFormState,
            addressFormState = viewModel.studentAddressFormState,
            documentFormState = viewModel.studentDocumentFormState,
            onUpdateUiState = { viewModel.onUpdateUiState(it) },
            navigateBack = { viewModel.navigateBack() },
            onCancelInfo = { viewModel.formCancelInfo() },
            onCancelAddress = { viewModel.formCancelAddress() },
            onCancelDocument = { viewModel.formCancelDocument() },
            onSubmitInfo = { viewModel.bFormSubmitInfo() },
            onSubmitAddress = { viewModel.bFormSubmitAddress() },
            onSubmitDocument = { viewModel.bFormSubmitDocument() }
        )

        if (viewModel.uiState.isInProgress) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.3f))
                    .clickable(enabled = false) {},
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun STProfileEditScreen(
    uiState: STProfileEditUiState,
    snackbarHostState: SnackbarHostState,
    infoFormState: MutableState<com.parikshapro.library.ui.pages.students.edit.forms.StudentInfoFormState>,
    addressFormState: MutableState<com.parikshapro.library.ui.pages.students.edit.forms.StudentAddressFormState>,
    documentFormState: MutableState<com.parikshapro.library.ui.pages.students.edit.forms.StudentDocumentFormState>,
    onUpdateUiState: (STProfileEditUiState) -> Unit = {},
    navigateBack: () -> Unit = {},
    onCancelInfo: () -> Unit = {},
    onCancelAddress: () -> Unit = {},
    onCancelDocument: () -> Unit = {},
    onSubmitInfo: () -> Unit = {},
    onSubmitAddress: () -> Unit = {},
    onSubmitDocument: () -> Unit = {}
) {
    val lazyListState = rememberLazyListState()
    
    Scaffold(
        modifier = Modifier.fillMaxSize().imePadding(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Edit Profile") },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().consumeWindowInsets(paddingValues),
            contentPadding = paddingValues,
            state = lazyListState
        ) {
            item { Spacer(Modifier.height(8.dp)) }

            // Student Info Section
            item {
                Box {
                    if (uiState.profile != null && !uiState.isEditingInfo) {
                        StudentInfoCard(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = TdResDimens.dp20),
                            student = uiState.profile.toStudentRM(),
                            isForEdit = !uiState.isRestrictedInfo,
                            onEdit = {
                                onUpdateUiState(uiState.copy(
                                    isEditingInfo = true,
                                    isRestrictedAddress = true,
                                    isRestrictedDocument = true
                                ))
                            }
                        )
                    } else {
                        StudentInfoFormWidget(
                            formState = infoFormState,
                            onSubmit = onSubmitInfo,
                            onCancel = onCancelInfo
                        )
                    }
                }
            }

            if (uiState.profile != null) {
                item { DottedLine(Modifier.fillMaxWidth().padding(horizontal = TdResDimens.dp20, vertical = TdResDimens.dp16)) }

                // Address Section
                item {
                    Box {
                        if (!uiState.isEditingAddress) {
                            StudentAddressCard(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = TdResDimens.dp20),
                                student = uiState.profile.toStudentRM(),
                                isForEdit = !uiState.isRestrictedAddress,
                                onEdit = {
                                    onUpdateUiState(uiState.copy(
                                        isEditingAddress = true,
                                        isRestrictedInfo = true,
                                        isRestrictedDocument = true
                                    ))
                                }
                            )
                        } else {
                            StudentAddressFormWidget(
                                formState = addressFormState,
                                onSubmit = onSubmitAddress,
                                onCancel = onCancelAddress
                            )
                        }
                    }
                }

                item { DottedLine(Modifier.fillMaxWidth().padding(horizontal = TdResDimens.dp20, vertical = TdResDimens.dp16)) }

                // Document Section
                item {
                    Box {
                        if (!uiState.isEditingDocument) {
                            StudentDocumentsCard(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = TdResDimens.dp20),
                                student = uiState.profile.toStudentRM(),
                                isForEdit = !uiState.isRestrictedDocument,
                                onEdit = {
                                    onUpdateUiState(uiState.copy(
                                        isEditingDocument = true,
                                        isRestrictedInfo = true,
                                        isRestrictedAddress = true
                                    ))
                                }
                            )
                        } else {
                            StudentDocumentFormWidget(
                                formState = documentFormState,
                                onSubmit = onSubmitDocument,
                                onCancel = onCancelDocument
                            )
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(TdResDimens.dp32)) }
        }
    }
}

// Helper to map STProfileRM to StudentRM for existing card components
private fun STProfileRM.toStudentRM(): StudentRM? {
    return this.id?.let {
        StudentRM(
            id = it,
            firstName = this.firstName.orEmpty(),
            middleName = this.middleName,
            lastName = this.lastName,
            emailId = this.emailId,
            contact = this.contact,
            gender = this.gender,
            whatsAppContact = this.whatsAppContact,
            photoPath = this.photoPath,
            signaturePath = this.signaturePath,
            govtIdPath = this.govtIdPath,
            address = this.address,
            city = this.city,
            state = this.state,
            country = this.country,
            zipcode = this.zipcode,
            registrationDate = this.registrationDate,
            exam = this.exam,
            guardianName = this.guardianName,
            relation = this.relation,
            educationalQualification = this.educationalQualification,
            bloodGroup = this.bloodGroup,
            guardianEmergencyContact = this.guardianEmergencyContact,
            status = this.status ?: "",
            seatAllocation = null,
            lockerAllocation = null
        )
    }
}
