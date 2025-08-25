package com.parikshapro.library.ui.pages.shifts.list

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
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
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
import com.parikshapro.library.domain.parts.shared.states.rememberActiveOffice
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.pages.shifts.edit.ShiftEditResultArg
import com.parikshapro.library.ui.pages.shifts.list.parts.ShiftItem
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.sections.pager.ErrorMessage
import com.parikshapro.library.ui.sections.pager.LoadingNextPageItem
import com.parikshapro.library.ui.sections.pager.PageLoader
import com.parikshapro.library.ui.shared.office.OfficeSelector
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.AddButtonWidget
import de.palm.composestateevents.EventEffect
import kotlinx.coroutines.flow.MutableStateFlow
import timber.log.Timber


/**
 * Created by Niraj on 26/06/2025
 */
@Composable
fun ShiftsPage(

    entry: NavBackStackEntry,
    viewModel: ShiftsViewModel = hiltViewModel()
) {
    val snackbarHostState = remember { SnackbarHostState() }

    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }


//
    BackHandler(enabled = true) {
        Timber.d("haha here")

        viewModel.navigateBack()
    }

    val result =
        entry.savedStateHandle.getLiveData<ShiftEditResultArg>(ShiftEditResultArg.RESULT_KEY)
    DisposableEffect(result) { // <- Tied to LiveData itself
        Timber.d("ShiftsPage rememberNavigationResult 1: ")
        val observer = Observer<ShiftEditResultArg?> { resultArgs ->
            if (resultArgs != null) {
                Timber.d("Received shift: ${resultArgs.resultArg}")
                Timber.d("Received shift: $resultArgs")
                entry.savedStateHandle.remove<ShiftEditResultArg>(
                    ShiftEditResultArg.RESULT_KEY
                )

                if (resultArgs.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    viewModel.loadStates(isUpdated = true)
                }

            }
        }
        result.observeForever(observer)
        onDispose {

            Timber.d("ShiftsPage rememberNavigationResult 2: dispose")
            result.removeObserver(observer)
        }
    }



    ShiftsScreen(
        uiState = viewModel.uiState,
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
        },
        onAddOffice = {
            viewModel.navigateToAddOffice()
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShiftsScreen(
    uiState: ShiftsUiState,
    navigateBack: () -> Unit = {},
    pagingStateFlow: MutableStateFlow<PagingData<ShiftRM>> = MutableStateFlow(value = PagingData.empty()),

    onAdd: () -> Unit = {},
    onEdit: (ShiftRM) -> Unit = {},
    onDelete: (ShiftRM) -> Unit = {},

    onAddOffice: () -> Unit = {}
) {
    val selectedOffice by rememberActiveOffice()

    val pagingItems: LazyPagingItems<ShiftRM> = pagingStateFlow.collectAsLazyPagingItems()


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Shifts") },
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
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
//            SearchBar(uiState.searchQuery, onSearch)
            Spacer(Modifier.height(8.dp))

            Row(
                modifier = Modifier
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8)
            ) {
//                SearchInputWidget(Modifier.weight(1f))
                OfficeSelector(modifier = Modifier.weight(1f),
                    isSolid = false,
                    onClickAdd = onAddOffice)

                if(selectedOffice!=null) {
                    AddButtonWidget(
                        onClick = onAdd
                    )
                }
            }


            Spacer(Modifier.height(8.dp))
            LazyColumn(
                modifier = Modifier
                    .padding(horizontal = 20.dp)

            ) {
                items(pagingItems.itemCount) { index ->
                    pagingItems[index]?.let { shift ->
                        ShiftItem(
                            shift = shift,
                            office = uiState.selectedOffice,
                            onEdit = { onEdit.invoke(shift) },
                            onDelete = { onDelete.invoke(shift) })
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
                            item {
                                ErrorMessage(
                                    modifier = Modifier.fillParentMaxSize(),
                                    message = error.error.localizedMessage!!,
                                    onClickRetry = { retry() })
                            }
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
fun ShiftsScreenPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        ShiftsScreen(uiState = ShiftsUiState())
    }
}
