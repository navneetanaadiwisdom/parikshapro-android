package com.parikshapro.library.ui.student.pages.dashboard.payments

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.collectAsLazyPagingItems
import com.parikshapro.library.types.branch.student.STPaymentRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.pager.LoadingNextPageItem
import com.parikshapro.library.ui.sections.pager.PageLoader
import com.parikshapro.library.ui.sections.payments.parts.STPaymentItemCard
import com.parikshapro.library.ui.student.pages.dashboard.payments.parts.STPaymentFilterWidget
import com.parikshapro.library.ui.student.pages.dashboard.payments.parts.STPaymentFilters
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.utilities.scroll.rememberCollapsibleHeaderState
import de.palm.composestateevents.EventEffect
import kotlinx.coroutines.flow.MutableStateFlow

/**
 * Created by Niraj Agent on 12-09-2026
 */
@Composable
fun STPaymentsPage(
    viewModel: STPaymentsViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    STPaymentsScreen(
        uiState = uiState,
        pagingDataState = viewModel.pagingDataState,
        onSearch = viewModel::onSearchQueryChanged,
        onFiltersChanged = viewModel::onFiltersChanged,
        onPaymentClick = viewModel::onPaymentClick,
        snackbarHostState = snackbarHostState
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun STPaymentsScreen(
    uiState: StudentPaymentsUiState,
    pagingDataState: MutableStateFlow<PagingData<STPaymentRM>> = remember { MutableStateFlow(PagingData.empty()) },
    onSearch: (String) -> Unit = {},
    onFiltersChanged: (STPaymentFilters) -> Unit = {},
    onPaymentClick: (STPaymentRM) -> Unit = {},
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() }
) {
    val pagingItems = pagingDataState.collectAsLazyPagingItems()
    val lazyListState = rememberLazyListState()
    val isScrolled by remember {
        derivedStateOf {
            (lazyListState.firstVisibleItemIndex > 0) || (lazyListState.firstVisibleItemScrollOffset > 0)
        }
    }

    val density = LocalDensity.current
    val estimatedItemHeightPx = with(density) { 100.dp.toPx() }
    val snapThresholdPx = with(density) { 100.dp.toPx() }

    val isCollapsed by rememberCollapsibleHeaderState(
        lazyListState = lazyListState,
        snapThresholdPx = snapThresholdPx,
        estimatedItemHeightPx = estimatedItemHeightPx
    )

    val expandedAmountHeight = 80.dp
    val collapsedAmountHeight = 0.dp
    val searchBarAreaHeight = 72.dp

    val amountHeight by animateDpAsState(
        targetValue = if (isCollapsed) collapsedAmountHeight else expandedAmountHeight,
        label = "amountCollapse"
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            val backgroundColor by animateColorAsState(
                targetValue = if (isScrolled) MaterialTheme.colorScheme.surface else Color.Transparent,
                label = "topBarBackground"
            )

            TopAppBar(
                title = {
                    Text(
                        text = "Payments",
                        style = TdResTextStyles.h3SemiBold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = backgroundColor,
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                    actionIconContentColor = MaterialTheme.colorScheme.onSurface
                ),
//                windowInsets = WindowInsets(0)
            )
        }
    ) { scaffoldPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(scaffoldPadding)
        ) {
            LazyColumn(
                state = lazyListState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = TdResDimens.dp24,
                    end = TdResDimens.dp24,
                    top = expandedAmountHeight + searchBarAreaHeight + 16.dp,
                    bottom = 24.dp
                ),
                verticalArrangement = Arrangement.spacedBy(TdResDimens.dp16)
            ) {
                items(pagingItems.itemCount) { index ->
                    pagingItems[index]?.let { payment ->
                        STPaymentItemCard(
                            payment = payment,
                            onClick = { onPaymentClick(payment) }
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
                                Box(
                                    modifier = Modifier
                                        .fillParentMaxSize()
                                        .padding(horizontal = TdResDimens.dp24),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "No payments found",
                                        style = TdResTextStyles.p1,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Fixed/Collapsible Header Overlay
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
            ) {
                // Collapsible Amount
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(amountHeight)
                        .padding(horizontal = TdResDimens.dp24),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    if (amountHeight > 20.dp) {
                        Text(
                            text = "Total Amount",
                            style = TdResTextStyles.caption,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "₹",
                                style = TdResTextStyles.h2SemiBold.copy(fontSize = 24.sp),
                                modifier = Modifier.padding(top = 4.dp),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${uiState.totalAmount.toInt()}",
                                style = TdResTextStyles.h1SemiBold.copy(fontSize = 48.sp),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                // Fixed Search Bar Area
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(searchBarAreaHeight)
                        .padding(horizontal = TdResDimens.dp24, vertical = 8.dp)
                ) {
                    STPaymentFilterWidget(
                        modifier = Modifier.fillMaxWidth(),
                        filters = uiState.filters,
                        searchQuery = uiState.searchQuery,
                        onSearch = onSearch,
                        onFiltersChanged = onFiltersChanged
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun STPaymentsPreview() {
    ParikshaProLibraryTheme {
        STPaymentsScreen(
            uiState = StudentPaymentsUiState(
                totalAmount = 10500.0
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun STPaymentsEmptyPreview() {
    ParikshaProLibraryTheme {
        STPaymentsScreen(
            uiState = StudentPaymentsUiState(
                totalAmount = 0.0
            ),
            pagingDataState = remember { MutableStateFlow(PagingData.empty()) }
        )
    }
}

