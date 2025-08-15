package com.parikshapro.library.ui.pages.configure

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.data.dummy.DummyDataTenant
import com.parikshapro.library.ui.pages.configure.forms.TenantAddressFormState
import com.parikshapro.library.ui.pages.configure.forms.TenantAddressFormWidget
import com.parikshapro.library.ui.pages.configure.forms.TenantDocumentFormState
import com.parikshapro.library.ui.pages.configure.forms.TenantDocumentFormWidget
import com.parikshapro.library.ui.pages.configure.forms.TenantInfoFormState
import com.parikshapro.library.ui.pages.configure.forms.TenantInfoFormWidget
import com.parikshapro.library.ui.pages.configure.parts.TenantAddressCard
import com.parikshapro.library.ui.pages.configure.parts.TenantDocumentsCard
import com.parikshapro.library.ui.pages.configure.parts.TenantInfoCard
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.line.DottedLine
import de.palm.composestateevents.EventEffect
import timber.log.Timber


/**
 * Created by Niraj on 29-07-2025
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfigurePage(
    viewModel: ConfigureViewModel = hiltViewModel()
) {

//    OfficesScreen(
//    uiState = viewModel.uiState,
//    pagingStateFlow = viewModel.pagingDataState,
//
//    )

    /*Scaffold(
    topBar = {
        TopAppBar(
            title = { Text("Shifts") },
            navigationIcon = {
                IconButton(onClick = { *//* Back *//* }) {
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
    )
    {
        padding ->
        Column(modifier = Modifier
            .padding(padding)
            .fillMaxSize()) {  }
    }*/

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
        TenantEditScreen(
            uiState = viewModel.uiState,
            snackbarHostState,
            viewModel.tenantInfoFormState,
            viewModel.tenantAddressFormState,

            viewModel.tenantDocumentFormState,
//            tenant = viewModel.uiState.tenant,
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
fun TenantEditScreen(
    uiState: ConfigureEditUiState,
    snackbarHostState: SnackbarHostState,
    tenantInfoFormState: MutableState<TenantInfoFormState>,
    tenantAddressFormState: MutableState<TenantAddressFormState>,
    tenantDocumentFormState: MutableState<TenantDocumentFormState>,
//    tenant: TenantRM? = null,
    onUpdateUiState: (uiState: ConfigureEditUiState) -> Unit = {},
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
                title = { Text("Configure") },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                    }
                }
            )
        },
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


            item {
                Spacer(Modifier.height(8.dp))
            }

            item {

                Box {
                    if (uiState.tenantId != null && !uiState.isEditingInfo) {

                        TenantInfoCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = TdResDimens.dp20),
                            tenant = uiState.tenant,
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
                        TenantInfoFormWidget(
                            formState = tenantInfoFormState,
                            onSubmit = onSubmitInfo,
                            onCancel = onCancelInfo
                        )
                    }
                }

            }

            if (uiState.tenantId != null) {

                /*item {


                    DottedLine(
                        Modifier
                            .fillMaxWidth()

                            .padding(horizontal = TdResDimens.dp20)
                    )
                }*/
                item {
                    Spacer(
                        Modifier
                            .fillMaxWidth()
                            .height( TdResDimens.dp20)
                    )
                }
                item {

                    Box {
//                    TenantAddressFormWidget(
//                        modifier = Modifier.alpha(if (uiState.isRestrictedAddress) 0.4f else 1.0f),
//                        formState = tenantAddressFormState,
//                        onSubmit = onSubmitAddress
//                    )

                        if (uiState.tenantId.isNotBlank() && !uiState.isEditingAddress) {
//                        Box(
//                            Modifier
//                                .matchParentSize()
//                                .background(Color.Transparent)
//                                .clickable(enabled = true) { }
//                        )
                            TenantAddressCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = TdResDimens.dp20),
                                tenant = uiState.tenant,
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
                            TenantAddressFormWidget(
                                formState = tenantAddressFormState,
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

               /* item {


                    DottedLine(
                        Modifier
                            .fillMaxWidth()
                            .padding(horizontal = TdResDimens.dp20)
                    )
                }*/

                item {
                    Spacer(
                        Modifier
                            .fillMaxWidth()
                            .height( TdResDimens.dp20)
                    )
                }

                item {

                    Box {
                        if (!uiState.isEditingDocument) {
                            TenantDocumentsCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                tenant = uiState.tenant,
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
                            TenantDocumentFormWidget(
                                formState = tenantDocumentFormState,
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

        }
    }
}


@Preview(

    heightDp = 1000
)
@Composable
fun TenantEditScreenPreview() {

    val formStateInfo = remember {
        mutableStateOf(DummyDataTenant.FORM_INFO)
    }


    val formStateAddress = remember {
        mutableStateOf(DummyDataTenant.FORM_ADDRESS)
    }

    val formStateDocument = remember {
        mutableStateOf(DummyDataTenant.FORM_DOCUMENT)
    }
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        TenantEditScreen(
            uiState = ConfigureEditUiState(
                isEditingAddress = false,
                isEditingInfo = false,
                isEditingDocument = false,
                tenantId = "lib123"
            ),
            snackbarHostState = snackbarHostState,
            formStateInfo,
            formStateAddress,
            formStateDocument
//            tenant = DummyDataTenant.STUDENT
        )
    }
}