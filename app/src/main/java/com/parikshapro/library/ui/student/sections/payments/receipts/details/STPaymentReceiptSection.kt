package com.parikshapro.library.ui.student.sections.payments.receipts.details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataTenant
import com.parikshapro.library.data.dummy.branch.student.STDummyDataPayment
import com.parikshapro.library.types.branch.student.STPaymentRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.shared.photo.PhotoWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.line.DottedLine
import com.parikshapro.library.utils.orDash
import timber.log.Timber

/**
 * Student-space payment receipt section replicated from [com.parikshapro.library.ui.sections.payments.receipts.details.PaymentReceiptSection].
 */
@Composable
fun STPaymentReceiptSection(
    modifier: Modifier = Modifier,
    payment: STPaymentRM,
    tenant: TenantRM?,
    office: OfficeRM?,
) {
    val organizationName = tenant?.organizationName ?: payment.libraryName

    Column(modifier = modifier.padding(TdResDimens.dp24)) {
        // Header - logo + title centered
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            PhotoWidget(
                size = 72.dp,
                heightIn = 72.dp,
                widthIn = 134.dp,
                contentScale = ContentScale.Fit,
                localIcon = R.drawable.ic_round_apartment_24,
                name = organizationName,
                photoPath = tenant?.logoPath
            )
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = organizationName.orDash(),
                color = MaterialTheme.colorScheme.onSurface.copy(0.9f),
                style = TdResTextStyles.h3SemiBold
            )

            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Payment Receipt #",
                color = MaterialTheme.colorScheme.onSurface.copy(0.6f),
                style = TdResTextStyles.h5
            )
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

        // Details two-column with watermark
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
        ) {
            Column(
                modifier = Modifier
                    .align(Alignment.Center)
                    .alpha(0.12f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(32.dp)
            ) {
                PhotoWidget(
                    size = 120.dp,
                    heightIn = 120.dp,
                    widthIn = 224.dp,
                    contentScale = ContentScale.Fit,
                    localIcon = R.drawable.ic_round_apartment_24,
                    name = organizationName,
                    photoPath = tenant?.logoPath
                )

                Text(
                    text = organizationName.orDash(),
                    color = MaterialTheme.colorScheme.onSurface.copy(0.6f),
                    style = TdResTextStyles.h2SemiBold,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }

            Column(modifier = Modifier.fillMaxWidth()) {
                STReceiptRow(label = "Name", value = payment.studentName.orDash())
                if (office != null) {
                    STReceiptRow(label = "Office", value = office.name.orDash())
                }
                if (payment.seatNumber != null) {
                    STReceiptRow(label = "Seat No", value = payment.seatNumber.toString())
                }
                if (payment.seatNumber != null && payment.shiftId != null && office != null) {
                    val shiftIds = payment.getShiftIds()
                    Timber.d("payment.shiftId : ${payment.shiftId} $shiftIds ${office.shifts}")
                    STReceiptRow(
                        label = "Shift",
                        value = office.shifts?.filter { shiftIds.contains(it.id) }
                            ?.map { it.getTimeRange() }
                            ?.ifEmpty { listOf("deleted") }
                            ?.joinToString(", ") ?: ""
                    )
                }
                if (payment.lockerNumber != null) {
                    STReceiptRow(
                        label = "Locker No",
                        value = payment.lockerNumber.toString()
                    )
                }

                STReceiptRow(label = "Valid From", value = payment.validFromDisplayFull)
                STReceiptRow(label = "Valid To", value = payment.validToDisplayFull)
                STReceiptRow(label = "Payment Mode", value = payment.paymentMode)
                STReceiptRow(label = "Payment Id", value = payment.transactionId)
                STReceiptRow(label = "Payment Date", value = payment.paymentDateDisplayFull)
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
                .padding(vertical = 6.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(
                    MaterialTheme.colorScheme.tertiary.copy(alpha = 0.15f)
                )
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Paid Amount",
                modifier = Modifier.weight(1f),
                style = TdResTextStyles.h5SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = payment.amountFormatted,
                style = TdResTextStyles.h5SemiBold,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.56f),
                modifier = Modifier.align(Alignment.CenterVertically)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Note footer
        Text(
            text = "This is computer generated invoice hence signature is not required.",
            color = TdResColors.StateRed,
            style = TdResTextStyles.caption,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun STReceiptRow(label: String, value: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.padding(vertical = 8.dp)
    ) {
        Text(
            text = label,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.width(152.dp),
            style = TdResTextStyles.h5SemiBold,
        )
        Text(
            text = value,
            color = MaterialTheme.colorScheme.onSurface,
            style = TdResTextStyles.h5,
            modifier = Modifier.weight(1f)
        )
    }
}

@Preview(showBackground = true, widthDp = 800, heightDp = 1100)
@Composable
fun STPaymentReceiptPreview() {
    ParikshaProLibraryTheme {
        STPaymentReceiptSection(
            payment = STDummyDataPayment.ST_PAYMENT_1,
            tenant = DummyDataTenant.TENANT,
            office = DummyDataOffice.OFFICE,
        )
    }
}
