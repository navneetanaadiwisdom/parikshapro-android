package com.parikshapro.library.ui.pages.allocations.locker.edit

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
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
import com.parikshapro.library.data.dummy.DummyDataLockerAllocation
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.pages.allocations.locker.edit.forms.LockerAllocationFormState
import com.parikshapro.library.ui.pages.allocations.locker.edit.forms.LockerAllocationFormWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect
import timber.log.Timber


/**
 * Created by Niraj on 28-08-2025
 */
@Composable
fun LockerAllocationEditPage(
    viewModel: LockerAllocationEditViewModel = hiltViewModel(),
    id: String? = null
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

    BackHandler(enabled = true) {
        Timber.d("haha here")
//        viewModel.onPopBackStack(
//            LocalNavigationState.rootNavigation.getNavController
//                .previousBackStackEntry
//        )


        viewModel.navigateBack()
    }

    Box {
        LockerAllocationEditScreen(
            uiState = viewModel.uiState,
            snackbarHostState,
            viewModel.lockerAllocationFormState,
            navigateBack = {
                viewModel.navigateBack()
            },
            onSubmit = {
                viewModel.bFormSubmit()
            },
            onDelete = {
                viewModel.bFormDelete()
            },
            onOfficeChanged = {
                viewModel.updateOffice(it)
            },
            resetLockerSelections = {
                viewModel.resetLockerSelections()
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
fun LockerAllocationEditScreen(
    uiState: LockerAllocationEditUiState,
    snackbarHostState: SnackbarHostState,
    lockerAllocationFormState: MutableState<LockerAllocationFormState>,

    navigateBack: () -> Unit = {},

    onSubmit: () -> Unit = {},
    onDelete: () -> Unit = {},
    onOfficeChanged: (OfficeRM?) -> Unit = { },
    resetLockerSelections: () -> Unit = {},
) {
    val lazyListState = rememberLazyListState()
    Scaffold(

        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },

        topBar = {
            TopAppBar(
                title = { Text("Locker Allocation") },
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
//            verticalArrangement = Arrangement.sp,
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
                LockerAllocationFormWidget(
                    formState = lockerAllocationFormState,
                    allocations = uiState.allocations,
                    onSubmit = onSubmit,
                    onCancel = navigateBack,
                    onDelete = onDelete,

                    onOfficeChanged = onOfficeChanged,
                    resetLockerSelections =resetLockerSelections

                )


            }


            item {
                Spacer(Modifier.height(8.dp))
            }

        }
    }
}


@Preview()
@Composable
fun LockerAllocationEditScreenPreview() {


    var formState = remember {
        mutableStateOf(DummyDataLockerAllocation.FORM_EDIT)
    }
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        LockerAllocationEditScreen(
            uiState = LockerAllocationEditUiState(),
            snackbarHostState = snackbarHostState,
            formState
        )
    }
}