package com.parikshapro.library.ui.pages.payments.receipt

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataPayment
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.data.dummy.DummyDataTenant
import com.parikshapro.library.types.allocations.PaymentHistoryRM
import com.parikshapro.library.ui.pages.payments.edit.PaymentEditUiState
import com.parikshapro.library.ui.sections.payments.receipts.details.PaymentReceiptSection
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.utilities.pdf.createPdfFromComposable
import de.palm.composestateevents.EventEffect
import timber.log.Timber
import java.io.File


/**
 * Created by Niraj on 14-09-2025
 */
@Composable
fun PaymentReceiptPage(
    entry: NavBackStackEntry,
    viewModel: PaymentReceiptViewModel = hiltViewModel(),
) {

    val snackbarHostState = remember { SnackbarHostState() }

    val context = LocalContext.current


    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    BackHandler(enabled = true) {
        Timber.d("haha here")
//        viewModel.onPopBackStack(
//            LocalNavigationState.rootNavigation.getNavController
//                .previousBackStackEntry
//        )


        viewModel.navigateBack()
    }

    Box {
        PaymentReceiptScreen(
            uiState = viewModel.uiState,
            snackbarHostState,
            navigateBack = {
                viewModel.navigateBack()
            },
            onClickDownload = {

                val payment = viewModel.uiState.payment
                val tenant = viewModel.uiState.tenant

                val student = viewModel.uiState.student
                if (payment == null || tenant == null || student==null) {
                    return@PaymentReceiptScreen
                }
                val file = File(context.getExternalFilesDir(null), "${payment.studentId}.pdf")

                createPdfFromComposable(
                    context,
                    {
                        // your Composable content here
                        Surface(
                            modifier = Modifier.width(800.dp)
                                .fillMaxWidth()
                                .padding(18.dp),
                            color = MaterialTheme.colorScheme.surface
                        ) {
                            Column {
                                PaymentReceiptSection(
                                    modifier = Modifier.fillMaxWidth(),
                                    payment = payment,
                                    tenant = tenant,
                                    office = viewModel.uiState.office,
                                    student = student

                                )
                            }
                        }
                    },
                    file
                )
            }

            /*onPaymentTypeChanged = {
                viewModel.onPaymentTypeChanged(it)
            },
            onPaymentModeChanged = {
                viewModel.onPaymentModeChanged(it)

            },
            onSubmit = {
                viewModel.bFormSubmit()
            },
            onCancel = {
                viewModel.navigateBack()
            }*/
        )

        if (viewModel.uiState.isLoading) {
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
fun PaymentReceiptScreen(
    uiState: PaymentReceiptUiState,
    snackbarHostState: SnackbarHostState,

    navigateBack: () -> Unit = {},
    onClickDownload: () -> Unit = {}
) {

    Scaffold(

        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },

        topBar = {
            TopAppBar(
                title = { Text("") },
                navigationIcon = {
                    IconButton(onClick = { navigateBack() }) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                    }
                },
                actions = {
                    IconButton(
                        modifier = Modifier
                            .padding(end = 20.dp)
                            .size(32.dp) // adjust size as needed
                            .clip(
                                RoundedCornerShape(
                                    8.dp
                                )
                            )
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f))
                            .padding(all = 0.dp),

                        onClick = {


//                            onEdit?.invoke()
                        },


                        ) {
                        Icon(
                            painterResource(id = R.drawable.ic_round_download_24),

                            modifier = Modifier.size(20.dp),
                            contentDescription = null, tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )
        },
//        floatingActionButton = {
//            FloatingActionButton(onClick = onAdd) {
//                Icon(Icons.Default.Add, contentDescription = null)
//            }
//        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
        ) {

            if (uiState.payment != null && uiState.tenant != null && uiState.student != null) {

                PaymentReceiptSection(
                    modifier = Modifier.fillMaxWidth(),
                    payment = uiState.payment,
                    tenant = uiState.tenant,
                    office = uiState.office,
                    student = uiState.student

                )
            }

        }
    }

}


@Preview()
@Composable
fun PaymentReceiptPreview() {

    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme {
        PaymentReceiptScreen(
            uiState = PaymentReceiptUiState(
                payment = DummyDataPayment.PAYMENT_HISTORY,
                tenant = DummyDataTenant.TENANT,
                student = DummyDataStudent.STUDENT,
                office = DummyDataOffice.OFFICE
            ),
            snackbarHostState = snackbarHostState,
        )
    }
}

