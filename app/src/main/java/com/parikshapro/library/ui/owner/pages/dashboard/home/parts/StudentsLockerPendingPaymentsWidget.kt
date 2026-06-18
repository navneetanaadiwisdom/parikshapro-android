package com.parikshapro.library.ui.owner.pages.dashboard.home.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataPayment
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.dashboard.StudentPendingPaymentRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.payments.parts.StudentLastPaymentCard
import com.parikshapro.library.ui.sections.payments.parts.StudentLockerPendingPaymentItemCard
import com.parikshapro.library.ui.sections.payments.parts.StudentPendingPaymentItemCard
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.SeeAllButtonWidget
import timber.log.Timber


/**
 * Created by Niraj on 30-08-2025
 */
@Composable
fun StudentsLockerPendingPaymentsWidget(
    modifier: Modifier = Modifier,
    entities: List<StudentPendingPaymentRM> = listOf(),
    totalDue: Double? = null,

    onStudentPaymentClick: (Int) -> Unit = {},
    onClickStudentPendingPaymentAll: () -> Unit = {},
    onClickDetail: (StudentRM) -> Unit = {},
    onclickShare:((StudentPendingPaymentRM, StudentRM) -> Unit)? = null,
) {
    Timber.d("StudentsPendingPaymentsWidget entities: ${entities.size}")

    Column(
        modifier,

        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp8)
    )
    {


        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(horizontal = TdResDimens.dp12)
                .heightIn(min = 28.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Pending Locker Payment",
                    style = TdResTextStyles.h6Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                if (totalDue != null) {
                    Text(
                        text = "₹${totalDue.toInt()}",
                        style = TdResTextStyles.h2SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }


            SeeAllButtonWidget(
                onClick = { onClickStudentPendingPaymentAll() }
            )

        }

        if (entities.isEmpty()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = TdResDimens.dp12)
                    .background(
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.01f),
                        shape = RoundedCornerShape(TdResDimens.dp20)
                    )
                    .padding(20.dp)
            ) {
                Text(
                    "No pending payments available",
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                )
            }
        }
        entities.forEach {
            StudentLockerPendingPaymentItemCard(
                Modifier.fillMaxWidth(),
                it.id, entity = it,
                onPaymentClick = {

                    onStudentPaymentClick(it.id)
                },
                onClickDetail = onClickDetail,
                onclickShare = onclickShare,
            )

        }


    }
}


@Preview()
@Composable
fun StudentsLockerPendingPaymentsWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            StudentsLockerPendingPaymentsWidget(

                entities = listOf(
                    DummyDataPayment.PENDING_LOCKER_PAYMENT
                ),
                totalDue = 200.0

            )

            StudentsLockerPendingPaymentsWidget(

                entities = listOf(
                ),
                totalDue = 200.0

            )

        }
    }
}