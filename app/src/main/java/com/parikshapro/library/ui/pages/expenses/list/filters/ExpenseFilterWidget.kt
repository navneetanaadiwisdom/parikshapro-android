package com.parikshapro.library.ui.pages.expenses.list.filters

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.FilterIconBadgeWidget
import com.parikshapro.library.ui.widgets.search.SearchInputWidget

/**
 * Created by Niraj on 25/04/2026
 */
@Composable
fun ExpenseFilterWidget(
    modifier: Modifier = Modifier,
    filters: ExpenseFilters,
    onFiltersChanged: (ExpenseFilters) -> Unit = {}
) {
    var isModalOpen by remember { mutableStateOf(false) }

    val activeFiltersCount =
        (if (filters.office != null) 1 else 0) +
                (if (filters.dateRange.hasValue()) 1 else 0)

    SearchInputWidget(
        modifier.clickable{
            isModalOpen = true
        },
        hint = "Apply Filter ..",
        disableTypingForClick = true,
         query = filters.searchQuery,
//        onQueryChange = { onFiltersChanged(filters.copy(searchQuery = it)) },
//        hint = "Search expenses...",
        trailingIcon = {
            FilterIconBadgeWidget(
                count = activeFiltersCount,
                onClick = { isModalOpen = true }
            )
        }
    )

    if (isModalOpen) {
        ExpenseFiltersModal(
            initialFilters = filters,
            dismissTouchOutside = { isModalOpen = false },
            onApply = {
                onFiltersChanged(it)
                isModalOpen = false
            }
        )
    }
}



@Preview()
@Composable
fun ExpenseFilterWidgetPreview() {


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
            ExpenseFilterWidget(
                filters = ExpenseFilters()


            )
            ExpenseFilterWidget(
                filters = ExpenseFilters(
                    office = DummyDataOffice.OFFICE
                )

            )

            ExpenseFilterWidget(
                filters = ExpenseFilters(

                    office = DummyDataOffice.OFFICE,
                )

            )


        }
    }
}
