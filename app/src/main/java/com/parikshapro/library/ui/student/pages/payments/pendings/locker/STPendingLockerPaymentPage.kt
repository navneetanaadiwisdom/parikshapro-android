package com.parikshapro.library.ui.student.pages.payments.pendings.locker

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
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
import com.parikshapro.library.data.dummy.branch.student.STDummyDataPayment
import com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.payments.parts.STStudentPendingPaymentItemCard
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 09-09-2026
 */

@Composable
fun STPendingLockerPaymentPage(
    viewModel: STPendingLockerPaymentViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    STPendingLockerPaymentScreen(
        uiState = uiState,
        onClose = viewModel::navigateBack,
        onPaymentClick = viewModel::onPaymentClick,
        snackbarHostState = snackbarHostState
    )
}

@Composable
fun STPendingLockerPaymentScreen(
    uiState: STPendingLockerPaymentUiState,
    onClose: () -> Unit = {},
    onPaymentClick: (STStudentPendingPaymentRM) -> Unit = {},
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() }
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = TdResDimens.dp24)
        ) {
            Spacer(modifier = Modifier.height(TdResDimens.dp24))

            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Pending Locker Payment",
                    style = TdResTextStyles.h4SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                IconButton(
                    onClick = onClose,
                    modifier = Modifier
                        .size(TdResDimens.dp36)
                        .background(
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                            shape = CircleShape
                        ),
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color.Transparent
                    )
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_if_cancel),
                        contentDescription = "Close",
                        modifier = Modifier.size(TdResDimens.dp20),
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp32))

            if (uiState.isInProgress) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = TdResColors.ParikshaProPurple)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(TdResDimens.dp16)
                ) {
                    items(uiState.pendingPayments) { payment ->
                        STStudentPendingPaymentItemCard(
                            payment = payment,
                            onClick = { onPaymentClick(payment) }
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun STPendingLockerPaymentPagePreview() {
    ParikshaProLibraryTheme {
        STPendingLockerPaymentScreen(
            uiState = STPendingLockerPaymentUiState(
                pendingPayments = STDummyDataPayment.PENDING_LOCKER_PAYMENTS_LIST
            )
        )
    }
}
