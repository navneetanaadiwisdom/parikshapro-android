package com.parikshapro.library.ui.pages.dashboard.home.parts

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.parikshapro.library.domain.parts.shared.states.rememberDashboardByQuery
import com.parikshapro.library.types.shifts.ShiftRM


/**
 * Created by Niraj on 31-07-2025
 */
@Composable
fun SeatsOverviewWidgetWrapped(
    modifier: Modifier = Modifier,
    activeShifts: List<ShiftRM> = listOf()
) {
    val dashboardState = rememberDashboardByQuery(
        forShifts = true,
        shiftIds = activeShifts.map { it.id }
    )

    val dashboard = dashboardState.value

    if (dashboard != null) {
        SeatsOverviewWidget(
            dashboardRM = dashboard,
            modifier = modifier
        )
    }
}