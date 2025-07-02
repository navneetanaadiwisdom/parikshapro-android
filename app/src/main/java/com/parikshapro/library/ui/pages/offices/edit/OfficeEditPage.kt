package com.parikshapro.library.ui.pages.offices.edit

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.ui.nav.LocalNavigationState
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeAddressFormState
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeAddressFormWidget
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeInfoFormState
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeInfoFormWidget
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import timber.log.Timber


/**
 * Created by Niraj on 29/06/2025
 */
@Composable
fun OfficeEditPage(
    viewModel: OfficeEditViewModel = hiltViewModel(),
    id: String? = null
) {
    LaunchedEffect(Unit) {
        viewModel.loadStates()
    }

    BackHandler {
        Timber.d("haha here")
        viewModel.onPopBackStack(LocalNavigationState.rootNavigation.getNavController
            .previousBackStackEntry)


    }

    Box {
        OfficeEditScreen(
            uiState = viewModel.uiState,
            viewModel.officeInfoFormState,
            viewModel.officeAddressFormState,
            navigateBack = {
                viewModel.navigateBack()
            },
            onSubmitInfo = {
                viewModel.bFormSubmitInfo()
            },
            onSubmitAddress = {
                viewModel.bFormSubmitAddress()
            },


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
fun OfficeEditScreen(
    uiState: OfficeEditUiState,
    officeInfoFormState: MutableState<OfficeInfoFormState>,
    officeAddressFormState: MutableState<OfficeAddressFormState>,
//    onEdit: (Shift) -> Unit,
    navigateBack: () -> Unit = {},

    onCancel: () -> Unit = {},
    onSubmitInfo: () -> Unit = {},
    onSubmitAddress: () -> Unit = {}
) {
    val lazyListState = rememberLazyListState()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Office") },
                navigationIcon = {
                    IconButton(onClick = { /* Back */ }) {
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
                .consumeWindowInsets(it)
                .imePadding()
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween,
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
                OfficeInfoFormWidget(

                    formState = officeInfoFormState,
                    onSubmit = onSubmitInfo
                )
            }
            item {
                OfficeAddressFormWidget(

                    formState = officeAddressFormState,
                    onSubmit = onSubmitAddress
                )
            }

            item {
                Spacer(Modifier.height(8.dp))
            }
            item {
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
            }
        }
    }
}


@Preview()
@Composable
fun OfficeEditScreenPreview() {

    var formStateInfo = remember {
        mutableStateOf(DummyDataOffice.FORM_INFO)
    }


    var formStateAddress = remember {
        mutableStateOf(DummyDataOffice.FORM_ADDRESS)
    }
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        OfficeEditScreen(
            uiState = OfficeEditUiState(),
            formStateInfo,
            formStateAddress
        )
    }
}