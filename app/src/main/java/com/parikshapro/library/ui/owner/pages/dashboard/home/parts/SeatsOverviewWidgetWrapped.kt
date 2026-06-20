package com.parikshapro.library.ui.owner.pages.dashboard.home.parts

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.parikshapro.library.domain.owner.shared.states.rememberDashboardByQuery
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import timber.log.Timber


/**
 * Created by Niraj on 31-07-2025
 */
@Composable
fun SeatsOverviewWidgetWrapped(
    modifier: Modifier = Modifier,
    activeShifts: List<ShiftRM> = listOf(),

    office: OfficeRM? = null,
) {

    Timber.d("#homeDashboard SeatsOverviewWidgetWrapped ${activeShifts.map { it.id }}")
    val dashboardState = rememberDashboardByQuery(
        forShifts = true,
        shiftIds = activeShifts.map { it.id },
        office = office
    )

    val dashboard = dashboardState.value

    if (dashboard != null) {
        SeatsOverviewWidget(
            dashboardRM = dashboard,
            modifier = modifier
        )
    }
}