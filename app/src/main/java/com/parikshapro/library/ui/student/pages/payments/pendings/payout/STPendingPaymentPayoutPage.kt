package com.parikshapro.library.ui.student.pages.payments.pendings.payout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.student.pages.payments.pendings.payout.parts.STPendingPaymentPayoutAllocationCard
import com.parikshapro.library.ui.student.pages.payments.pendings.payout.parts.STPendingPaymentPayoutAmountSection
import com.parikshapro.library.ui.student.pages.payments.pendings.payout.parts.STPendingPaymentPayoutConfirmButton
import com.parikshapro.library.ui.student.pages.payments.pendings.payout.parts.STPendingPaymentPayoutLastPaymentCard
import com.parikshapro.library.ui.student.pages.payments.pendings.payout.parts.STPendingPaymentPayoutLibraryInfoCard
import com.parikshapro.library.ui.student.pages.payments.pendings.payout.parts.STPendingPaymentPayoutPaidOnCard
import com.parikshapro.library.ui.student.pages.payments.pendings.payout.parts.STPendingPaymentPayoutQrSection
import com.parikshapro.library.ui.student.pages.payments.pendings.payout.parts.STPendingPaymentPayoutScreenshotSection
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 09-09-2026
 */
@Composable
fun STPendingPaymentPayoutPage(
    viewModel: STPendingPaymentPayoutViewModel = hiltViewModel(),
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar,
    ) {
        snackbarHostState.showSnackbar(it)
    }

    EventEffect(
        event = uiState.eventSuccess,
        onConsumed = viewModel::onConsumedEventSuccess,
    ) {
        // Success handled by consumed callback in VM (navigates back)
    }

    STPendingPaymentPayoutScreen(
        uiState = uiState,
        onClose = viewModel::navigateBack,
        onToggleExpand = viewModel::onToggleExpand,
        onScreenshotUploaded = viewModel::onScreenshotUploaded,
        onConfirmPaid = viewModel::onConfirmPaid,
        snackbarHostState = snackbarHostState,
    )
}

@Composable
fun STPendingPaymentPayoutScreen(
    uiState: STPendingPaymentPayoutUiState,
    onClose: () -> Unit = {},
    onToggleExpand: () -> Unit = {},
    onScreenshotUploaded: (String) -> Unit = {},
    onConfirmPaid: () -> Unit = {},
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = TdResDimens.dp24, vertical = TdResDimens.dp16),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Pending Payment",
                    style = TdResTextStyles.h4SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                IconButton(
                    onClick = onClose,
                    modifier = Modifier
                        .size(TdResDimens.dp36)
                        .background(
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                            shape = CircleShape,
                        ),
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color.Transparent,
                    ),
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_if_cancel),
                        contentDescription = "Close",
                        modifier = Modifier.size(TdResDimens.dp20),
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    )
                }
            }
        },
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = TdResDimens.dp24),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp16),
        ) {
            // Library Info Card
            item {
                STPendingPaymentPayoutLibraryInfoCard(
                    organizationName = uiState.upiDetails?.organizationName ?: uiState.pendingPayment?.officeName,
                )
            }

            // Amount Section
            item {
                STPendingPaymentPayoutAmountSection(
                    amount = uiState.paymentSetting?.amount
                        ?: uiState.pendingPayment?.payableAmount
                        ?: uiState.pendingPayment?.amountDue
                        ?: uiState.paymentRequest?.transactionAmount,
                )
            }

            // QR Code Section
            item {
                STPendingPaymentPayoutQrSection(
                    qrCodePath = uiState.upiDetails?.qrCodePath ?: uiState.pendingPayment?.qrCodePath,
                    onOpenUpiApp = {
                        /* Open UPI App intent */
                    },
                )
            }

            // Allocation Details Expandable
            item {
                STPendingPaymentPayoutAllocationCard(
                    uiState = uiState,
                    onToggleExpand = onToggleExpand,
                )
            }

            // Last Payment Section
            item {
                STPendingPaymentPayoutLastPaymentCard(
                    lastPayment = uiState.pendingPayment?.lastPayment,
                )
            }

            // Paid On Section (when a payment request already exists)
            uiState.paymentRequest?.let { existingRequest ->
                item {
                    STPendingPaymentPayoutPaidOnCard(
                        paymentRequest = existingRequest,
                    )
                }
            }

            // Screenshot Upload
            item {
                STPendingPaymentPayoutScreenshotSection(
                    screenshotPath = uiState.localScreenshotUri ?: uiState.screenshotPath,
                    onScreenshotUploaded = onScreenshotUploaded,
                )
            }

            // Confirm Button
            item {
                STPendingPaymentPayoutConfirmButton(
                    isInProgress = uiState.isInProgress || uiState.isUploading,
                    isResend = uiState.paymentRequest != null || uiState.paymentRequestId != null,
                    onConfirmPaid = onConfirmPaid,
                )
                Spacer(modifier = Modifier.height(TdResDimens.dp24))
            }
        }
    }
}

@Preview(showBackground = true, heightDp = 1200)
@Composable
fun STPendingPaymentPayoutPagePreview() {
    ParikshaProLibraryTheme {
        STPendingPaymentPayoutScreen(
            uiState = STPendingPaymentPayoutUiState(
                seatId = 1,
                isExpanded = true,
            ),
        )
    }
}
