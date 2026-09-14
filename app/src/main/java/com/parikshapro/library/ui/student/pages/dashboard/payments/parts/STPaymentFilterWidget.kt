package com.parikshapro.library.ui.student.pages.dashboard.payments.parts

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.data.dummy.branch.student.STDummyDataTenant
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.sections.payments.filters.PaymentFilterWidget
import com.parikshapro.library.ui.sections.payments.filters.PaymentFilters
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.FilterIconBadgeWidget
import com.parikshapro.library.ui.widgets.search.SearchInputWidget

/**
 * Created by Niraj Agent on 14-09-2026
 */
@Composable
fun STPaymentFilterWidget(
    modifier: Modifier = Modifier,
    filters: STPaymentFilters,
    searchQuery: String = "",
    onSearch: (String) -> Unit = {},
    onFiltersChanged: (STPaymentFilters) -> Unit = {}
) {
    var isModalOpen by remember { mutableStateOf(false) }

    SearchInputWidget(
        modifier = modifier.clickable { isModalOpen = true },
        query = searchQuery,
        onQueryChange = onSearch,
        disableTypingForClick = true,

        hint = "type name, transaction ..",
//        disableTypingForClick = false, // Allow searching directly
        trailingIcon = {
            FilterIconBadgeWidget(
                count = filters.activeFiltersCount,
                onClick = { isModalOpen = true }
            )
        }
    )

    if (isModalOpen) {
        STPaymentFiltersModal(
            initialFilters = filters,
            dismissTouchOutside = { isModalOpen = false },
            onApply = { appliedState ->
                onFiltersChanged(appliedState)
                isModalOpen = false
            }
        )
    }
}

@Preview()
@Composable
fun PaymentFilterWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(
            modifier = Modifier.defaultMinSize(64.dp),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12),
            horizontalAlignment = Alignment.Start
        ) {
            STPaymentFilterWidget(
                filters = STPaymentFilters()


            )
            STPaymentFilterWidget(
                filters = STPaymentFilters(


                    library = STDummyDataTenant.PENDING_PAYMENT,
                )

            )

            STPaymentFilterWidget(
                filters = STPaymentFilters(
                    library = STDummyDataTenant.ALLOCATED,

                )

            )


        }
    }
}
