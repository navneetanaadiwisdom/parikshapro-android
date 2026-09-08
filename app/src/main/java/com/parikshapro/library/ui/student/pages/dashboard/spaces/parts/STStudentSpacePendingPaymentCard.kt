package com.parikshapro.library.ui.student.pages.dashboard.spaces.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.v2.buttons.SolidMiniButtonV2Widget

/**
 * Created by Niraj Agent on 08-09-2026
 */

@Composable
fun STStudentSpacePendingPaymentCard(
    amount: Double?,
    modifier: Modifier = Modifier,
    onPayNow: () -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = TdResColors.ParikshaProYellow95.copy(alpha = 0.75f),
                shape = RoundedCornerShape(TdResDimens.dp20)
            )
            .padding(horizontal = TdResDimens.dp16, vertical = TdResDimens.dp12),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_if_payments),
                contentDescription = null,
                tint = TdResColors.ParikshaProYellow30,
                modifier = Modifier.size(TdResDimens.dp20)
            )
            
            Spacer(modifier = Modifier.width(TdResDimens.dp8))
            
            Column {
                Text(
                    text = "Pending Payment",
                    style = TdResTextStyles.h6SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (amount != null) {
                    Text(
                        text = "₹${amount.toInt()} is past due",
                        style = TdResTextStyles.p2,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }
        }
        SolidMiniButtonV2Widget(
            label = "Pay Now",
            colorPrimary = TdResColors.ParikshaProYellow40,
            colorText = Color.Black.copy(0.85f),
            onClick = onPayNow,
            modifier = Modifier.align(Alignment.CenterVertically)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun STStudentSpacePendingPaymentCardPreview() {
    ParikshaProLibraryTheme {
        STStudentSpacePendingPaymentCard(
            amount = 1000.0,
            modifier = Modifier.padding(16.dp)
        )
    }
}
