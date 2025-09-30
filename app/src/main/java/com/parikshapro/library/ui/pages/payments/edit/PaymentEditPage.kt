package com.parikshapro.library.ui.pages.payments.edit

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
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
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.data.dummy.DummyDataPayment
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.pages.dashboard.args.DashboardArgsResultWatcher
import com.parikshapro.library.ui.pages.payments.edit.forms.PaymentFormState
import com.parikshapro.library.ui.pages.payments.edit.forms.PaymentFormWidget
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.sections.office.selector.OfficeSelectorModal
import com.parikshapro.library.ui.sections.payments.parts.StudentLastPaymentCard
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.line.DottedLine
import de.palm.composestateevents.EventEffect
import timber.log.Timber


/**
 * Created by Niraj on 28-07-2025
 */
@Composable
fun PaymentEditPage(

    entry: NavBackStackEntry,
    viewModel: PaymentEditViewModel = hiltViewModel(),
    id: String? = null,
    studentId: String? = null


) {

    val snackbarHostState = remember { SnackbarHostState() }


    /*LaunchedEffect(Unit) {
        viewModel.loadStates()
    }*/
    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    PaymentsArgsResultWatcher(entry) {
        viewModel.loadStates(true)
    }

    BackHandler(enabled = true) {
        Timber.d("haha here")
//        viewModel.onPopBackStack(
//            LocalNavigationState.rootNavigation.getNavController
//                .previousBackStackEntry
//        )


        viewModel.navigateBack()
    }

    if (viewModel.uiState.isOfficeSelectorOpen) {
        val office = viewModel.paymentFormState.value.office
        OfficeSelectorModal(
            selectedOffice = office,
            isGlobal = false,
            dismissTouchOutside = {
                viewModel.closeOfficeSelector()
            },
            onDone = {
                viewModel.closeOfficeSelector()
                viewModel.formSetCurrentOffice(it)
//                viewModel.paymentFormState.value.se(it)
            }
        )

    }

    Box {
        PaymentEditScreen(
            uiState = viewModel.uiState,
            snackbarHostState,
            viewModel.paymentFormState,
            navigateBack = {
                viewModel.navigateBack()
            },

            onPaymentTypeChanged = {
                viewModel.onPaymentTypeChanged(it)
            },
            onPaymentModeChanged = {
                viewModel.onPaymentModeChanged(it)

            },
            onClickOpenOffice = {
              viewModel.openOfficeSelector()
            },
            onSubmit = {
                viewModel.bFormSubmit()
            },
            onCancel = {
                viewModel.navigateBack()
            },
            onClickPaymentHistoryAll = {
                viewModel.navigateToPaymentHistory()
            },
            onSeatAllocation = {
                viewModel.navigateToSeatAllocation()
            },
            onLockerAllocation = {
                viewModel.navigateToLockerAllocation()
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
fun PaymentEditScreen(
    uiState: PaymentEditUiState,
    snackbarHostState: SnackbarHostState,
    paymentFormState: MutableState<PaymentFormState>,

//    onEdit: (Shift) -> Unit,
    navigateBack: () -> Unit = {},

    onSeatAllocation: () ->  Unit = {},
    onLockerAllocation: () ->  Unit = {},
    onPaymentTypeChanged: (paymentType: String) -> Unit = {},
    onPaymentModeChanged: (paymentMode: String) -> Unit = {},
    onClickOpenOffice:() -> Unit = {},
    onCancel: () -> Unit = {},
    onSubmit: () -> Unit = {},
    onClickPaymentHistoryAll: () ->  Unit = {}
) {
    val lazyListState = rememberLazyListState()
    Scaffold(

        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },

        topBar = {
            TopAppBar(
                title = { Text("Add Payment") },
                navigationIcon = {
                    IconButton(onClick = { navigateBack() }) {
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

//            item {
//                Spacer(Modifier.height(8.dp))
//            }

            item {
                StudentLastPaymentCard(
                    modifier = Modifier.padding(20.dp),
                    paymentType = paymentFormState.value.paymentType,
                    initialPayment = uiState.payment,
                    studentId = uiState.studentId,
                    onClickPaymentHistoryAll = {
                        onClickPaymentHistoryAll()
                    }
                )
            }

            item {


                DottedLine(
                    Modifier
                        .fillMaxWidth()

                        .padding(horizontal = TdResDimens.dp20)
                )
            }

//            if(uiState.student!=null) {
//                item {
//
//
//
//                }
//            }

//            OfficeSelector(
//                modifier = Modifier
//                    .padding(horizontal = 20.dp)
//            )
            item {
                PaymentFormWidget(
                    formState = paymentFormState,
                    student = uiState.student,
                    onPaymentTypeChanged = onPaymentTypeChanged,
                    onPaymentModeChanged = onPaymentModeChanged,
                    onLockerAllocation = onLockerAllocation,
                    onClickOpenOffice = onClickOpenOffice,
                    onSeatAllocation = onSeatAllocation,
                    onSubmit = onSubmit,
                    onCancel = onCancel
                )


            }


            item {
                Spacer(Modifier.height(8.dp))
            }

        }
    }
}


@Preview(
    heightDp = 1300
)
@Composable
fun PaymentEditScreenPreview() {


    var formState = remember {
        mutableStateOf(DummyDataPayment.FORM_EDIT)
    }
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        PaymentEditScreen(
            uiState = PaymentEditUiState(
                student = DummyDataStudent.STUDENT
            ),
            snackbarHostState = snackbarHostState,
            formState
        )
    }
}