package com.parikshapro.library.ui.owner.pages.dashboard.home.parts.pending

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.parikshapro.library.types.dashboard.StudentPendingPaymentRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.office.selector.OfficeSelectorModal
import com.parikshapro.library.ui.sections.payments.parts.StudentPendingPaymentItemCard
import com.parikshapro.library.ui.widgets.buttons.SeeAllButtonWidget
import com.parikshapro.library.ui.widgets.filters.FilterDateButtonWidget
import com.parikshapro.library.ui.widgets.filters.FiltersButtonWidget
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

/**
 * Created by Niraj on 09-06-2026
 */

@Preview
@Composable
fun StudentsPendingPaymentsWidgetV2Preview() {
    ParikshaProLibraryTheme(darkTheme = true) {
        StudentsPendingPaymentsWidgetV2()
    }
}

@Composable
fun StudentsPendingPaymentsWidgetV2(
    modifier: Modifier = Modifier,
    onStudentPaymentClick: (Int) -> Unit = {},
    onClickStudentPendingPaymentAll: () -> Unit = {},
    onClickDetail: (StudentRM) -> Unit = {},
    onclickShare: ((StudentPendingPaymentRM, StudentRM) -> Unit)? = null,
) {
    val controller = rememberStudentsPendingPaymentsController()
    val state = controller.state

    var showOfficeSelectorModal by remember { mutableStateOf(false) }

    if (showOfficeSelectorModal) {
        OfficeSelectorModal(
            isGlobal = false,
            selectedOffice = state.selectedOffice,
            dismissTouchOutside = {
                showOfficeSelectorModal = false
            },
            onDone = {
                controller.onFilterOfficeChange(it)
                showOfficeSelectorModal = false
            }
        )
    }

    Column(
        modifier,
        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp8)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(horizontal = TdResDimens.dp12)
                .heightIn(min = 28.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Pending Monthly Payment",
                    style = TdResTextStyles.h6Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                if (state.totalDue != null) {
                    Text(
                        text = "₹${state.totalDue.toInt()}",
                        style = TdResTextStyles.h2SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            SeeAllButtonWidget(
                onClick = { onClickStudentPendingPaymentAll() }
            )
        }

        Row(
            modifier = Modifier
                .padding(horizontal = TdResDimens.dp4),
            horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8)
        ) {
            FiltersButtonWidget(
                modifier = Modifier.weight(1f),
                selectedLabel = state.selectedOffice?.name,
                defaultLabel = "All Office",
                isDropdownAction = true,
                isCompact = true,
                isClearable = true,
                onClickRemove = {
                    controller.onFilterOfficeChange(null)
                },
                color = MaterialTheme.colorScheme.primary,
                onClick = {
                    showOfficeSelectorModal = true
                }
            )
            FilterDateButtonWidget(
                modifier = Modifier.width(164.dp),
                date = state.dueDate,
                isCompact = true,
                onDateChange = {
                    controller.onFilterDueDateChange(it)
                }
            )
        }

//        Spacer(Modifier.height(4.dp))

        if (state.entities.isEmpty() && !state.isLoading) {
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

        state.entities.forEach {
            StudentPendingPaymentItemCard(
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
