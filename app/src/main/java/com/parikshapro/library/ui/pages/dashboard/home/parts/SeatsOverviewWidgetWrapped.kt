package com.parikshapro.library.ui.pages.dashboard.home.parts

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.parikshapro.library.domain.parts.shared.states.rememberDashboardByQuery


/**
 * Created by Niraj on 31-07-2025
 */
@Composable
fun SeatsOverviewWidgetWrapped(
    modifier: Modifier = Modifier
) {
    val dashboardState = rememberDashboardByQuery(
        forShifts = true,
    )

    val dashboard = dashboardState.value

    if (dashboard != null) {
        SeatsOverviewWidget(
            dashboardRM = dashboard,
            modifier = modifier
        )
    }
}