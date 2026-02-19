package com.parikshapro.library.ui.pages.subscriptions.packages.parts

import android.text.Layout
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataSubscriptions
import com.parikshapro.library.types.subscription_pay.SubscriptionPayPaymentRM
import com.parikshapro.library.types.subscriptions.ClientPaymentRM
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 10-12-2025
 */
@Composable
fun SubscriptionCompletionModalV2(
    modifier: Modifier = Modifier,
//    clientPayment: ClientPaymentRM?,
    subscriptionPayPayment: SubscriptionPayPaymentRM?,
    onGoHome: () -> Unit = {},
    onDismiss: () -> Unit = onGoHome,
) {

    if (subscriptionPayPayment == null) return

    val isSuccess = subscriptionPayPayment.state.equals(
        DataConstants.SubscriptionPay.STATE_COMPLETED,
        ignoreCase = true
    )

    val containerColor = if (isSuccess) Color(0xFFE8F7EA) else Color(0xFFFFE5E7)
    val borderColor = if (isSuccess) Color(0xFF1B873F) else Color(0xFFD32F2F)
    val iconColor = borderColor

    Dialog(onDismissRequest = onDismiss) {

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
                        .clip(RoundedCornerShape(16.dp))
                        .border(1.dp, borderColor, RoundedCornerShape(24.dp))
                        .padding(horizontal = 20.dp, vertical = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    // Icon
                    Text(
                        text = if (isSuccess) "✔" else "✕",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = iconColor
                    )

                    Spacer(Modifier.height(12.dp))

                    // Title
                    Text(
                        text = if (isSuccess) "Payment Successful!" else "Payment Failed",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center
                    )

                    if (!isSuccess) {
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "Unfortunately, your payment could not be processed.",
                            style = MaterialTheme.typography.bodySmall,
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(Modifier.height(16.dp))

                    // Details
                    Column(
                        horizontalAlignment = Alignment.Start,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {


                        SummaryRow(
                            "Amount: ",
                            "₹ ${subscriptionPayPayment.amount / 100}"
                        )

                        SummaryColumn(
                            "Order ID: ",
                            subscriptionPayPayment.orderId
                        )
                        SummaryRow(
                            "Payment Mode: ",
                            subscriptionPayPayment.getPaymentMethod()?:""
                        )

                        SummaryColumn(
                            "Transaction ID: ",
                            subscriptionPayPayment.getTransactionId()?:""
                        )

                    }

                    Spacer(Modifier.height(20.dp))

                    // Button
                    Button(
                        onClick = onGoHome,
                        shape = RoundedCornerShape(999.dp)
                    ) {
                        Text("Go to Home",
                            style = TdResTextStyles.buttonSmall,
                            color = Color.White.copy(alpha = 0.87f),)
                    }
                }

        }
    }
}

@Composable
private fun SummaryColumn(label: String, value: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalAlignment =  Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = label,
            style = TdResTextStyles.h6,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.75f),
        )


        Text(
            modifier = Modifier.align(Alignment.End),
            text = value,
            style = TdResTextStyles.h6Medium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.End
        )
    }
}
@Composable
private fun SummaryRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment =  Alignment.CenterVertically,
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
        )
    }
}


@Preview()
@Composable
fun SubscriptionCompletionModalV2Preview() {
    var show by remember { mutableStateOf(true) }
    if (show) {

        ParikshaProLibraryTheme(
            darkTheme = true,

            dynamicColor = false,
        ) {
            SubscriptionCompletionModalV2(
                subscriptionPayPayment  = DummyDataSubscriptions.subscriptionPaymentCompleted,
            )
        }
    }
}