package com.parikshapro.library.ui.student.pages.payments.pendings.payout.parts

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

/**
 * Created by Niraj Agent on 09-09-2026
 */
@Composable
fun STPendingPaymentPayoutAmountSection(
    amount: Double?,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Total Amount Due",
            style = TdResTextStyles.caption,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "₹",
                style = TdResTextStyles.h2SemiBold.copy(fontSize = 24.sp),
                modifier = Modifier.padding(top = 4.dp),
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = (amount ?: 0.0).toInt().toString(),
                style = TdResTextStyles.h1SemiBold.copy(fontSize = 48.sp),
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun STPendingPaymentPayoutAmountSectionPreview() {
    ParikshaProLibraryTheme {
        STPendingPaymentPayoutAmountSection(
            amount = 1500.0,
            modifier = Modifier.padding(16.dp),
        )
    }
}
