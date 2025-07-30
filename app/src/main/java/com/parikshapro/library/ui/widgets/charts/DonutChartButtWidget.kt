package com.parikshapro.library.ui.widgets.charts

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 30-07-2025
 */

@Composable
fun DonutChartButtWidget(

    modifier: Modifier = Modifier,

    filledValue: Int,
    vacantValue: Int,
    gapAngle: Float = 4f, // angle gap between arcs
    backgroundColor: Color = MaterialTheme.colorScheme.onSurface,
    filledColor: Color = MaterialTheme.colorScheme.surface,
    vacantColor: Color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f),
) {
    Box(modifier = modifier.aspectRatio(1f)) {
        Canvas(modifier = Modifier.fillMaxSize()) {


            val strokeWidth = size.width / 4.5f
            val stroke = Stroke(width = strokeWidth, cap = StrokeCap.Butt)

            val inset = strokeWidth / 2f
            val arcSize = Size(size.width - strokeWidth, size.height - strokeWidth)
            val topLeft = Offset(inset, inset)

            val totalValue = filledValue + vacantValue
            val totalAngle = 360f - gapAngle

            // These two must be shorter than their original shares to make room for gap
            val filledAngle = (totalAngle * filledValue / totalValue)
            val vacantAngle = (totalAngle * vacantValue / totalValue)

            val halfGap = gapAngle / 2f

            // First arc: subtract half gap from its end
            drawArc(
                color = filledColor,
                startAngle = -90f,
                sweepAngle = filledAngle - halfGap,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = stroke
            )

            // Second arc: start after full filled angle + half gap
            drawArc(
                color = vacantColor,
                startAngle = -90f + filledAngle + halfGap,
                sweepAngle = vacantAngle - halfGap,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = stroke
            )
        }
    }
}


@Preview(

//    heightDp = 2000
)
@Composable
fun DonutChartButtWidgetPreview() {

//    var formStateInfo = remember {
//        mutableStateOf(DummyDataStudent.FORM_INFO)
//    }


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        DonutChartButtWidget(
            modifier = Modifier.size(200.dp),
            vacantValue = 34,
            filledValue = 12
        )
    }
}