package com.parikshapro.library.ui.pages.subscriptions.packages.parts


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataSubscriptions
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.subscriptions.SubscriptionPackageRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.line.DottedLine
import kotlin.collections.fold

/**
 * Created by Niraj on 06-09-2025
 */

@Composable
fun SubscriptionDialog(
    modifier: Modifier = Modifier,
    onDismissRequest: () -> Unit,
    onPayClick: () -> Unit,
    subscriptionPackage: SubscriptionPackageRM? = null,
    offices: List<OfficeRM> = listOf()


) {
    // compute numeric amount (very simple parse, assumes format like "₹10/seat/year")
    /* val seatPrice = runCatching {
         seatCostText.filter { it.isDigit() }.toInt()
     }.getOrNull() ?: 0*/

    var seatMetric: String = "";
    var seatPrice: Double = subscriptionPackage?.price ?: 0.0;

//    seatCostText: String = "\u20B910/seat/year",
    var seatsCount: Int = offices.fold(0) { c, office -> c + (office.totalSeat ?: 0) };
    var primaryColor: Color =
        if (subscriptionPackage?.planType == DataConstants.SubscriptionPackage.PLAN_TYPE_MONTHLY) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary;

    val seatCostText = "\u20B9${seatPrice}${seatMetric}";

    val totalAmount = seatPrice * seatsCount



    Dialog(onDismissRequest = onDismissRequest) {
        Surface(
            modifier = modifier
                .widthIn(min = 320.dp, max = 560.dp)
                .wrapContentHeight(),
            tonalElevation = 8.dp,
            shadowElevation = 12.dp,
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .padding(18.dp)
                    .fillMaxWidth()
            ) {
                // Header row with title and close icon
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Subscription Payment",
                        color = MaterialTheme.colorScheme.onSurface, // purple-ish header
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center
                    )

                    IconButton(onClick = onDismissRequest, modifier = Modifier.size(36.dp)) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color(0xFF777777)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Payment summary box (soft blue background)
                val summaryShape = RoundedCornerShape(16.dp)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(summaryShape)
                        .background(MaterialTheme.colorScheme.tertiary.copy(alpha = 0.05f))
                        .padding(horizontal = 16.dp, vertical = 14.dp)
                ) {
                    Text(
                        text = "Payment Summary",
                        style = TdResTextStyles.h5SemiBold,
                        color = MaterialTheme.colorScheme.onSurface

                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Rows: label left, value right
                    SummaryRow(label = "Seat Cost", value = seatCostText)
                    SummaryRow(label = "Total No. of Seats", value = "$seatsCount seats")
                    SummaryRow(label = "Amount to Pay", value = "\u20B9$seatPrice X $seatsCount")

                    Spacer(modifier = Modifier.height(8.dp))


                    DottedLine(
                        Modifier
                            .fillMaxWidth()

                            .padding(vertical = TdResDimens.dp6),
                        dash = 8f,
                        lineColor = MaterialTheme.colorScheme.onSurface.copy(0.4f)
                    )


//                    Spacer(modifier = Modifier.height(10.dp))

                    // Total row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Total Amount",
                                style = TdResTextStyles.h5SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "\u20B9$totalAmount",
                                style = TdResTextStyles.h5Medium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = when (subscriptionPackage?.planType) {
                                    DataConstants.SubscriptionPackage.PLAN_TYPE_YEARLY -> "yearly"
                                    DataConstants.SubscriptionPackage.PLAN_TYPE_MONTHLY -> "monthly"
                                    else -> ""
                                },
                                style = TdResTextStyles.caption,
                                color = MaterialTheme.colorScheme.onSurface.copy(0.7f)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Pay button (full width)

                Button(
                    onClick = { onPayClick() },
                    colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .height(56.dp)
                        .fillMaxWidth()
                ) {
                    Text(text = "Go to Pay", color = Color.White, style = TdResTextStyles.button)
                }

                Spacer(modifier = Modifier.height(4.dp))
            }
        }
    }
}

@Composable
private fun SummaryRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = label,
            style = TdResTextStyles.h6,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.75f),
            modifier = Modifier.weight(1f)
        )
        Text(
            text = value,
            style = TdResTextStyles.h6Medium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.End
        )
    }
}

@Preview()
@Composable
fun SubscriptionDialogPreview() {
    var show by remember { mutableStateOf(true) }
    if (show) {

        ParikshaProLibraryTheme(
            darkTheme = true,

            dynamicColor = false,
        ) {
            SubscriptionDialog(
                onDismissRequest = { show = false },
                onPayClick = {
                    // preview: just close
                    show = false
                },
//                seatCostText = "",//"\u20B910/seat/year",
                subscriptionPackage = DummyDataSubscriptions.packages.last(),
                offices = listOf(DummyDataOffice.OFFICE)
            )
        }
    }
}