package com.parikshapro.library.ui.resources.extends.modifier

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import timber.log.Timber

/**
 *Created by Niraj on 3-01-2025
 */
@Composable
fun Modifier.simpleVerticalScrollbar(
    state: ScrollState,
    width: Dp = 4.dp
): Modifier {
    val targetAlpha = if (state.isScrollInProgress) 1f else 0.1f
    val duration = if (state.isScrollInProgress) 150 else 500

    val alpha by animateFloatAsState(
        targetValue = targetAlpha,
        animationSpec = tween(durationMillis = duration), label = "scroll Indicator"
    )

    return drawWithContent {
        drawContent()

        Timber.d("simpleVerticalScrollbar:, ${state.value} : ${state.maxValue} : ${size} : ${state.viewportSize}  ")
        val needDrawScrollbar = state.isScrollInProgress || alpha > 0.0f
//        if (needDrawScrollbar ) {

        if (state.maxValue != 0) {
            val factor = state.viewportSize.toFloat() / this.size.height.toFloat() // 1


//            val elementHeight = this.size.height / state.maxValue
            val scrollbarOffsetY = state.value * (1 + factor)
            val scrollbarHeight = state.viewportSize * factor

            Timber.d("simpleVerticalScrollbar scroll:, ${scrollbarOffsetY}  : ${scrollbarHeight}")

            drawRoundRect(
                cornerRadius = CornerRadius(x = width.div(2).toPx(), y = width.div(2).toPx()),
                color = Color.White,
                topLeft = Offset(this.size.width - width.toPx(), scrollbarOffsetY),
                size = Size(width.toPx(), scrollbarHeight),
                alpha = alpha
            )
        }

//        }
        /* val firstVisibleElementIndex = state.layoutInfo.visibleItemsInfo.firstOrNull()?.index

         // Draw scrollbar if scrolling or if the animation is still running and lazy column has content
         if (needDrawScrollbar && firstVisibleElementIndex != null) {
             val elementHeight = this.size.height / state.layoutInfo.totalItemsCount
             val scrollbarOffsetY = firstVisibleElementIndex * elementHeight
             val scrollbarHeight = state.layoutInfo.visibleItemsInfo.size * elementHeight

             drawRect(
                 color = Color.Red,
                 topLeft = Offset(this.size.width - width.toPx(), scrollbarOffsetY),
                 size = Size(width.toPx(), scrollbarHeight),
                 alpha = alpha
             )
         }*/
    }
}

@Composable
fun Modifier.lazyVerticalScrollbar(
    state: LazyListState,
    width: Dp = 8.dp
): Modifier {
    val targetAlpha = if (state.isScrollInProgress) 1f else 0f
    val duration = if (state.isScrollInProgress) 150 else 500

    val alpha by animateFloatAsState(
        targetValue = targetAlpha,
        animationSpec = tween(durationMillis = duration), label = "scroll Indicator"
    )

    return drawWithContent {
        drawContent()

        val firstVisibleElementIndex = state.layoutInfo.visibleItemsInfo.firstOrNull()?.index
        val needDrawScrollbar = state.isScrollInProgress || alpha > 0.0f

        // Draw scrollbar if scrolling or if the animation is still running and lazy column has content
        if (needDrawScrollbar && firstVisibleElementIndex != null) {
            val elementHeight = this.size.height / state.layoutInfo.totalItemsCount
            val scrollbarOffsetY = firstVisibleElementIndex * elementHeight
            val scrollbarHeight = state.layoutInfo.visibleItemsInfo.size * elementHeight

            drawRect(
                color = Color.Red,
                topLeft = Offset(this.size.width - width.toPx(), scrollbarOffsetY),
                size = Size(width.toPx(), scrollbarHeight),
                alpha = alpha
            )
        }
    }
}