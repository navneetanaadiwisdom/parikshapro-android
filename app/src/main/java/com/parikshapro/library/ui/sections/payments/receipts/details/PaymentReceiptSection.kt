package com.parikshapro.library.ui.sections.payments.receipts.details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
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
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataPayment
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.data.dummy.DummyDataTenant
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.shared.photo.PhotoWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.line.DottedLine
import com.parikshapro.library.utils.orDash
import com.parikshapro.library.utils.orDefaultIfBlank
import timber.log.Timber
import java.text.NumberFormat
import java.util.Locale

/**
 * Created by Niraj on 14-09-2025
 */
@Composable
fun PaymentReceiptSection(
    modifier: Modifier = Modifier,
    payment: PaymentHistoryRM,
    tenant: TenantRM,
    student: StudentRM,
    office: OfficeRM?
//    customerName: String = "Js Hdhh",
) {


    Column(modifier = modifier.padding(24.dp)) {
        // Header - logo + title centered
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Replace with your logo resource

            PhotoWidget(
                size = 72.dp,
                heightIn = 72.dp,
                widthIn = 134.dp,
                contentScale = ContentScale.Fit,
                localIcon = R.drawable.ic_round_apartment_24,
                name = tenant?.organizationName,
                photoPath = tenant?.logoPath
            )
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = tenant.organizationName.orDash(),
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

        Box(modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()) {
            // Watermark (faded large letter/logo)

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
                    name = tenant.organizationName,
                    photoPath = tenant.logoPath
                )

                Text(
                    text = tenant.organizationName.orDash(),
                    color = MaterialTheme.colorScheme.onSurface.copy(0.6f),
                    style = TdResTextStyles.h2SemiBold,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

            }

            Column(modifier = Modifier.fillMaxWidth()) {
                ReceiptRow(label = "Name", value = student.getFullName())
                ReceiptRow(label = "Email-ID", value = student.emailId.orDefaultIfBlank("NA"))
                ReceiptRow(label = "Contact No", value = student.contact.orDash())
                if (office != null) {
                    ReceiptRow(label = "Office", value = office.name.orDash())
                }
                if (payment.seatNumber != null) {
                    ReceiptRow(label = "Seat No", value = payment.seatNumber.toString() ?: "-")
                }
                if (payment.seatNumber != null && payment.shiftId != null && office != null) {
                    val shiftIds = payment.getShiftIds()
                    Timber.d("payment.shiftId : ${payment.shiftId} ${shiftIds} ${office.shifts}")
                    Timber.d("payment shift filter : ${office.shifts?.filter { shiftIds.contains(it.id) }?.map { it.getTimeRange() }}")


                    ReceiptRow(label = "Shift",
                        value = office.shifts?.filter { shiftIds.contains(it.id) }?.map { it.getTimeRange() }
                            ?.ifEmpty { listOf("deleted") }?.joinToString(", ")  ?: ""
                    )
                }
                if (payment.lockerNumber != null) {
                    ReceiptRow(
                        label = "Locker No",
                        value = payment.lockerNumber.toString()
                    )

                }

                ReceiptRow(label = "Valid From", value = payment.validFromDisplayFull )
                ReceiptRow(label = "Valid To", value = payment.validToDisplayFull )
                ReceiptRow(label = "Payment Mode", value = payment.paymentMode)
                ReceiptRow(label = "Payment Id", value = payment.transactionId)
                ReceiptRow(label = "Payment Date", value = payment.paymentDateDisplayFull)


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
                modifier = Modifier
                    .weight(1f),
                style = TdResTextStyles.h5SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = payment.amountFormatted, // small formatting tweak

                style = TdResTextStyles.h5SemiBold,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.56f),
                modifier = Modifier.align(Alignment.CenterVertically)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // note footer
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
private fun ReceiptRow(label: String, value: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .padding(vertical = 8.dp)
//            .background(color = MaterialTheme.colorScheme.secondary)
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
fun PaymentReceiptPreview() {
    val sample = DummyDataPayment.PAYMENT_HISTORY

    ParikshaProLibraryTheme {
        PaymentReceiptSection(
            payment = sample,
            tenant = DummyDataTenant.TENANT,
            office = DummyDataOffice.OFFICE,
            student = DummyDataStudent.STUDENT
        )
    }
}