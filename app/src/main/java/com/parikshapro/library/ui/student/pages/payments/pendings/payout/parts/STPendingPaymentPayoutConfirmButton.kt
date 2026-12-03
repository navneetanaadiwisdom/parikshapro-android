package com.parikshapro.library.ui.student.pages.payments.pendings.payout.parts

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

/**
 * Created by Niraj Agent on 09-09-2026
 */
@Composable
fun STPendingPaymentPayoutConfirmButton(
    isInProgress: Boolean,
    onConfirmPaid: () -> Unit,
    modifier: Modifier = Modifier,
    isResend: Boolean = false,
) {
    Button(
        onClick = onConfirmPaid,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(TdResDimens.dp16),
        colors = ButtonDefaults.buttonColors(
            containerColor = TdResColors.ParikshaProPurple,
        ),
        enabled = !isInProgress,
    ) {
        if (isInProgress) {
            CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White)
        } else {
            Text(
                text = if (isResend) "Resend if paid" else "Send if paid",
                style = TdResTextStyles.button,
                color = Color.White,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun STPendingPaymentPayoutConfirmButtonPreview() {
    ParikshaProLibraryTheme {
        STPendingPaymentPayoutConfirmButton(
            isInProgress = false,
            onConfirmPaid = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}
