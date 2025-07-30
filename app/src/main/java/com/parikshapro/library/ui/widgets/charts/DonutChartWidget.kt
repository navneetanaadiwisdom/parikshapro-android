package com.parikshapro.library.ui.widgets.charts

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.center
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import timber.log.Timber
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin


/**
 * Created by Niraj on 30-07-2025
 */

private val Float.toAngle: Float
    get() = this * 180 / 100


@Composable
fun DonutChartWidgetRounded(
    modifier: Modifier = Modifier,
    filledValue: Int,
    vacantValue: Int,
    gapAngle: Float = 4f,
    borderRadius: Dp = 4.dp,
//    backgroundColor: Color = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f),
    borderColor: Color = TdResColors.blendColors(
        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
        MaterialTheme.colorScheme.secondary
    ),
    vacantColor: Color = MaterialTheme.colorScheme.surface.copy(alpha = 0.3f),
    filledColor: Color = MaterialTheme.colorScheme.surface
) {

    val density = LocalDensity.current
    val borderRadiusPx = with(density) { borderRadius.toPx() }
    Box(modifier = modifier.aspectRatio(1f)) {

        Canvas(modifier = Modifier.fillMaxSize()) {

            val strokeWidth = size.width / 4.5f
            val radius = size.width / 2f - borderRadiusPx/2f // - strokeWidth / 2
            val innerRadius = radius - strokeWidth


            // Angular size of rounded stroke ends
            val capAngle = (borderRadiusPx / radius) * (180f / PI.toFloat())

            val totalValue = filledValue + vacantValue
            val totalAngle = 360f - gapAngle - 2 * capAngle


            val filledAngle = (totalAngle * filledValue / totalValue)
            val vacantAngle = (totalAngle * vacantValue / totalValue)

            val center = Offset(size.width / 2f, size.height / 2f)

// Optional: draw full background ring

            val inset = strokeWidth / 2f + borderRadiusPx/2f
            val arcSize = Size(size.width - strokeWidth - borderRadiusPx, size.height - strokeWidth - borderRadiusPx)
            val topLeft = Offset(inset, inset)
            val stroke = Stroke(width = strokeWidth, cap = StrokeCap.Butt)


            drawArc(
                color = vacantColor,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = stroke,
                topLeft = topLeft,
                size = arcSize,
            )




            // Draw filled segment
            drawDonutSegment(
                center = center,
                radius = radius,
                innerRadius = innerRadius,
                startAngle = -90f - filledAngle,
                sweepAngle = filledAngle,
                color = filledColor,
                borderColor= borderColor,
                borderRadiusPx = borderRadiusPx,
                capAngle = capAngle
            )

            // Draw vacant segment
            /*drawDonutSegment(
                canvas = this,
                center = center,
                radius = radius,
                innerRadius = innerRadius,
                startAngle = -90f  + gapAngle/2f + capAngle,
                sweepAngle = vacantAngle,
                color = vacantColor,
                borderRadiusPx = borderRadiusPx,
                capAngle = capAngle
            )*/
        }


    }
}

@Composable
fun DonutChartWidgetWorking(

    modifier: Modifier = Modifier,

    filledValue: Int,
    vacantValue: Int,
    gapAngle: Float = 4f, // angle gap between arcs
    backgroundColor: Color = MaterialTheme.colorScheme.onSurface,
    filledColor: Color = MaterialTheme.colorScheme.surface,
    vacantColor: Color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f),
) {
    Box(modifier = modifier.aspectRatio(1f)) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
        ) {
            drawIntoCanvas {
                val width = size.width / 2
                val radius = width / 2f
                val innerRadius = radius - 40f

                var startAngle = 0f
                val center = Offset(size.width / 2f, size.height / 2f)

                val items = listOf(25f)

                items.forEach {
                    val sweepAngle = it.toAngle

                    val path = Path().apply {
                        arcTo(

                            Rect(
                                center.x - radius,
                                center.y - radius,
                                center.x + radius,
                                center.y + radius
                            ),
                            startAngle,
                            sweepAngle,
                            false
                        )
                        arcTo(
                            Rect(
                                center.x - innerRadius,
                                center.y - innerRadius,
                                center.x + innerRadius,
                                center.y + innerRadius
                            ),
                            startAngle + sweepAngle,
                            -sweepAngle,
                            false
                        )

                        close()
                    }

                    drawPath(path, Color.Blue, style = Fill)
                    drawPath(
                        path, Color.Red, style = Stroke(
                            12f,
                            cap = StrokeCap.Round, join = StrokeJoin.Round
                        )
                    )

                    startAngle += sweepAngle
                }
            }
        }
    }
}







@Preview(

//    heightDp = 2000
)
@Composable
fun DonutChartWidgetPreview() {

//    var formStateInfo = remember {
//        mutableStateOf(DummyDataStudent.FORM_INFO)
//    }


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {

        Column {


            DonutChartWidgetRounded(
                modifier = Modifier.size(200.dp),
                vacantValue = 34,
                filledValue = 12
            )

            DonutChartWidgetWorking(
                modifier = Modifier.size(200.dp),
                vacantValue = 34,
                filledValue = 12
            )

        }
    }
}