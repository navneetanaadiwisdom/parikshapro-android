package com.parikshapro.library.ui.student.pages.payments.pendings.payout.parts

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.student.pages.payments.pendings.payout.STPendingPaymentPayoutUiState
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.readableDate

/**
 * Created by Niraj Agent on 09-09-2026
 */
@Composable
fun STPendingPaymentPayoutAllocationCard(
    uiState: STPendingPaymentPayoutUiState,
    onToggleExpand: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val rotation by animateFloatAsState(targetValue = if (uiState.isExpanded) 180f else 0f)

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(TdResDimens.dp20),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.3f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f)),
    ) {
        Column {
            val isSeat = uiState.seatId != null ||
                uiState.pendingPayment?.seatAllocationId != null ||
                uiState.paymentRequest?.seatAllocationId != null
            val number = if (isSeat) {
                uiState.seatAllocation?.seatNumber
                    ?: uiState.pendingPayment?.seatNumber
                    ?: uiState.paymentRequest?.seatNumber
            } else {
                uiState.lockerAllocation?.lockerNumber
                    ?: uiState.pendingPayment?.lockerNumber
                    ?: uiState.paymentRequest?.lockerNumber
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onToggleExpand() }
                    .padding(TdResDimens.dp16),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = if (isSeat) R.drawable.ic_if_book_saved else R.drawable.ic_if_lock),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (uiState.isExpanded) (if (isSeat) "Seat" else "Locker")
                               else "${if (isSeat) "Seat" else "Locker"}:${number ?: "-"}  \u2022  Period",
                        style = TdResTextStyles.p2SemiBold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    modifier = Modifier.rotate(rotation),
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                )
            }

            AnimatedVisibility(visible = uiState.isExpanded) {
                Column(modifier = Modifier.padding(horizontal = TdResDimens.dp16, vertical = TdResDimens.dp8)) {
                    Text(
                        text = uiState.upiDetails?.organizationName
                            ?: uiState.pendingPayment?.officeName
                            ?: "",
                        style = TdResTextStyles.p1SemiBold,
                    )
                    // Seat/Locker Badge
                    Box(
                        modifier = Modifier
                            .padding(vertical = 8.dp)
                            .size(24.dp)
                            .background(
                                color = if (isSeat) TdResColors.ParikshaProPink else TdResColors.CameraBlue,
                                shape = CircleShape,
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = (number ?: "-").toString(),
                            style = TdResTextStyles.p3SemiBold,
                            color = Color.White,
                        )
                    }

                    // Shifts (Only for seats)
                    if (isSeat) {
                        val shiftNames = uiState.seatAllocation?.office?.shifts
                            ?.mapNotNull { it.shiftName?.takeIf { name -> name.isNotBlank() } }
                            ?.takeIf { it.isNotEmpty() }
                            ?: listOfNotNull(uiState.pendingPayment?.shiftName?.takeIf { it.isNotBlank() })
                        if (shiftNames.isNotEmpty()) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                shiftNames.forEach { shiftName ->
                                    Surface(
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                                        shape = RoundedCornerShape(4.dp),
                                    ) {
                                        Text(
                                            text = shiftName,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                            style = TdResTextStyles.caption,
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(painterResource(id = R.drawable.ic_if_calendar), null, modifier = Modifier.size(16.dp), tint = Color.Gray)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Previous Allocation Period", style = TdResTextStyles.caption, color = Color.Gray)
                    }

                    val validFrom = if (isSeat) {
                        uiState.seatAllocation?.validFrom
                            ?: uiState.pendingPayment?.validFrom
                    } else {
                        uiState.lockerAllocation?.validFrom
                            ?: uiState.pendingPayment?.validFrom
                    }
                    val validTo = if (isSeat) {
                        uiState.seatAllocation?.validTo
                            ?: uiState.pendingPayment?.validTo
                    } else {
                        uiState.lockerAllocation?.validTo
                            ?: uiState.pendingPayment?.validTo
                    }

                    val formattedFrom = validFrom.fromIsoToDateOrNull().readableDate()
                    val formattedTo = validTo.fromIsoToDateOrNull().readableDate()
                    val periodText = when {
                        formattedFrom != null && formattedTo != null -> "$formattedFrom - $formattedTo"
                        formattedFrom != null -> formattedFrom
                        formattedTo != null -> formattedTo
                        else -> "-"
                    }

                    Text(
                        text = periodText,
                        style = TdResTextStyles.p2SemiBold,
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(painterResource(id = R.drawable.ic_if_calendar), null, modifier = Modifier.size(16.dp), tint = Color.Gray)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Payment Period", style = TdResTextStyles.caption, color = Color.Gray)
                    }

                    val paymentFrom = uiState.paymentValidFrom.fromIsoToDateOrNull().readableDate()
                    val paymentTo = uiState.paymentValidTo.fromIsoToDateOrNull().readableDate()
                    val paymentPeriodText = when {
                        paymentFrom != null && paymentTo != null -> "$paymentFrom - $paymentTo"
                        paymentFrom != null -> paymentFrom
                        paymentTo != null -> paymentTo
                        else -> "-"
                    }
                    Text(
                        text = paymentPeriodText,
                        style = TdResTextStyles.p2SemiBold,
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Payment Type", style = TdResTextStyles.caption, color = Color.Gray)
                            val paymentType = (
                                uiState.paymentSetting?.paymentType
                                    ?: uiState.pendingPayment?.paymentType
                                    ?: uiState.paymentRequest?.paymentType
                                )?.replace("_", " ")
                            Text(text = paymentType ?: "-", style = TdResTextStyles.p2)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Due Date", style = TdResTextStyles.caption, color = Color.Gray)
                            Text(
                                text = formattedTo ?: "-",
                                style = TdResTextStyles.p2SemiBold,
                                color = TdResColors.ParikshaProPink,
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun STPendingPaymentPayoutAllocationCardPreview() {
    ParikshaProLibraryTheme {
        STPendingPaymentPayoutAllocationCard(
            uiState = STPendingPaymentPayoutUiState(
                seatId = 12,
                isExpanded = true,
            ),
            onToggleExpand = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}
