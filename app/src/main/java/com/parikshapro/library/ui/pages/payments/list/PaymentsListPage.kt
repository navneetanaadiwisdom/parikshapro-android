package com.parikshapro.library.ui.pages.payments.list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.ui.pages.payments.list.item.PaymentItemCard
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.sections.pager.ErrorMessage
import com.parikshapro.library.ui.sections.pager.LoadingNextPageItem
import com.parikshapro.library.ui.sections.pager.PageLoader
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.search.SearchInputWidget
import kotlinx.coroutines.flow.MutableStateFlow


/**
 * Created by Niraj on 14/07/2025
 */
@Deprecated("not used")
@Composable
fun PaymentsListPage(viewModel: PaymentsListViewModel = hiltViewModel()) {
    PaymentsListScreen(
        uiState = viewModel.uiState,
        pagingStateFlow = viewModel.pagingDataState,

        )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentsListScreen(
    uiState: PaymentsListUiState,
    pagingStateFlow: MutableStateFlow<PagingData<PaymentRM>> = MutableStateFlow(value = PagingData.empty()),

    navigateBack: () -> Unit = {},
    onSearch: (String) -> Unit = {},
    onAdd: () -> Unit = {},
//    onEdit: (Shift) -> Unit
) {
    val pagingItems: LazyPagingItems<PaymentRM> = pagingStateFlow.collectAsLazyPagingItems()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Payments") },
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


//            StudentSelector(
//                modifier = Modifier
//                    .padding(horizontal = 20.dp)
//            )

            Row(
                modifier = Modifier
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8)
            ) {
                SearchInputWidget(Modifier.weight(1f))
//                AddButtonWidget()
            }
            Spacer(Modifier.height(8.dp))
            LazyColumn(
                modifier = Modifier
                    .padding(horizontal = 20.dp)

            ) {
                items(pagingItems.itemCount) { index ->
                    pagingItems[index]?.let { entity ->
                        PaymentItemCard(
                            payment = entity,
                            onEdit = {
                                // viewModel.navigateToEdit(entity)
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

                        /*loadState.refresh is LoadState.Error -> {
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
fun PaymentsListScreenPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        PaymentsListScreen(uiState = PaymentsListUiState())
    }
}