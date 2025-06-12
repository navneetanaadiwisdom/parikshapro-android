package com.parikshapro.library.ui.utilities.keyboard

import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.platform.LocalDensity
import timber.log.Timber


/**
 * Created by Niraj on 10/06/2025
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
 fun rememberImeVisible(): State<Boolean> {

    val density = LocalDensity.current
    // Re-evaluate whenever IME insets or density change
    val isImeVisible2 = WindowInsets.ime.getBottom(density) > 0
    val imeBottomPx = WindowInsets.ime.getBottom(LocalDensity.current)
    val imeVisible = WindowInsets.isImeVisible
    Timber.d("rememberImeVisible: ${isImeVisible2}  ${imeVisible} ${imeBottomPx}")
    return rememberUpdatedState(isImeVisible2)
}