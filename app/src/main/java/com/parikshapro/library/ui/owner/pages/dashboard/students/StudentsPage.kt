package com.parikshapro.library.ui.owner.pages.dashboard.students

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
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
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.pages.allocations.seats.edit.SeatAllocationEditResultArg
import com.parikshapro.library.ui.owner.pages.dashboard.args.DashboardArgsResultWatcher
import com.parikshapro.library.ui.pages.students.args.StudentResultArg
import com.parikshapro.library.ui.pages.students.list.parts.StudentItem
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.sections.pager.ErrorMessage
import com.parikshapro.library.ui.sections.pager.LoadingNextPageItem
import com.parikshapro.library.ui.sections.pager.PageLoader
import com.parikshapro.library.ui.sections.students.filters.StudentFilterWidget
import com.parikshapro.library.ui.sections.students.filters.StudentFilters
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.AddButtonWidget
import com.parikshapro.library.ui.widgets.search.SearchInputWidget
import de.palm.composestateevents.EventEffect
import kotlinx.coroutines.flow.MutableStateFlow
import timber.log.Timber


/**
 * Created by Niraj on 02-08-2025
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun StudentsPage(
    snackbarHostState: SnackbarHostState,
    entry: NavBackStackEntry,
    viewModel: StudentsViewModel = hiltViewModel()

) {


    val context = LocalContext.current

//    val lazyListState = rememberLazyListState()
//    val snackbarHostState = remember { SnackbarHostState() }


    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    /*
    val result =
        entry.savedStateHandle.getLiveData<StudentResultArg>(StudentResultArg.RESULT_KEY)
    DisposableEffect(result) { // <- Tied to LiveData itself
        Timber.d("StudentsPage rememberNavigationResult 1: ")
        val observer = Observer<StudentResultArg?> { student ->
            if (student != null) {
                Timber.d("Received Student: ${student.resultArg}")
                Timber.d("Received Student: $student")
                entry.savedStateHandle.remove<StudentResultArg>(StudentResultArg.RESULT_KEY)

                if (student.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    viewModel.loadStates()
                }

            }
        }
        result.observeForever(observer)
        onDispose {

            Timber.d("OfficesPage rememberNavigationResult 2: dispose")
            result.removeObserver(observer)
        }
    }
    */

    /*

    val resultSeatAllocation =
        entry.savedStateHandle.getLiveData<SeatAllocationEditResultArg>(SeatAllocationEditResultArg.RESULT_KEY)
    DisposableEffect(resultSeatAllocation) { // <- Tied to LiveData itself
        val observerSeatAllocation = Observer<SeatAllocationEditResultArg?> { resultArgs ->
            if (resultArgs != null) {
                entry.savedStateHandle.remove<SeatAllocationEditResultArg>(
                    SeatAllocationEditResultArg.RESULT_KEY
                )

                if (resultArgs.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    viewModel.loadStates()
                }
            }
        }
        resultSeatAllocation.observeForever(observerSeatAllocation)
        onDispose {
            resultSeatAllocation.removeObserver(observerSeatAllocation)
        }
    }

    */


    DashboardArgsResultWatcher(entry) {
        viewModel.loadStates()
    }



    Box {

        StudentsScreen(
            uiState = viewModel.uiState,
            pagingStateFlow = viewModel.pagingDataState,
            onDetail = { viewModel.navigateToDetail(it) },
            onAdd = {
                viewModel.navigateToEdit(null)
            },
            onEdit = {
                viewModel.navigateToEdit(it)
            },
            onDelete = {
                viewModel.delete(it)
            },
            onSeatAllocation = {
                viewModel.navigateToSeatAllocation(it)
            },
            onLockerAllocation = {
                viewModel.navigateToLockerAllocation(it)

            },
            onPaymentEdit = {
                viewModel.navigateToPaymentEdit(it)
            },
            onSearch = {
                viewModel.onSearchQueryChanged(it)
            },
            onFiltersChanged = {
                viewModel.onFiltersChanged(it)// -> Unit =

            },
            onAddOffice = {
                viewModel.navigateToAddOffice()
            },
            rejoin = {
                viewModel.rejoin(it)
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

@Composable
fun StudentsScreen(


    uiState: StudentsUiState,
    paddingValues: PaddingValues = PaddingValues(

        0.dp
    ),
    pagingStateFlow: MutableStateFlow<PagingData<StudentRM>> = MutableStateFlow(value = PagingData.empty()),

    onSearch: (String) -> Unit = {},
    onFiltersChanged: (StudentFilters) -> Unit = {},
    onDetail: (StudentRM) -> Unit = {},
    onAdd: () -> Unit = {},
    onEdit: (StudentRM) -> Unit = {},
    onDelete: (StudentRM) -> Unit = {},
    onSeatAllocation: (StudentRM) -> Unit = {},
    onLockerAllocation: (StudentRM) -> Unit = {},
    onPaymentEdit: (StudentRM) -> Unit = {},
    rejoin: (StudentRM) -> Unit = {},
    onAddOffice: () -> Unit = {},


    ) {
    val pagingItems: LazyPagingItems<StudentRM> = pagingStateFlow.collectAsLazyPagingItems()

    val selectedOffice by rememberActiveOffice()

    val lazyListState = rememberLazyListState()
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
    ) {
        Spacer(Modifier.height(8.dp))



        Row(
            modifier = Modifier
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8)
        ) {

            if (selectedOffice == null) {
                AddButtonWidget(
                    Modifier.weight(1f),
                    label = "Add Office",
                    onClick = onAddOffice
                )
            } else {

                SearchInputWidget(
                    Modifier.weight(1f),
                    hint = "Type name ..",
                    onQueryChange = onSearch,
                    trailingIcon = {
                        StudentFilterWidget(
                            modifier = Modifier,
                            filters = uiState.filters,
                            onFiltersChanged = {
                                onFiltersChanged?.invoke(it)
                            }
                        )
                    },

                    query = uiState.searchQuery
                )
                AddButtonWidget(onClick = onAdd)
            }
        }


        Spacer(Modifier.height(8.dp))
        LazyColumn(

            modifier = Modifier
                .padding(horizontal = 20.dp)
//                .consumeWindowInsets(it)
//                .fillMaxSize()

//                .padding(it) // Use padding() instead of contentPadding
//                .consumeWindowInsets(paddingValues)
//                .imePadding()
            ,
            verticalArrangement = Arrangement.spacedBy(20.dp),
//            contentPadding = paddingValues,
            state = lazyListState
        ) {
            items(pagingItems.itemCount) { index ->
                pagingItems[index]?.let { entity ->
                    StudentItem(
                        student = entity,
                        onDetail = { onDetail.invoke(entity) },
                        onEdit = { onEdit.invoke(entity) },
                        onDelete = { onDelete.invoke(entity) },
                        onSeatAllocation = { onSeatAllocation.invoke(entity) },
                        onLockerAllocation = {
                            onLockerAllocation.invoke(entity)
                        },
                        rejoin = rejoin,

                        onPaymentEdit = { onPaymentEdit.invoke(entity) })

//                    Spacer(Modifier.height(12.dp))
                }
            }

            pagingItems.apply {
                when {
                    loadState.refresh is LoadState.Loading -> {
                        item { PageLoader(modifier = Modifier.fillParentMaxSize()) }
                    }

                    /*loadState.refresh is LoadState.Error -> {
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

                    pagingItems.loadState.refresh is LoadState.NotLoading &&
                            pagingItems.itemCount == 0 -> {
                        item {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.01f),
                                        shape = RoundedCornerShape(TdResDimens.dp20)
                                    )
                                    .padding(20.dp)
                            ) {
                                Text(
                                    "No students available",
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                                )
                            }
                        }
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

@Preview(
//    widthDp = 1000
)
@Composable
fun StudentsScreenPreview() {
//    var profileEditFormState = remember {
//        mutableStateOf(ProfileEditFormState())
//    }
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        StudentsScreen(uiState = StudentsUiState())


    }
}