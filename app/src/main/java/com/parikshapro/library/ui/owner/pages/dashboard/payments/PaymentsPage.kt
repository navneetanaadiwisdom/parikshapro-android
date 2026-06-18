package com.parikshapro.library.ui.owner.pages.dashboard.payments

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.FirstBaseline
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavBackStackEntry
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.parikshapro.library.types.allocations.PaymentHistoryRM
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.owner.pages.dashboard.args.DashboardArgsResultWatcher
import com.parikshapro.library.ui.owner.pages.dashboard.students.StudentsUiState
import com.parikshapro.library.ui.owner.pages.dashboard.students.StudentsViewModel
import com.parikshapro.library.ui.pages.payments.list.PaymentsListUiState
import com.parikshapro.library.ui.pages.payments.list.item.PaymentItemCard
import com.parikshapro.library.ui.pages.students.list.parts.StudentItem
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.pager.ErrorMessage
import com.parikshapro.library.ui.sections.pager.LoadingNextPageItem
import com.parikshapro.library.ui.sections.pager.PageLoader
import com.parikshapro.library.ui.sections.payments.filters.PaymentFilterWidget
import com.parikshapro.library.ui.sections.payments.filters.PaymentFilters
import com.parikshapro.library.ui.sections.students.filters.StudentFilterWidget
import com.parikshapro.library.ui.sections.students.filters.StudentFilters
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.utilities.scroll.rememberCollapsibleHeaderState
import com.parikshapro.library.ui.widgets.buttons.AddButtonWidget
import com.parikshapro.library.ui.widgets.search.SearchInputWidget
import de.palm.composestateevents.EventEffect
import kotlinx.coroutines.flow.MutableStateFlow
import timber.log.Timber
import kotlin.invoke


/**
 * Created by Niraj on 02-08-2025
 */
@Composable
fun PaymentsPage(
    snackbarHostState: SnackbarHostState,

    entry: NavBackStackEntry,
    viewModel: PaymentsViewModel = hiltViewModel(),
    paddingValues: PaddingValues = PaddingValues()

) {

    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    DashboardArgsResultWatcher(entry) {
        Timber.d("#PaymentsPage reload State")
        viewModel.loadStates()
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        PaymentsScreen(
            uiState = viewModel.uiState,
            pagingStateFlow = viewModel.pagingDataState,
            paddingValues = paddingValues,
            onSearch = {
                viewModel.onSearchQueryChanged(it)
            },
            onFiltersChanged = {
                viewModel.onFiltersChanged(it)// -> Unit =

            },
            onClickItem = {
                viewModel.navigateToReceipt(it)
            },
            onEditItem = {
                viewModel.navigateToEdit(it)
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
fun PaymentsScreen(
    uiState: PaymentsUiState,
    paddingValues: PaddingValues = PaddingValues(0.dp),
    pagingStateFlow: MutableStateFlow<PagingData<PaymentRM>> = MutableStateFlow(value = PagingData.empty()),
    onSearch: (String) -> Unit = {},
    onAdd: () -> Unit = {},

    onFiltersChanged: (PaymentFilters) -> Unit = {},
    onClickItem: (PaymentRM) -> Unit = {},
    onEditItem: (PaymentRM) -> Unit = {}

    ) {
    val pagingItems = pagingStateFlow.collectAsLazyPagingItems()
    val lazyListState = rememberLazyListState()
    val estimatedItemHeightPx = with(LocalDensity.current) { 240.dp.toPx() }
    val snapThresholdPx = with(LocalDensity.current) { 100.dp.toPx() }
    // collapse logic based on first visible item's scroll offset
    val scrollOffset = remember { derivedStateOf { lazyListState.firstVisibleItemScrollOffset } }
    val isCollapsed by rememberCollapsibleHeaderState(
        lazyListState = lazyListState,
        snapThresholdPx = snapThresholdPx,
        estimatedItemHeightPx = estimatedItemHeightPx
    )




    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            state = lazyListState,
            contentPadding = PaddingValues(top = 160.dp), // header + search bar height

            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),

            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            items(pagingItems.itemCount) { index ->
                pagingItems[index]?.let { entity ->
                    PaymentItemCard(
                        payment = entity,
                        onClick = {
                            onClickItem.invoke(entity)
                        },
                        onEdit = {
                            onEditItem.invoke(entity)
                        }
                    )
                }
            }
            pagingItems.apply {
                // your existing load state UI
                when {
                    loadState.refresh is LoadState.Loading -> {
                        item { PageLoader(modifier = Modifier.fillParentMaxSize()) }
                    }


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
                                    "No payments available",
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Amount section - collapsible
        val expandedHeight = 70.dp
        val collapsedHeight = 0.dp

        val targetHeight by animateDpAsState(

            if (isCollapsed) collapsedHeight else expandedHeight,
            label = "headerSnap"
        )

        /*val animatedHeight by animateDpAsState(
            targetValue = targetHeight,
            label = "amountCollapse"
        )*/

        Column(
            Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.background
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(targetHeight)
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (targetHeight > 20.dp) {
                    Text(
                        text = "Total Amount",
                        style = TdResTextStyles.h6,
                        color = MaterialTheme.colorScheme.onSurface.copy(0.7f)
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
                            text = "${uiState.totalTransactionAmount ?: 0}",
                            style = TdResTextStyles.h3SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                }
            }

            // Search bar - fixed below amount section
            Box(
                modifier = Modifier
                    .fillMaxWidth() // same as expandedHeight of amount section

            ) {
                Row(
                    modifier = Modifier
                        .padding(horizontal = 20.dp, vertical = 8.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8)
                ) {
                    PaymentFilterWidget(
                        modifier = Modifier.weight(1f),
                        filters = uiState.filters,
                        onFiltersChanged = {
                            onFiltersChanged.invoke(it)
                        },


                        )
                    /*SearchInputWidget(Modifier.weight(1f),
                            onQueryChange = onSearch,
                        query = uiState.searchQuery)*/
                }
            }
        }


    }
}


@Composable
fun PaymentsScreenOld(
    uiState: PaymentsUiState,
    paddingValues: PaddingValues = PaddingValues(0.dp),
    pagingStateFlow: MutableStateFlow<PagingData<PaymentRM>> = MutableStateFlow(value = PagingData.empty()),
    onSearch: (String) -> Unit = {},
    onAdd: () -> Unit = {},

    ) {
    val pagingItems: LazyPagingItems<PaymentRM> = pagingStateFlow.collectAsLazyPagingItems()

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
            SearchInputWidget(Modifier.weight(1f))
        }
        Spacer(Modifier.height(8.dp))
        LazyColumn(

            modifier = Modifier
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),

            state = lazyListState
        ) {
            items(pagingItems.itemCount) { index ->
                pagingItems[index]?.let { entity ->
                    PaymentItemCard(payment = entity)
                }
            }
            pagingItems.apply {
                when {
                    loadState.refresh is LoadState.Loading -> {
                        item { PageLoader(modifier = Modifier.fillParentMaxSize()) }
                    }

                    /*loadState.refresh is LoadState.Error -> {
                        val error = pagingItems.loadState.refresh as LoadState.Error
                        *//*item {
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
                }
            }
        }

    }
}

@Preview(
//    widthDp = 1000
)
@Composable
fun PaymentsScreenPreview() {
//    var profileEditFormState = remember {
//        mutableStateOf(ProfileEditFormState())
//    }
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        PaymentsScreen(uiState = PaymentsUiState())


    }
}