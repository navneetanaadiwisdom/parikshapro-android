package com.parikshapro.library.ui.student.pages.payments.pendings.payout.parts

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField

/**
 * Created by Niraj Agent on 09-09-2026
 */
@Composable
fun STPendingPaymentPayoutAmountSection(
    amount: String,
    onAmountChange: (String) -> Unit,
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
        TdOutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            label = "Amount",
            value = amount,
            onValueChange = onAmountChange,
            prefix = {
                Text(
                    text = "₹",
                    style = TdResTextStyles.h4SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        )
    }
}

@Preview(showBackground = true)
@Composable
fun STPendingPaymentPayoutAmountSectionPreview() {
    ParikshaProLibraryTheme {
        STPendingPaymentPayoutAmountSection(
            amount = "1500",
            onAmountChange = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}
