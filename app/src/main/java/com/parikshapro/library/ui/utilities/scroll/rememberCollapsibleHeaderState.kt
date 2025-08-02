package com.parikshapro.library.ui.utilities.scroll

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue


/**
 * Created by Niraj on 02-08-2025
 */
@Composable
fun rememberCollapsibleHeaderState(
    lazyListState: LazyListState,
    snapThresholdPx: Float = 80f,
    estimatedItemHeightPx: Float = 100f
): State<Boolean> {


    val totalScrollPx = remember {
        derivedStateOf {
            lazyListState.firstVisibleItemIndex * estimatedItemHeightPx +
                    lazyListState.firstVisibleItemScrollOffset
        }
    }

    var lastScrollPx by remember { mutableFloatStateOf(0f) }
    var prevScrollPx by remember { mutableFloatStateOf(0f) }
    var isCollapsed by remember { mutableStateOf(false) }
    var isScrollingUp by remember { mutableStateOf(true) }

    LaunchedEffect(totalScrollPx.value) {
        val delta = totalScrollPx.value - lastScrollPx

        // Detect scroll direction change
        if (prevScrollPx > totalScrollPx.value && isScrollingUp) {
            isScrollingUp = false
            lastScrollPx = totalScrollPx.value
        } else if (prevScrollPx < totalScrollPx.value && !isScrollingUp) {
            isScrollingUp = true
            lastScrollPx = totalScrollPx.value
        }

        prevScrollPx = totalScrollPx.value

        when {
            !isCollapsed && delta > snapThresholdPx -> {
                isCollapsed = true
                lastScrollPx = totalScrollPx.value
            }
            isCollapsed && delta < -100f -> {
                isCollapsed = false
                lastScrollPx = totalScrollPx.value
            }
            totalScrollPx.value < 100f -> {
                isCollapsed = false
                if (totalScrollPx.value < 10f) {
                    lastScrollPx = totalScrollPx.value
                }
            }
        }
    }

    return rememberUpdatedState<Boolean>(isCollapsed)
}