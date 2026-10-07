package com.parikshapro.library.ui.student.pages.dashboard.home.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.payments.parts.STStudentPendingPaymentItemCard

/**
 * Created by Niraj Agent on 11-09-2026
 */
@Composable
fun STHomePendingSeatPaymentsSection(
    isInProgress: Boolean,
    pendingPayments: List<STStudentPendingPaymentRM>,
    onSeeAll: () -> Unit,
    onPaymentClick: (STStudentPendingPaymentRM) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp16)
    ) {
        STHomeSectionHeader(
            title = "Pending Seat Payments",
            icon = R.drawable.ic_if_book_saved,
            onSeeAll = onSeeAll
        )

        if (isInProgress && pendingPayments.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = TdResColors.ParikshaProPurple)
            }
        } else if (pendingPayments.isEmpty()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.03f),
                        shape = RoundedCornerShape(TdResDimens.dp20)
                    )
                    .padding(TdResDimens.dp16),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "No pending seat payments available",
                    style = TdResTextStyles.p2,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }
        } else {
            pendingPayments.take(2).forEach { payment ->
                STStudentPendingPaymentItemCard(
                    payment = payment,
                    onClick = { onPaymentClick(payment) }
                )
            }
        }
    }
}
