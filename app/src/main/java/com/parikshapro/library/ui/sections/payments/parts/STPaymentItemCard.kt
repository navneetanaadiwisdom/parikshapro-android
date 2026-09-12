package com.parikshapro.library.ui.sections.payments.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.parikshapro.library.R
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.types.branch.student.STPaymentRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

/**
 * Created by Niraj Agent on 12-09-2026
 */
@Composable
fun STPaymentItemCard(
    payment: STPaymentRM,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    val isSeat = payment.seatNumber != null
    val iconRes = if (isSeat) R.drawable.ic_if_book_saved else R.drawable.ic_if_lock
    val badgeColor = if (payment.paymentMode == DataConstants.Payment.MODE_UPI) TdResColors.ParikshaProGreen else TdResColors.ParikshaProYellow40

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(TdResDimens.dp24))
            .clickable { onClick() },
        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.03f),
        shape = RoundedCornerShape(TdResDimens.dp24),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
    ) {
        Row(
            modifier = Modifier.padding(TdResDimens.dp20),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }

            Spacer(modifier = Modifier.width(TdResDimens.dp16))

            // Details
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = payment.resourceLabel,
                    style = TdResTextStyles.p1SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "${payment.dateDisplay} • ${payment.libraryName ?: "Library"}",
                    style = TdResTextStyles.caption,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }

            // Amount and Mode
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = payment.amountFormatted,
                    style = TdResTextStyles.p1SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Surface(
                    color = badgeColor.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(TdResDimens.dp8)
                ) {
                    Text(
                        text = payment.paymentMode,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        style = TdResTextStyles.caption.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp
                        ),
                        color = badgeColor
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun STPaymentItemCardPreview() {
    ParikshaProLibraryTheme {
        STPaymentItemCard(
            payment = STPaymentRM(
                paymentId = 1,
                transactionId = "TXN123",
                transactionAmount = 1000.0,
                paymentMode = "CASH",
                paymentDate = "2026-09-12T00:00:00.000+0000",
                studentId = 1,
                officeId = 1,
                shiftId = "1",
                seatNumber = 12,
                lockerNumber = null,
                validFrom = null,
                validTo = null,
                updatedDate = "",
                createdDate = "",
                isActive = true,
                year = 2026,
                month = 9,
                totalTransactionAmount = 1000.0,
                paymentType = "MONTHLY_FEE",
                studentName = "John Doe",
                libraryName = "Gyan Library",
                tenantId = "demolib",
                autoDeallocation = false,
                screenshotPath = null
            )
        )
    }
}
