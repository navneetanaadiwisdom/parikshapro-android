package com.parikshapro.library.ui.student.pages.payments.pendings.payout.parts

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.types.branch.student.STLastPaymentRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.readableDate

/**
 * Created by Niraj Agent on 09-09-2026
 */
@Composable
fun STPendingPaymentPayoutLastPaymentCard(
    lastPayment: STLastPaymentRM? = null,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(TdResDimens.dp20),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.3f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f)),
    ) {
        Row(
            modifier = Modifier.padding(TdResDimens.dp16),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_if_calendar),
                contentDescription = null,
                modifier = Modifier.size(TdResDimens.dp24),
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
            )
            Spacer(modifier = Modifier.width(TdResDimens.dp12))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = "Last Payment", style = TdResTextStyles.p2SemiBold)
                if (lastPayment != null) {
                    val amountText = lastPayment.transactionAmount?.let { "₹${it.toInt()}" }
                    val dateText = lastPayment.paymentDate.fromIsoToDateOrNull().readableDate()
                    val modeText = lastPayment.paymentMode?.takeIf { it.isNotBlank() }
                    val details = listOfNotNull(amountText, dateText, modeText).joinToString(" • ")
                    if (details.isNotBlank()) {
                        Text(
                            text = details,
                            style = TdResTextStyles.caption,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f),
                        )
                    }
                } else {
                    Text(
                        text = "No previous payment",
                        style = TdResTextStyles.caption,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun STPendingPaymentPayoutLastPaymentCardPreview() {
    ParikshaProLibraryTheme {
        STPendingPaymentPayoutLastPaymentCard(
            modifier = Modifier.padding(16.dp),
        )
    }
}
