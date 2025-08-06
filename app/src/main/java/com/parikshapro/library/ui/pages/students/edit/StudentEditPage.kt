package com.parikshapro.library.ui.pages.students.edit

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.pages.students.edit.forms.StudentAddressFormState
import com.parikshapro.library.ui.pages.students.edit.forms.StudentAddressFormWidget
import com.parikshapro.library.ui.pages.students.edit.forms.StudentDocumentFormState
import com.parikshapro.library.ui.pages.students.edit.forms.StudentDocumentFormWidget
import com.parikshapro.library.ui.pages.students.edit.forms.StudentInfoFormState
import com.parikshapro.library.ui.pages.students.edit.forms.StudentInfoFormWidget
import com.parikshapro.library.ui.pages.students.parts.StudentAddressCard
import com.parikshapro.library.ui.pages.students.parts.StudentDocumentsCard
import com.parikshapro.library.ui.pages.students.parts.StudentInfoCard
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.line.DottedLine
import de.palm.composestateevents.EventEffect
import timber.log.Timber


/**
 * Created by Niraj on 15/07/2025
 */

@Composable
fun StudentEditPage(
    viewModel: StudentEditViewModel = hiltViewModel(), id: String? = null
) {


    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.loadStates()
    }


    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }


//
    BackHandler(enabled = true) {
        Timber.d("haha here")
//        viewModel.onPopBackStack(
//            LocalNavigationState.rootNavigation.getNavController
//                .previousBackStackEntry
//        )


        viewModel.navigateBack()
    }

    Box {
        StudentEditScreen(
            uiState = viewModel.uiState,
            snackbarHostState,
            viewModel.studentInfoFormState,
            viewModel.studentAddressFormState,

            viewModel.studentDocumentFormState,
//            student = viewModel.uiState.student,
            onUpdateUiState = {
                viewModel.onUpdateUiState(it)
            },
            navigateBack = {
                viewModel.navigateBack()
            },
            onCancelInfo = { viewModel.formCancelInfo() },
            onCancelAddress = { viewModel.formCancelAddress() },
            onCancelDocument = { viewModel.formCancelDocument() },
            onSubmitInfo = {
                viewModel.bFormSubmitInfo()
            },
            onSubmitAddress = {
                viewModel.bFormSubmitAddress()
            },
            onSubmitDocument = {
                viewModel.bFormSubmitDocument()
            }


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
                CircularProgressIndicator(
                    modifier = Modifier.width(64.dp),
                )

            }
        }
    }

}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentEditScreen(
    uiState: StudentEditUiState,
    snackbarHostState: SnackbarHostState,
    officeInfoFormState: MutableState<StudentInfoFormState>,
    studentAddressFormState: MutableState<StudentAddressFormState>,
    studentDocumentFormState: MutableState<StudentDocumentFormState>,
//    student: StudentRM? = null,
    onUpdateUiState: (uiState: StudentEditUiState) -> Unit = {},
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

        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },

        topBar = {
            TopAppBar(
                title = { Text("Student") },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                    }
                }
            )
        },
