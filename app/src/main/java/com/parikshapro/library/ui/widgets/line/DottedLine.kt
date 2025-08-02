package com.parikshapro.library.ui.widgets.line

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.unit.dp


/**
 * Created by Niraj on 3/07/2025
 */
@Composable
fun DottedLine(modifier: Modifier =  Modifier, lineColor: Color = MaterialTheme.colorScheme.onSurface, dash: Float = 10f) {
    val pathEffect = PathEffect.dashPathEffect(floatArrayOf(dash, dash), 0f)

    Canvas( modifier
//                    .padding(horizontal = 20.dp)
            .height(1.dp)
    ) {

        drawLine(
            color = lineColor,


//                        brush = Brush.linearGradient(
//                        Pair(0f, Color.White.copy(alpha = 0f)),
//                        Pair(0.5f, Color.White.copy(alpha = 1f)),
//                        Pair(1f, Color.White.copy(alpha = 0f))
//                    ),
            strokeWidth = size.height,
//                    color = Color.White,
            start = Offset(0f, 0f),
            end = Offset(size.width, 0f),
            pathEffect = pathEffect
        )
    }
}