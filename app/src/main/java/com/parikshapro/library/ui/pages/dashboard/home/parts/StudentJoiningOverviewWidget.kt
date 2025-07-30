package com.parikshapro.library.ui.pages.dashboard.home.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataShared
import com.parikshapro.library.types.dashboard.DashboardRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.charts.BarChartWidget
import com.parikshapro.library.ui.widgets.charts.ChartLegendItem
import com.parikshapro.library.ui.widgets.charts.DonutChartWidgetRounded
import com.parikshapro.library.ui.widgets.charts.HorizontalBarChartWidget
import com.parikshapro.library.ui.widgets.checkbox.CheckboxMiniWidget


/**
 * Created by Niraj on 30-07-2025
 */
@Composable
fun StudentJoiningOverviewWidget (

    dashboardRM: DashboardRM,
    modifier: Modifier = Modifier
) {

//    var showPercent by rememberSaveable { mutableStateOf(true) }

    val leftValue = dashboardRM.leftStudents
    val joinValue = dashboardRM.joiningStudents


    val backgroundColor = MaterialTheme.colorScheme.primary
    val leftColor =  Color(0xFFFFB573)
    val rightColor = Color(0xFFA5FFD2)
    val textColor = Color.White

    Column(
    modifier = modifier,
    verticalArrangement = Arrangement.spacedBy(12.dp)
//        shape = RoundedCornerShape(20.dp),
//        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {

        SectionHeadingWidget(
            title = "Student Joining",
            subTitle = "Overview of joining and leaving"
        )

        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(
                    color = backgroundColor

                )
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            FlowRow(
                modifier = Modifier.fillMaxWidth(1f),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterVertically)
            ) {

            }


            Spacer(Modifier.height(12.dp))

            HorizontalBarChartWidget(
                    modifier = Modifier.padding( 24.dp ).height(60.dp),
                leftValue= leftValue,
                rightValue= joinValue,
                leftColor= leftColor,
                rightColor= rightColor
                )


            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ChartLegendItem(
                    color = leftColor,
                    textColor = textColor,
                    label ="$leftValue Left"
                )
                ChartLegendItem(
                    color = rightColor,
                    textColor = textColor,
                    label =  "$joinValue Joined"
                )
            }
        }
    }
}



@Preview(

//    heightDp = 2000
    widthDp = 300
)
@Composable
fun StudentJoiningOverviewWidgetPreview() {

//    var formStateInfo = remember {
//        mutableStateOf(DummyDataStudent.FORM_INFO)
//    }


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        StudentJoiningOverviewWidget(
            dashboardRM = DummyDataShared.DASHBOARD
        )
    }
}