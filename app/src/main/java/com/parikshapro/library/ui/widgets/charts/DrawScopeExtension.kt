package com.parikshapro.library.ui.widgets.charts

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin


/**
 * Created by Niraj on 30-07-2025
 */

/**
 * Draws a donut chart segment with fill and rounded border.
 */
 fun DrawScope.drawDonutSegment(
    center: Offset,
    radius: Float,
    innerRadius: Float,
    startAngle: Float,
    sweepAngle: Float,
    color: Color,
    borderColor: Color,
    borderRadiusPx: Float,
    capAngle: Float
) {
    val adjustedSweep = sweepAngle - capAngle
    if (adjustedSweep <= 0f) return // Skip if too small to draw

    val path = Path().apply {
        arcTo(
            Rect(
                center.x - radius,
                center.y - radius,
                center.x + radius,
                center.y + radius
            ),
            startAngle + capAngle / 2f,
            adjustedSweep,
            false
        )
        arcTo(
            Rect(
                center.x - innerRadius,
                center.y - innerRadius,
                center.x + innerRadius,
                center.y + innerRadius
            ),
            startAngle + capAngle / 2f + adjustedSweep,
            -adjustedSweep,
            false
        )
        close()
    }

    drawPath(path, color, style = Fill)
    drawPath(
        path,
        borderColor,
        style = Stroke(
            width = borderRadiusPx,
            cap = StrokeCap.Round,
            join = StrokeJoin.Round
        )
    )
}


fun DrawScope.drawRoundedArcSegment(
    color: Color,
    center: Offset,
    outerRadius: Float,
    strokeWidth: Float,
    startAngle: Float,
    sweepAngle: Float,

    capRadius: Float // <-- NEW
) {
    if (sweepAngle <= 0f) return

    val path = Path()

    val innerRadius = outerRadius - strokeWidth
    val middleRadius = (outerRadius + innerRadius) / 2

    val arcThickness = strokeWidth
    val adjustedSweep = sweepAngle.coerceAtMost(360f)

    // Angle to radians
    fun angleToPoint(angleDeg: Float, radius: Float): Offset {
        val rad = Math.toRadians(angleDeg.toDouble())
        return Offset(
            (center.x + radius * cos(rad)).toFloat(),
            (center.y + radius * sin(rad)).toFloat()
        )
    }

    val startAngleRad = Math.toRadians(startAngle.toDouble()).toFloat()
    val endAngleRad = Math.toRadians((startAngle + adjustedSweep).toDouble()).toFloat()

    // Arc path body
    path.arcTo(
        rect = Rect(
            center = center,
            radius = middleRadius
        ).inflate(arcThickness / 2),
        startAngleDegrees = startAngle,
        sweepAngleDegrees = adjustedSweep,
        forceMoveTo = false
    )

    // End cap circle
    val endCapCenter = angleToPoint(startAngle + adjustedSweep, middleRadius)
    path.addArc(
        Rect(center = endCapCenter, radius = capRadius),
        startAngleDegrees = startAngle + adjustedSweep - 90,
        sweepAngleDegrees = 180f
    )

    // Arc back (reverse)
    path.arcTo(
        rect = Rect(
            center = center,
            radius = middleRadius
        ).inflate(-arcThickness / 2),
        startAngleDegrees = startAngle + adjustedSweep,
        sweepAngleDegrees = -adjustedSweep,
        forceMoveTo = false
    )

    // Start cap circle
    val startCapCenter = angleToPoint(startAngle, middleRadius)
    path.addArc(
        Rect(center = startCapCenter, radius = capRadius),
        startAngleDegrees = startAngle + 90,
        sweepAngleDegrees = 180f
    )

    path.close()

    drawPath(path, color)
}