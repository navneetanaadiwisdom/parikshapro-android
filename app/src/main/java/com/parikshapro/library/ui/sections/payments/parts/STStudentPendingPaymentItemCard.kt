package com.parikshapro.library.ui.sections.payments.parts

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles

/**
 * Created by Niraj Agent on 08-09-2026
 */
@Composable
fun STStudentPendingPaymentItemCard(
    payment: STStudentPendingPaymentRM,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(TdResDimens.dp24),
        color = MaterialTheme.colorScheme.surface,
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f)
        )
    ) {
        Row(
            modifier = Modifier
                .padding(TdResDimens.dp16)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Library Icon/Image
            Box(
                modifier = Modifier
                    .size(TdResDimens.dp48)
                    .clip(RoundedCornerShape(TdResDimens.dp12))
                    .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
            ) {
                // Placeholder image
                Image(
                    painter = painterResource(id = R.drawable.student_main),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.width(TdResDimens.dp12))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = payment.officeName ?: "",
                    style = TdResTextStyles.h6SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = if (payment.seatNumber != null) "Seat No. ${payment.seatNumber}" else if (payment.lockerNumber != null) "Locker No. ${payment.lockerNumber}" else "",
                    style = TdResTextStyles.p2,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                Text(
                    text = "Past Due: ${payment.dueDateDisplay}",
                    style = TdResTextStyles.p2,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }

            // Amount Badge
            Box(
                modifier = Modifier
                    .background(
                        color = TdResColors.ParikshaProYellow95,
                        shape = RoundedCornerShape(TdResDimens.dp12)
                    )
                    .padding(horizontal = TdResDimens.dp12, vertical = TdResDimens.dp4)
            ) {
                Text(
                    text = payment.amountDueFormatted,
                    style = TdResTextStyles.h6SemiBold,
                    color = TdResColors.ParikshaProYellow30
                )
            }
        }
    }
}
