package com.parikshapro.library.ui.owner.pages.payments.requests.parts

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.types.students.OWPaymentRequestRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.MiniButtonWidget
import timber.log.Timber

/**
 * Created by Niraj Agent on 21-09-2026
 */
@Composable
fun OWPaymentRequestItem(
    request: OWPaymentRequestRM,
    modifier: Modifier = Modifier,
    onExtend: () -> Unit = {}
) {
    val student = request.student
    val isSeat = request.kind == "SEAT"

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(TdResDimens.dp20))
            .background(color = MaterialTheme.colorScheme.surface)
            .clickable { 
                Timber.d("OWPaymentRequestItem clicked: ${request.id}")
                onExtend() 
            }
            .border(width = 1.dp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f), shape = RoundedCornerShape(TdResDimens.dp20))
    ) {
        // Student Info Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(TdResDimens.dp12),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
        ) {
            StudentAvatarWidget(
                photoPath = student?.photoPath,
                size = 40.dp,
                name = student?.getFullName(),
                isCircular = true
            )
            Column {
                Text(
                    text = student?.getFirstAndLastName() ?: "Student",
                    style = TdResTextStyles.p1.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = student?.getContactInfo() ?: "",
                    style = TdResTextStyles.caption,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        }

        HorizontalDivider(modifier = Modifier.padding(horizontal = TdResDimens.dp16), color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))

        // Request Details Section
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(TdResDimens.dp16),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = if (isSeat) "Seat:${request.seatNumber}" else "Locker:${request.lockerNumber}",
                    style = TdResTextStyles.p1.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = request.periodDisplay,
                    style = TdResTextStyles.p2,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }

            Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = request.amountFormatted,
                    style = TdResTextStyles.h5SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Paid On: ${request.paymentDateDisplay}",
                    style = TdResTextStyles.caption,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }

            // Payment Image Placeholder (matching image)
            Image(
                painter = painterResource(id = R.drawable.student_main), // Placeholder for UPI/Success image
                contentDescription = null,
                modifier = Modifier
                    .size(width = 60.dp, height = 45.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .border(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f), RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
        }

        // Action Section (Waiting/Extend)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(TdResDimens.dp12)
                .background(
                    color = TdResColors.ParikshaProPurple.copy(alpha = 0.03f),
                    shape = RoundedCornerShape(TdResDimens.dp16)
                )
                .border(
                    width = 1.dp,
                    color = TdResColors.ParikshaProPurple.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(TdResDimens.dp16)
                )
                .padding(TdResDimens.dp12)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_if_calendar),
                        contentDescription = null,
                        tint = TdResColors.ParikshaProPurple,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "Next Period",
                            style = TdResTextStyles.caption.copy(fontWeight = FontWeight.Medium),
                            color = TdResColors.ParikshaProPurple
                        )
                        Text(
                            text = "30 Jan - 30 Feb", // Dummy next period
                            style = TdResTextStyles.p2.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                MiniButtonWidget(
                    label = "Extend",
                    color = TdResColors.ParikshaProPurple,
                    onClick = onExtend
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OWPaymentRequestItemPreview() {
    ParikshaProLibraryTheme {
        Box(Modifier.padding(16.dp)) {
            OWPaymentRequestItem(
                request = com.parikshapro.library.data.dummy.branch.owner.OWDummyDataPaymentRequest.PAYMENT_REQUESTS[0]
            )
        }
    }
}
