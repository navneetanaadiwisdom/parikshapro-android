package com.parikshapro.library.ui.sections.payments.receipts.details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.parikshapro.library.types.allocations.PaymentHistoryRM

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.widgets.line.DottedLine
import java.text.NumberFormat
import java.util.Locale

/**
 * Created by Niraj on 14-09-2025
 */
@Composable
fun PaymentReceiptSection(
    payment: PaymentHistoryRM,
    customerName: String = "Js Hdhh",
    modifier: Modifier = Modifier
) {
    val amountText = remember(payment.transactionAmount) {
        NumberFormat.getCurrencyInstance(Locale("en", "IN"))
            .format(payment.transactionAmount)
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(18.dp),
        color = Color(0xFFF8F8FB)
    ) {

        Box(modifier = Modifier.fillMaxWidth()) {
            // Watermark (faded large letter/logo)
            Text(
                text = "P",
                fontSize = 120.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF6A39E6),
                modifier = Modifier
                    .align(Alignment.Center)
                    .alpha(0.06f),
                textAlign = TextAlign.Center
            )

            Column(modifier = Modifier.padding(28.dp)) {
                // Header - logo + title centered
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Replace with your logo resource
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFF6A39E6)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "P",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 36.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(text = customerName, fontSize = 20.sp, fontWeight = FontWeight.Bold)

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "Payment Receipt #", color = Color.Gray, fontSize = 13.sp)
                }

                Spacer(modifier = Modifier.height(18.dp))

                // dashed divider
                DottedLine(
                    Modifier
                        .fillMaxWidth()

                        .padding(vertical = TdResDimens.dp6),
                    dash = 8f,
                    lineColor = MaterialTheme.colorScheme.onSurface.copy(0.4f)
                )

                Spacer(modifier = Modifier.height(18.dp))

                // Details two-column
                Row(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.weight(1f)) {
                        ReceiptRow(label = "Name", value = "Xgcfhb")
                        ReceiptRow(label = "Email-ID", value = "bsnn@hdk.ci")
                        ReceiptRow(label = "Contact No", value = "8292353893")
                        ReceiptRow(label = "Office", value = "dsds")
                        ReceiptRow(label = "Shift", value = payment.shiftId ?: "-")
                        ReceiptRow(label = "Seat No", value = payment.seatNumber?.toString() ?: "-")
                        ReceiptRow(label = "Valid From", value = payment.validFrom ?: "-")
                        ReceiptRow(label = "Valid To", value = payment.validTo ?: "-")
                        ReceiptRow(label = "Payment Mode", value = payment.paymentMode)
                        ReceiptRow(label = "Payment Id", value = payment.transactionId)
                        ReceiptRow(label = "Payment Date", value = payment.paymentDate)
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    // right side summary column (can be smaller)
                    Column(
                        modifier = Modifier
                            .width(120.dp)
                            .align(Alignment.Top)
                    ) {
                        // optionally add small items or QR etc
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))
                DottedLine(
                    Modifier
                        .fillMaxWidth()

                        .padding(vertical = TdResDimens.dp6),
                    dash = 8f,
                    lineColor = MaterialTheme.colorScheme.onSurface.copy(0.4f)
                )

                Spacer(modifier = Modifier.height(18.dp))

                // Paid amount box
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFF2F6F4))
                            .padding(14.dp)
                    ) {
                        Text(
                            text = "Paid Amount",
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF333333)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        text = amountText.replace("₹", "RS. "), // small formatting tweak
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B8F3E),
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // note footer
                Text(
                    text = "This is computer generated invoice hence signature is not required.",
                    color = Color(0xFFD33B3B),
                    fontSize = 12.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))
            }

        }
    }

}


@Composable
private fun ReceiptRow(label: String, value: String, modifier: Modifier = Modifier) {
    Row(modifier = modifier.padding(vertical = 6.dp)) {
        Text(
            text = label,
            fontSize = 12.sp,
            color = Color(0xFF666666),
            modifier = Modifier.width(110.dp),
            fontWeight = FontWeight.Medium
        )
        Text(
            text = value,
            fontSize = 13.sp,
            color = Color(0xFF222222),
            modifier = Modifier.weight(1f)
        )
    }
}


@Preview(showBackground = true, widthDp = 800, heightDp = 1100)
@Composable
fun PaymentReceiptPreview() {
    val sample = PaymentHistoryRM(
        id = 1,
        officeId = 10,
        shiftId = "dsdse, tyte",
        seatNumber = 1,
        lockerNumber = null,
        studentId = 100,
        paymentId = 200,
        allocationDate = "2025-08-01",
        transactionId = "pp_cash_b7dac487-ad53-4195-b87a-d33768e0d3fa",
        transactionAmount = 800.0,
        paymentMode = "CASH",
        paymentDate = "Aug 25, 2025",
        validTo = "Aug 26, 2025",
        validFrom = "Aug 3, 2025",
        createdDate = null,
        updatedDate = null,
        paymentType = "ONE_TIME"
    )

    MaterialTheme {
        PaymentReceiptSection(payment = sample)
    }
}