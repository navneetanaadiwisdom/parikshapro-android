package com.parikshapro.library.ui.pages.payments.list.item

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.R
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataPayment

import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.line.DottedLine
import com.parikshapro.library.utils.orDash


/**
 * Created by Niraj on 14/07/2025
 */
@Composable
fun PaymentItemCard(payment: PaymentRM,

                    onEdit: () -> Unit = {},
                    onClick: () -> Unit = {}) {



    var expandedMenu by remember { mutableStateOf(false) }


    Box(
    modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(TdResDimens.dp20))

        .background(
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.04f)
        )
        .border(
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
            shape = RoundedCornerShape(TdResDimens.dp20),
            width = 1.dp
        )
//        .clickable {
//            onClick()
//        }
        .padding(horizontal = TdResDimens.dp20, vertical = TdResDimens.dp20),
//        shape = RoundedCornerShape(16.dp),
//        colors = MaterialTheme.colorScheme.background,
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {

                Column {
                    if(payment.studentName!=null) {
                        Text(
                            text = payment.studentName,
                            style = TdResTextStyles.h5Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = payment?.rangeDisplay ?: "",
                            style = TdResTextStyles.h5,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }else {
                        Text(
                            text = payment?.rangeDisplay ?: "",
                            style = TdResTextStyles.h4Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                }


                Text(
                    text = payment?.amountFormatted ?: "",
                    style = TdResTextStyles.h4Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Box {
                    IconButton(
                        modifier = Modifier
                            .size(32.dp)
                            .padding(all = 0.dp),

                        onClick = { expandedMenu = true }) {
                        Icon(
                            painterResource(R.drawable.ic_if_more_circle),
                            contentDescription = "More",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    DropdownMenu(
                        expanded = expandedMenu,
                        onDismissRequest = { expandedMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Update") },
                            leadingIcon = {
                                Icon(
                                    painterResource(R.drawable.ic_if_edit_2_outlined),
                                    contentDescription = "Update",
                                    modifier = Modifier.size(20.dp),
                                    tint = MaterialTheme.colorScheme.onSurface
                                )
                            },
                            onClick = {
                                expandedMenu = false
                                onEdit.invoke()
//                                onUpdateClick()
                            }
                        )

                    }
                }
            }
            DottedLine(
                Modifier
                    .fillMaxWidth()

                    .padding(vertical = TdResDimens.dp12),
                dash = 6f,
                lineColor = MaterialTheme.colorScheme.onSurface.copy(0.4f)
            )
//            Spacer(Modifier.height(12.dp))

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
                /*Column {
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


@Preview()
@Composable
fun PaymentItemPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            PaymentItemCard(
                payment = DummyDataPayment.PAYMENT
            )

        }
    }
}