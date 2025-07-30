package com.parikshapro.library.ui.pages.dashboard.home.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataAllocation
import com.parikshapro.library.data.dummy.DummyDataShared
import com.parikshapro.library.types.dashboard.DashboardRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.charts.BarChartWidget
import com.parikshapro.library.ui.widgets.charts.DonutChartButtWidget
import com.parikshapro.library.ui.widgets.charts.DonutChartWidgetRounded


/**
 * Created by Niraj on 30-07-2025
 */
@Composable
fun SeatsOverviewWidget(

    dashboardRM: DashboardRM,
    modifier: Modifier = Modifier
) {

    var showPercent by rememberSaveable { mutableStateOf(true) }

    val vacant = dashboardRM.vacantSeat
    val allocated = dashboardRM.allocatedSeat
    val total = dashboardRM.totalSeat.takeIf { it > 0 } ?: 1 // avoid division by zero

    val percentVacant = (vacant * 100f) / total
    val percentFilled = (allocated * 100f) / total

    val backgroundColor = MaterialTheme.colorScheme.secondary
    val filledColor = MaterialTheme.colorScheme.surface
    val vacantColor = MaterialTheme.colorScheme.surface.copy(0.5f)

    Card(
    modifier = modifier,
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End
            ) {
                FilterChip(
                    selected = showPercent,
                    onClick = { showPercent = true },
                    label = { Text("Percent") }
                )
                Spacer(Modifier.width(8.dp))
                FilterChip(
                    selected = !showPercent,
                    onClick = { showPercent = false },
                    label = { Text("Number") }
                )
            }

            Spacer(Modifier.height(12.dp))

            if (showPercent) {
                DonutChartWidgetRounded(
                    modifier = Modifier.size(160.dp),
                    filledValue = allocated,
                    vacantValue = vacant,
                    filledColor = filledColor,
                    borderColor =  TdResColors.blendColors(
                        MaterialTheme.colorScheme.surface.copy(alpha = 0.1f),
                        MaterialTheme.colorScheme.secondary
                    ),
                    vacantColor = vacantColor
                )
            } else {
                BarChartWidget(
                    modifier = Modifier.size(160.dp),
                    filled = allocated,
                    vacant = vacant,
                    filledColor = filledColor,
                    vacantColor = vacantColor
                )
            }

            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                LegendItem(color = vacantColor, label = if (showPercent) "${percentVacant.toInt()}% Vacate" else "$vacant Vacate")
                LegendItem(color = filledColor, label = if (showPercent) "${percentFilled.toInt()}% Filled" else "$allocated Filled")
            }
        }
    }
}


@Composable
fun LegendItem(color: Color, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(16.dp)
                .background(color = color, shape = CircleShape)
        )
        Spacer(Modifier.width(8.dp))
        Text(label, color = MaterialTheme.colorScheme.surface, style = TdResTextStyles.h6)
    }
}

@Preview(

//    heightDp = 2000
    widthDp = 300
)
@Composable
fun SeatsOverviewWidgetPreview() {

//    var formStateInfo = remember {
//        mutableStateOf(DummyDataStudent.FORM_INFO)
//    }


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        SeatsOverviewWidget(
           dashboardRM = DummyDataShared.DASHBOARD
        )
    }
}
