package com.parikshapro.library.ui.pages.payments.pendings.monthly

import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalActivity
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
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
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
import com.parikshapro.library.types.dashboard.StudentPendingPaymentRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.pages.payments.create.PaymentCreateResultArg
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.sections.office.selector.OfficeSelectorModal
import com.parikshapro.library.ui.sections.pager.LoadingNextPageItem
import com.parikshapro.library.ui.sections.pager.PageLoader
import com.parikshapro.library.ui.sections.payments.parts.StudentPendingPaymentItemCard
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.utilities.ShareUtilities
import com.parikshapro.library.ui.widgets.filters.FilterDateButtonWidget
import com.parikshapro.library.ui.widgets.filters.FiltersButtonWidget
import de.palm.composestateevents.EventEffect
import kotlinx.coroutines.flow.MutableStateFlow
import timber.log.Timber
import java.util.Date


/**
 * Created by Niraj on 25-08-2025
 */
@Composable
fun StudentsPendingPaymentsPage(

    entry: NavBackStackEntry,
    viewModel: StudentsPendingPaymentsViewModel = hiltViewModel()) {
    val snackbarHostState = remember { SnackbarHostState() }

    val context = LocalContext.current

    val activity = (LocalActivity.current)
    val coroutineScope = rememberCoroutineScope()

    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }


    val result =
        entry.savedStateHandle.getLiveData<PaymentCreateResultArg>(PaymentCreateResultArg.RESULT_KEY)
    DisposableEffect(result) { // <- Tied to LiveData itself
        Timber.d("ShiftsPage rememberNavigationResult 1: ")
        val observer = Observer<PaymentCreateResultArg?> { resultArgs ->
            if (resultArgs != null) {
                Timber.d("Received shift: ${resultArgs.resultArg}")
                Timber.d("Received shift: $resultArgs")
                entry.savedStateHandle.remove<PaymentCreateResultArg>(
                    PaymentCreateResultArg.RESULT_KEY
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


//
    BackHandler(enabled = true) {
        Timber.d("haha here")

        viewModel.navigateBack()
    }

    StudentsPendingPaymentsScreen(
        uiState = viewModel.uiState,
        pagingStateFlow = viewModel.pagingDataState,
        navigateBack = {
            viewModel.navigateBack()
        },
        onFilterDueDate = {
            viewModel.onFilterDueDateChange(it)
        },
        onFilterOffice = {
            viewModel.onFilterOfficeChange(it)
        },
        onClickDetail = {
            viewModel.navigateToDetail(it)
        },
        onclickShare = {
            pendingPayment, student  ->
            val message =  viewModel.getShareableMessageForPending(pendingPayment, student)
            val phone = student.whatsAppContact.takeIf { !it.isNullOrBlank() }?:student.contact

            if(phone!=null) {
                ShareUtilities.shareMessageViaWhatsApp(
                    context, phoneNumber = phone, message ?: ""
                )
            }
        },

        onStudentPaymentClick = {
            viewModel.navigateToPaymentEdit(it.id)
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentsPendingPaymentsScreen(
    uiState: StudentsPendingPaymentsUiState,
    navigateBack: () -> Unit = {},
    pagingStateFlow: MutableStateFlow<PagingData<StudentPendingPaymentRM>> = MutableStateFlow(value = PagingData.empty()),
    onFilterDueDate: (Date) -> Unit = {},
    onFilterOffice: (OfficeRM?) -> Unit = {},
    onClickDetail: (StudentRM) -> Unit = {},
    onclickShare:((StudentPendingPaymentRM, StudentRM) -> Unit)? = null,

    onStudentPaymentClick: (StudentPendingPaymentRM) -> Unit = {},
//    onEdit: (Shift) -> Unit
) {
    val pagingItems: LazyPagingItems<StudentPendingPaymentRM> =
        pagingStateFlow.collectAsLazyPagingItems()

    var showOfficeSelectorModal by remember { mutableStateOf(false) }

    if (showOfficeSelectorModal) {
        OfficeSelectorModal(
            isGlobal = false,
            selectedOffice = uiState.selectedOffice,
            dismissTouchOutside = {
                showOfficeSelectorModal = false
            },

            onDone = {
                onFilterOffice(it)
                showOfficeSelectorModal = false
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pending Payments") },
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
                FiltersButtonWidget(
                    modifier = Modifier.weight(1f),
                    selectedLabel = uiState.selectedOffice?.name,
                    defaultLabel = "Select Office",
                    isDropdownAction = true,
                    isClearable = true,
                    onClickRemove = {
                        onFilterOffice(null)
                    },
                    color = MaterialTheme.colorScheme.primary,
                    onClick = {
                        showOfficeSelectorModal = true
                    }
                )
                FilterDateButtonWidget(
                    modifier = Modifier.weight(1f),
                    date = uiState.dueDate,


                    ) {
                    onFilterDueDate.invoke(it)
                }/*(Modifier.weight(1f))*/
            }
            Spacer(Modifier.height(8.dp))
            LazyColumn(
                modifier = Modifier
                    .padding(horizontal = 20.dp)

            ) {
                items(pagingItems.itemCount) { index ->
                    pagingItems[index]?.let { entity ->

                        StudentPendingPaymentItemCard(
                            Modifier.fillMaxWidth(),
                            entity.id, entity = entity,
                            onClickDetail = onClickDetail,
                            onclickShare = onclickShare,
                            onPaymentClick = {

                                onStudentPaymentClick(entity)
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
                                        "No pending payments so far",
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
fun StudentsPendingPaymentsScreenPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        StudentsPendingPaymentsScreen(uiState = StudentsPendingPaymentsUiState())
    }
}