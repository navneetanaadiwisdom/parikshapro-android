package com.parikshapro.library.ui.owner.pages.dashboard.home.parts

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.data.dummy.DummyDataShared
import com.parikshapro.library.domain.parts.shared.states.rememberDashboardByQuery
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.pickers.MonthPickerBottomSheet
import com.parikshapro.library.ui.widgets.pickers.YearPickerBottomSheet
import timber.log.Timber
import java.util.Calendar


/**
 * Created by Niraj on 31-07-2025
 */
@Composable
fun StudentJoiningOverviewWidgetWrapped(
    modifier: Modifier = Modifier,

    office: OfficeRM? = null,
) {


    var selectedYear by remember { mutableIntStateOf(Calendar.getInstance().get(Calendar.YEAR)) }

    var selectedMonth by remember { mutableStateOf<Int?>(null) }

    var expandedYearPicker by remember { mutableStateOf(false) }

    var expandedMonthPicker by remember { mutableStateOf(false) }

    val dashboardState = rememberDashboardByQuery(
        forShifts = false,
        year = selectedYear,
        month = selectedMonth,
        office = office
    )


    val dashboard = dashboardState.value

    if (expandedYearPicker) {

        YearPickerBottomSheet(
            selectedYear = selectedYear,

            dismissTouchOutside = {
                expandedYearPicker = false
            },

            onSubmit = { newYear ->
                // set newYear
                selectedYear = newYear
                expandedYearPicker = false
            })
    }


    if (expandedMonthPicker) {

        MonthPickerBottomSheet(
            selectedMonth = selectedMonth,

            dismissTouchOutside = {
                expandedMonthPicker = false
            },

            onSubmit = { newMonth ->
                // set newYear
                selectedMonth = newMonth
                expandedMonthPicker = false
            })
    }
    if (dashboard != null) {
        StudentJoiningOverviewWidget(
            dashboardRM = dashboard,
            modifier = modifier,
            selectedYear = selectedYear,
            selectedMonth = selectedMonth,
            onClickYearPicker = {
                expandedYearPicker = true
            },
            onClickMonthPicker = {
                expandedMonthPicker = true
            }
        )
    }
}


@Preview(

//    heightDp = 2000
    widthDp = 300
)
@Composable
fun StudentJoiningOverviewWidgetWrappedPreview() {

//    var formStateInfo = remember {
//        mutableStateOf(DummyDataStudent.FORM_INFO)
//    }


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        StudentJoiningOverviewWidgetWrapped()
    }
}