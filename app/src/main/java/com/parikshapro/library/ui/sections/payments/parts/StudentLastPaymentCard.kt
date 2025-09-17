package com.parikshapro.library.ui.sections.payments.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.domain.parts.payments.states.rememberLastPaymentByStudentId
import com.parikshapro.library.types.allocations.PaymentHistoryRM
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.SeeAllButtonWidget
import com.parikshapro.library.utils.orDash

/**
 * Created by Niraj on 10/07/2025
 */
@Composable
fun StudentLastPaymentCard(

    modifier: Modifier = Modifier,
    studentId: Int?,
    paymentType: String? = null,
    initialPayment: PaymentRM? = null,
    optionalPaymentType: Boolean = false,
    onClickPaymentHistoryAll: () -> Unit = {},
) {

    var payment by rememberLastPaymentByStudentId(
        studentId,
        paymentType,
        initialPayment = initialPayment,
        optionalPaymentType
    );

    if (payment != null) {
        Column(
            modifier,

            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp8)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = TdResDimens.dp12).heightIn(min = 28.dp)
            ) {
                Text(
                    modifier = Modifier.weight(1f),
                    text = "Last Payment",
                    style = TdResTextStyles.h6Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                SeeAllButtonWidget(
                    onClick = {onClickPaymentHistoryAll()}
                )
            }


            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(TdResDimens.dp20))
                    .background(
                        color = MaterialTheme.colorScheme.surface
                    ) // Round top corners
                    .padding(horizontal = TdResDimens.dp20, vertical = TdResDimens.dp20),
//        shape = RoundedCornerShape(16.dp),
//        colors = MaterialTheme.colorScheme.background,
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(
                            text = payment?.rangeDisplay ?: "",
                            style = TdResTextStyles.h4Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = payment?.amountFormatted ?: "",
                            style = TdResTextStyles.h4Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Spacer(Modifier.height(12.dp))

                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                "Payment Type",
                                style = TdResTextStyles.h6,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                            Text(
                                DataConstants.Payment.TYPE_LABELS.firstOrNull { payment?.paymentType == it.first }?.second.orDash(),
                                style = TdResTextStyles.h5,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        /*  Column {
                              Text(
                                  "Mode",
                                  style = TdResTextStyles.h6,
                                  color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                              )
                              Text(
                                  payment?.paymentMode.orDash(),
                                  style = TdResTextStyles.h5,
                                  color = MaterialTheme.colorScheme.onSurface
                              )
                          }*/

                        Column {
                            Text(
                                "Entry",
                                style = TdResTextStyles.h6,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                            Text(
                                payment?.entryDateDisplay.orDash(),
                                style = TdResTextStyles.h5,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Column {
                            Text(
                                "Paid On",
                                style = TdResTextStyles.h6,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                            Text(
                                payment?.paidOnDisplay.orDash(),
                                style = TdResTextStyles.h5,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                    }

                    Spacer(Modifier.height(12.dp))

                    Column {
                        Text(
                            "Transaction Id",
                            style = TdResTextStyles.h6,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                        Text(
                            payment?.transactionId.orDash(),
                            style = TdResTextStyles.h6,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }


                }
            }
        }
    }
}


@Preview()
@Composable
fun StudentLastPaymentCardPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            StudentLastPaymentCard(
                studentId = DummyDataStudent.STUDENT.id
            )

        }
    }
}