//        floatingActionButton = {
//            FloatingActionButton(onClick = onAdd) {
//                Icon(Icons.Default.Add, contentDescription = null)
//            }
//        }
    ) {

        LazyColumn(

            modifier = Modifier
//                .consumeWindowInsets(it)
                .fillMaxSize()

//                .padding(it) // Use padding() instead of contentPadding
                .consumeWindowInsets(it)
//                .imePadding()
            ,
            contentPadding = it,
            state = lazyListState
        ) {

//        Column(
//            modifier = Modifier
//                .padding(padding)
//
//                .fillMaxSize()
//
//                .verticalScroll(rememberScrollState()),
//        ) {
//            SearchBar(uiState.searchQuery, onSearch)

            item {
                Spacer(Modifier.height(8.dp))
            }

//            OfficeSelector(
//                modifier = Modifier
//                    .padding(horizontal = 20.dp)
//            )
            item {

                Box {
//                    StudentInfoFormWidget(
//                        modifier = Modifier.alpha(if (uiState.isRestrictedInfo) 0.4f else 1.0f),
//                        formState = officeInfoFormState,
//                        onSubmit = onSubmitInfo
//                    )
                    if (uiState.studentId != null && !uiState.isEditingInfo) {
//                        Box(
//                            Modifier
//                                .matchParentSize()
//                                .background(Color.Transparent)
//                                .clickable(enabled = true) { }
//                        )
                        StudentInfoCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = TdResDimens.dp20),
                            student = uiState.student,
                            isForEdit = !uiState.isRestrictedInfo,
                            onEdit = {
                                onUpdateUiState.invoke(
                                    uiState.copy(
                                        isEditingInfo = true,
                                        isRestrictedAddress = true,
                                        isRestrictedDocument = true
                                    )
                                )
                            }
                        )
                    } else {
                        StudentInfoFormWidget(
                            formState = officeInfoFormState,
                            onSubmit = onSubmitInfo,
                            onCancel = onCancelInfo
                        )
                    }
                }

            }

            if(uiState.studentId!=null) {

                item {


                    DottedLine(
                        Modifier
                            .fillMaxWidth()

                            .padding(horizontal = TdResDimens.dp20)
                    )
                }
                item {

                    Box {
//                    StudentAddressFormWidget(
//                        modifier = Modifier.alpha(if (uiState.isRestrictedAddress) 0.4f else 1.0f),
//                        formState = studentAddressFormState,
//                        onSubmit = onSubmitAddress
//                    )

                        if (uiState.studentId != null && !uiState.isEditingAddress) {
//                        Box(
//                            Modifier
//                                .matchParentSize()
//                                .background(Color.Transparent)
//                                .clickable(enabled = true) { }
//                        )
                            StudentAddressCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(TdResDimens.dp20),
                                student = uiState.student,
                                isForEdit = !uiState.isRestrictedAddress,
                                onEdit = {
                                    onUpdateUiState.invoke(
                                        uiState.copy(
                                            isEditingAddress = true,
                                            isRestrictedInfo = true,
                                            isRestrictedDocument = true
                                        )
                                    )
                                }
                            )
                        } else {
                            StudentAddressFormWidget(
                                formState = studentAddressFormState,
                                onSubmit = onSubmitAddress,
                                onCancel = onCancelAddress

                            )
                        }
//
//                    if (uiState.isRestrictedAddress) {
//                        Box(
//                            Modifier
//                                .matchParentSize()
//                                .background(Color.Transparent)
//                                .clickable(enabled = true) { }
//                        )
//                    }
                    }


                }

                item {


                    DottedLine(
                        Modifier
                            .fillMaxWidth()
                            .padding(horizontal = TdResDimens.dp20)
                    )
                }

                item {

                    Box {
//                    StudentInfoFormWidget(
//                        modifier = Modifier.alpha(if (uiState.isRestrictedInfo) 0.4f else 1.0f),
//                        formState = officeInfoFormState,
//                        onSubmit = onSubmitInfo
//                    )
                        if (uiState.studentId != null && !uiState.isEditingDocument) {
//                        Box(
//                            Modifier
//                                .matchParentSize()
//                                .background(Color.Transparent)
//                                .clickable(enabled = true) { }
//                        )
                            StudentDocumentsCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                student = uiState.student,
                                isForEdit = !uiState.isRestrictedDocument,
                                onEdit = {
                                    onUpdateUiState.invoke(
                                        uiState.copy(
                                            isEditingDocument = true,
                                            isRestrictedInfo = true,
                                            isRestrictedAddress = true
                                        )
                                    )
                                }
                            )
                        } else {
                            StudentDocumentFormWidget(
                                formState = studentDocumentFormState,
                                onSubmit = onSubmitDocument,
                                onCancel = onCancelDocument
                            )
                        }
                    }

                }
            }


            item {
                Spacer(Modifier.height(8.dp))
            }
            /*item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = TdResDimens.dp24),
                    horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8, Alignment.End),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Button(
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = Color.White.copy(alpha = 0.9f),
                            disabledContentColor = Color.White.copy(alpha = 0.48f),
                            disabledContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.26f)
                        ),
                        modifier = Modifier
                            .height(TdResDimens.dp48)
                            .defaultMinSize(minWidth = TdResDimens.dp132),
                        shape = RoundedCornerShape(TdResDimens.dp20),
//                        enabled = loginEditFormState.value.isEnabled,
                        onClick = {
                            navigateBack()
                        }) {
                        Text(
                            modifier = Modifier.padding(bottom = 0.dp),
                            text = "Back",
                            textAlign = TextAlign.Center,
                            style = TdResTextStyles.button,
                        )
                    }


                }
            }*/
        }
    }
}


@Preview(

    heightDp = 2000
)
@Composable
fun StudentEditScreenPreview() {

    var formStateInfo = remember {
        mutableStateOf(DummyDataStudent.FORM_INFO)
    }


    var formStateAddress = remember {
        mutableStateOf(DummyDataStudent.FORM_ADDRESS)
    }

    var formStateDocument = remember {
        mutableStateOf(DummyDataStudent.FORM_DOCUMENT)
    }
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        StudentEditScreen(
            uiState = StudentEditUiState(),
            snackbarHostState = snackbarHostState,
            formStateInfo,
            formStateAddress,
            formStateDocument
//            student = DummyDataStudent.STUDENT
        )
    }
}