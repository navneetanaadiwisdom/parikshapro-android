package com.parikshapro.library.ui.resources.extends.modifier

import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.parikshapro.library.ui.resources.values.TdResDimens

/**
 * Created by Niraj on 03-01-2025.
 */

fun Modifier.gradientBorder(colors: List<Color>) {
    this.border(
        brush = Brush.verticalGradient(
            listOf(
                Color.White.copy(alpha = 0.1f),
                Color.White.copy(alpha = 0.3f),
            ),
        ),

            width = TdResDimens.dp1,
            shape = RoundedCornerShape(
                topStart = TdResDimens.dp32, topEnd = TdResDimens.dp32,
                bottomStart = TdResDimens.dp16, bottomEnd = TdResDimens.dp16
            )
        )

}
