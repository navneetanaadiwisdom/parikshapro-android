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
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.pages.payments.edit.forms.PaymentEditFormState
import com.parikshapro.library.ui.pages.payments.edit.forms.PaymentEditFormWidget
import com.parikshapro.library.ui.pages.payments.edit.parts.PaymentEditOtpDialog
import com.parikshapro.library.ui.sections.office.selector.OfficeSelectorModal
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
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
        viewModel.navigateBack()
    }

    if (viewModel.uiState.isOfficeSelectorOpen) {
        val office = viewModel.paymentEditFormState.value.office
        OfficeSelectorModal(
            selectedOffice = office,
            isGlobal = false,
            dismissTouchOutside = {
                viewModel.closeOfficeSelector()
            },
            onDone = {
                viewModel.closeOfficeSelector()
                viewModel.formSetCurrentOffice(it)
            }
        )

    }

    PaymentEditOtpDialog(controller = viewModel.alertsController)

    Box {
        PaymentEditScreen(
            uiState = viewModel.uiState,
            snackbarHostState,
            viewModel.paymentEditFormState,
            isEditMode = viewModel.uiState.paymentId != null,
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
    paymentEditFormState: MutableState<PaymentEditFormState>,
    isEditMode: Boolean = false,
    navigateBack: () -> Unit = {},

    onSeatAllocation: () ->  Unit = {},
    onLockerAllocation: () ->  Unit = {},
    onPaymentTypeChanged: (paymentType: String) -> Unit = {},
    onPaymentModeChanged: (paymentMode: String) -> Unit = {},
    onClickOpenOffice:() -> Unit = {},
    onCancel: () -> Unit = {},
    onSubmit: () -> Unit = {}
) {
    val lazyListState = rememberLazyListState()
    Scaffold(

        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },

        topBar = {
            TopAppBar(
                title = { Text("Edit Payment") },
                navigationIcon = {
                    IconButton(onClick = { navigateBack() }) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                    }
                }
            )
        },
    ) {

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()

                .consumeWindowInsets(it)
            ,
            contentPadding = it,
            state = lazyListState
        ) {

            item {
                PaymentEditFormWidget(
                    formState = paymentEditFormState,
                    student = uiState.student,
                    isEditMode = isEditMode,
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


    val formState = remember {
        mutableStateOf(PaymentEditFormState())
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
