package com.parikshapro.library.ui.pages.expenses.list

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.FirstBaseline
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Observer
import androidx.navigation.NavBackStackEntry
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.parikshapro.library.data.dummy.DummyDataExpense
import com.parikshapro.library.types.expenses.ExpenseRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.pages.expenses.args.ExpenseEditResultArg
import com.parikshapro.library.ui.pages.expenses.list.parts.ExpenseItem
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.pager.LoadingNextPageItem
import com.parikshapro.library.ui.sections.pager.PageLoader
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.utilities.scroll.rememberCollapsibleHeaderState
import com.parikshapro.library.ui.widgets.buttons.AddButtonWidget
import com.parikshapro.library.ui.pages.expenses.list.filters.ExpenseFilterWidget
import com.parikshapro.library.ui.pages.expenses.list.filters.ExpenseFilters
import de.palm.composestateevents.EventEffect
import kotlinx.coroutines.flow.MutableStateFlow

/**
 * Created by Niraj on 20/04/2026
 */
@Composable
fun ExpensesPage(
    entry: NavBackStackEntry,
    viewModel: ExpensesViewModel = hiltViewModel()
) {
    val snackbarHostState = remember { SnackbarHostState() }

    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    BackHandler(enabled = true) {
        viewModel.navigateBack()
    }

    val result = entry.savedStateHandle.getLiveData<ExpenseEditResultArg>(ExpenseEditResultArg.RESULT_KEY)
    DisposableEffect(result) {
        val observer = Observer<ExpenseEditResultArg?> { resultArgs ->
            if (resultArgs != null) {
                entry.savedStateHandle.remove<ExpenseEditResultArg>(ExpenseEditResultArg.RESULT_KEY)
                if (resultArgs.resultArg == UiConstants.NavigationResultArgs.resultSuccess) {
                    viewModel.loadPager()
                }
            }
        }
        result.observeForever(observer)
        onDispose {
            result.removeObserver(observer)
        }
    }

    ExpensesScreen(
        uiState = viewModel.uiState,
        pagingItems = viewModel.pagingDataState.collectAsLazyPagingItems(),
        navigateBack = { viewModel.navigateBack() },
        onAdd = { viewModel.navigateToEdit(null) },
        onEdit = { viewModel.navigateToEdit(it) },
        onDelete = { viewModel.delete(it) },
        onFiltersChanged = { viewModel.updateFilters(it) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpensesScreen(
    uiState: ExpensesUiState,
    pagingItems: LazyPagingItems<ExpenseRM> ,
    navigateBack: () -> Unit = {},
    onAdd: () -> Unit = {},
    onEdit: (ExpenseRM) -> Unit = {},
    onDelete: (ExpenseRM) -> Unit = {},
    onFiltersChanged: (ExpenseFilters) -> Unit = {}
) {
    val lazyListState = rememberLazyListState()
    val estimatedItemHeightPx = with(LocalDensity.current) { 100.dp.toPx() }
    val snapThresholdPx = with(LocalDensity.current) { 60.dp.toPx() }

    val isCollapsed by rememberCollapsibleHeaderState(
        lazyListState = lazyListState,
        snapThresholdPx = snapThresholdPx,
        estimatedItemHeightPx = estimatedItemHeightPx
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Expense", style = TdResTextStyles.h4Medium) },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // Expenses List
            LazyColumn(
                state = lazyListState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = TdResDimens.dp20),
                verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12),
                contentPadding = PaddingValues(top = 170.dp, bottom = TdResDimens.dp20) // adjusted for header + filters
            ) {
                items(pagingItems.itemCount) { index ->
                    pagingItems[index]?.let { expense ->
                        ExpenseItem(
                            expense = expense,
                            onEdit = { onEdit(expense) },
                            onDelete = { onDelete(expense) }
                        )
                    }
                }

                pagingItems.apply {
                    when {
                        loadState.refresh is LoadState.Loading -> {
                            item { PageLoader(modifier = Modifier.fillParentMaxSize()) }
                        }
                        loadState.append is LoadState.Loading -> {
                            item { LoadingNextPageItem(modifier = Modifier) }
                        }
                        loadState.refresh is LoadState.NotLoading && itemCount == 0 -> {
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
                                        "No expenses available",
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Collapsible Header section
            val expandedHeight = 90.dp
            val collapsedHeight = 0.dp

            val targetHeight by animateDpAsState(
                if (isCollapsed) collapsedHeight else expandedHeight,
                label = "headerSnap"
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = MaterialTheme.colorScheme.background)
            ) {
                // Total Amount Section - collapsible
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(targetHeight)
                        .padding(horizontal = TdResDimens.dp20),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (targetHeight > 40.dp) {
                        Text(
                            text = "Total Amount",
                            style = TdResTextStyles.h6.copy(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                        )
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                modifier = Modifier.alignBy(FirstBaseline),
                                text = "₹",
                                style = TdResTextStyles.h6,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                modifier = Modifier.alignBy(FirstBaseline),
                                text = "${uiState.totalAmount}",
                                style = TdResTextStyles.h1Bold.copy(fontSize = 32.sp),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                // Search and Add Section - fixed below amount section
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = TdResDimens.dp20, end = TdResDimens.dp20, top = 4.dp, bottom = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
                ) {
                    ExpenseFilterWidget(
                        modifier = Modifier.weight(1f),
                        filters = uiState.filters,
                        onFiltersChanged = onFiltersChanged
                    )
                    
                    AddButtonWidget(onClick = onAdd)
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ExpensesScreenPreview() {
    val dummyExpenses = DummyDataExpense.EXPENSE_LIST
    val pagingData = PagingData.from(dummyExpenses)
    val pagingItems = MutableStateFlow(pagingData).collectAsLazyPagingItems()

    ParikshaProLibraryTheme(darkTheme = true) {
        ExpensesScreen(
            uiState = ExpensesUiState(
                totalAmount = 422.0,
//                searchQuery = ""
            ),
            pagingItems = pagingItems
        )
    }
}
