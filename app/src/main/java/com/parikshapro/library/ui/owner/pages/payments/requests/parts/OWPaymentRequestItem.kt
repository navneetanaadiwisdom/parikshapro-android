package com.parikshapro.library.ui.owner.pages.payments.requests.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.domain.parts.students.states.rememberStudentById
import com.parikshapro.library.types.branch.owner.OWPaymentRequestRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.images.FullScreenImageDialog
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
    val rememberedStudent by rememberStudentById(
        studentId = request.studentId,
        initialShift = request.student
    )
    val student = request.student ?: rememberedStudent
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

            val screenshotUrl = if (!request.screenshotPath.isNullOrBlank()) {
                if (request.screenshotPath.startsWith("http")) request.screenshotPath else DataConstants.URLS.PHOTO + request.screenshotPath
            } else null

            if (!screenshotUrl.isNullOrBlank()) {
                var showFullScreen by remember { mutableStateOf(false) }

                if (showFullScreen) {
                    FullScreenImageDialog(
                        imageModel = screenshotUrl,
                        contentDescription = "Payment Screenshot",
                        onDismiss = { showFullScreen = false },
                    )
                }

                // Payment Image
                AsyncImage(
                    model = screenshotUrl,
                    contentDescription = "Payment Screenshot",
                    modifier = Modifier
                        .size(width = 60.dp, height = 45.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .border(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f), RoundedCornerShape(8.dp))
                        .clickable { showFullScreen = true },
                    contentScale = ContentScale.Crop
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
