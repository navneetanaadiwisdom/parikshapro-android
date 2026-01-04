package com.parikshapro.library.ui.pages.offices.list

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Observer
import androidx.navigation.NavBackStackEntry
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.pages.offices.edit.OfficeEditResultArg
import com.parikshapro.library.ui.pages.offices.list.parts.OfficeItem
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.sections.pager.ErrorMessage
import com.parikshapro.library.ui.sections.pager.LoadingNextPageItem
import com.parikshapro.library.ui.sections.pager.PageLoader
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.AddButtonWidget
import com.parikshapro.library.ui.widgets.search.SearchInputWidget
import de.palm.composestateevents.EventEffect
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber


/**
 * Created by Niraj on 27/06/2025
 */
@Composable
fun OfficesPage(
    viewModel: OfficesViewModel = hiltViewModel(), entry: NavBackStackEntry
) {

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        Timber.d("#snackbar office create showSnackbar")
        snackbarHostState.showSnackbar(it)
    }

    BackHandler(enabled = true) {
//        Timber.d("haha here")
        viewModel.navigateBack()
    }


    val result =
        entry.savedStateHandle.getLiveData<OfficeEditResultArg>(OfficeEditResultArg.RESULT_KEY)
    DisposableEffect(result) { // <- Tied to LiveData itself
        Timber.d("OfficesPage rememberNavigationResult 1: ")
        val observer = Observer<OfficeEditResultArg?> { office ->
            if (office != null) {
                Timber.d("Received Office: ${office.resultArg}")
                Timber.d("Received Office: $office")
                entry.savedStateHandle.remove<OfficeEditResultArg>(OfficeEditResultArg.RESULT_KEY)

                if (office.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    if (office.isCreated) {
                        Timber.d("#snackbar office create")
                        viewModel.triggerEventSnackbar("New Office Created!!")
                        /*scope.launch {
                            delay(300)
                            viewModel.triggerEventSnackbar("New Office Created!!")
                        }*/
                    }
                    viewModel.loadStates(isUpdated = true)
                }

            }
        }
        result.observeForever(observer)
        onDispose {

            Timber.d("OfficesPage rememberNavigationResult 2: dispose")
            result.removeObserver(observer)
        }
    }

    OfficesScreen(
        uiState = viewModel.uiState,
        snackbarHostState,
        pagingStateFlow = viewModel.pagingDataState,
        navigateBack = {
            viewModel.navigateBack()
        },
        onAdd = {
            viewModel.navigateToEdit(null)
        },
        onEdit = {
            viewModel.navigateToEdit(it)
        },
        onDelete = {
            viewModel.delete(it)
        }

    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OfficesScreen(
    uiState: OfficesUiState,
    snackbarHostState: SnackbarHostState,
    navigateBack: () -> Unit = {},
    pagingStateFlow: MutableStateFlow<PagingData<OfficeRM>> = MutableStateFlow(value = PagingData.empty()),
    onAdd: () -> Unit = {},
    onEdit: (OfficeRM) -> Unit = {},
    onDelete: (OfficeRM) -> Unit = {}
) {
    val pagingItems: LazyPagingItems<OfficeRM> = pagingStateFlow.collectAsLazyPagingItems()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Offices") },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
//        floatingActionButton = {
//            FloatingActionButton(onClick = onAdd) {
//                Icon(Icons.Default.Add, contentDescription = null)
//            }
//        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
//            SearchBar(uiState.searchQuery, onSearch)
            Spacer(Modifier.height(8.dp))


//            OfficeSelector(
//                modifier = Modifier
//                    .padding(horizontal = 20.dp)
//            )

            Row(
                modifier = Modifier
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8)
            ) {
//                SearchInputWidget(Modifier.weight(1f))
                AddButtonWidget(
                    Modifier.weight(1f),
                    label = "Add Office",
                    onClick = onAdd
                )
            }
            Spacer(Modifier.height(8.dp))
            LazyColumn(
                modifier = Modifier
                    .padding(horizontal = 20.dp)

            ) {
                items(pagingItems.itemCount) { index ->
                    pagingItems[index]?.let { entity ->
                        OfficeItem(
                            office = entity,
                            onEdit = { onEdit.invoke(entity) },
                            onDelete = {

                                onDelete.invoke(entity)
                            }
                        )
                        Spacer(Modifier.height(12.dp))
                    }
                }
                pagingItems.apply {
                    when {
                        loadState.refresh is LoadState.Loading -> {
                            item { PageLoader(modifier = Modifier.fillParentMaxSize()) }
                        }

                        /* loadState.refresh is LoadState.Error -> {
                             val error = pagingItems.loadState.refresh as LoadState.Error
                            *//* item {
                                ErrorMessage(
                                    modifier = Modifier.fillParentMaxSize(),
                                    message = error.error.localizedMessage!!,
                                    onClickRetry = { retry() })
                            }*//*
                        }*/

                        loadState.append is LoadState.Loading -> {
                            item { LoadingNextPageItem(modifier = Modifier) }
                        }


                        /*loadState.append is LoadState.Error -> {
                            val error = pagingItems.loadState.append as LoadState.Error
                            item {
                                ErrorMessage(
                                    modifier = Modifier,
                                    message = error.error.localizedMessage!!,
                                    onClickRetry = { retry() })
                            }
                        }*/
//                    else -> {
//                        item { Spacer(modifier = Modifier) }
//                    }
                    }
                }
            }
        }
    }
}


@Preview()
@Composable
fun OfficesScreenPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        OfficesScreen(
            uiState = OfficesUiState(),
            snackbarHostState = snackbarHostState,
        )
    }
}
