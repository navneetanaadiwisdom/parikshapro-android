package com.parikshapro.library.ui.widgets.charts

import androidx.compose.runtime.Composable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

/**
 * Created by Niraj on 30-07-2025
 */
@Composable
fun HorizontalBarChartWidget(
    modifier: Modifier = Modifier,
    leftValue: Int,
    rightValue: Int,
    leftColor: Color =  Color(0xFFFFB573) ,
    rightColor: Color =  Color(0xFFA5FFD2) ,
) {

    val totalValue = leftValue + rightValue


    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = modifier.fillMaxWidth()
    ) {
        val leftRatio = if (leftValue > rightValue && leftValue>0) 1f else if(rightValue<=0) 0f else leftValue / rightValue.toFloat()
        val rightRatio = if (leftRatio == 1f) rightValue / leftValue.toFloat() else if(rightValue==0) 0f else 1f


        BarItem(
            modifier = Modifier.weight(1f),
            fraction = leftRatio,
            alignment = Alignment.CenterEnd,

            color =leftColor // Orange
        )
        Spacer(modifier = Modifier.padding(2.dp).size(8.dp).background(
            color = Color.Black.copy(0.4f),
            shape = CircleShape
        ))
        BarItem(
            modifier = Modifier
                .weight(1f),
            alignment = Alignment.CenterStart,
            fraction = rightRatio,
            color = rightColor // Mint green
        )
    }
}

@Composable
fun BarItem(
    modifier: Modifier,
    fraction: Float,
    alignment: Alignment = Alignment.Center,
    color: Color
) {


    Box(
        modifier = modifier
    ) {


        Box(
            modifier = Modifier
                .height(40.dp)
                .fillMaxWidth(fraction)
                .align(alignment)
                .clip(RoundedCornerShape(12.dp))
                .background(color)
        )
    }
}


@Preview(

//    heightDp = 2000
    widthDp = 300
)
@Composable
fun HorizontalBarChartWidgetPreview() {

//    var formStateInfo = remember {
//        mutableStateOf(DummyDataStudent.FORM_INFO)
//    }


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {

    HorizontalBarChartWidget(
        leftValue = 2,
        rightValue = 5
    )

    HorizontalBarChartWidget(
        leftValue = 0,
        rightValue = 5
    )

    HorizontalBarChartWidget(
        leftValue = 2,
        rightValue = 0
    )


    HorizontalBarChartWidget(
        leftValue = 0,
        rightValue = 0
    )

    HorizontalBarChartWidget(
        leftValue = 12,
        rightValue = 1
    )
}
    }
}
