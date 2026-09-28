package com.parikshapro.library.ui.pagesv2.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.drawable.TdResDrawable
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj on 28-09-2026
 */

@Composable
fun SplashV2Page(viewModel: SplashV2ViewModel = hiltViewModel()) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(key1 = true) {
        viewModel.checkAuth()
    }

    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar,
    ) {
        snackbarHostState.showSnackbar(it)
    }

    Box {
        SplashV2Screen()
    }
}

@Composable
fun SplashV2Screen(
    modifier: Modifier = Modifier,
    colorScheme: ColorScheme = MaterialTheme.colorScheme
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                TdResDrawable.surfaceRadialGradient(colorScheme)
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(modifier = Modifier.weight(1f))
            Image(
                painter = painterResource(id = R.drawable.pariksha_pro),
                contentDescription = "Logo tipo Splash Screen",
                modifier = modifier.fillMaxSize(0.6f)
            )
            Spacer(modifier = Modifier.weight(0.6f))
            Text(
                text = "ParikshaPro Library",
                style = TdResTextStyles.h4.merge(
                    other = TextStyle(
                        color = colorScheme.onSurface.copy(alpha = 0.7f),
                        shadow = Shadow(
                            color = colorScheme.surface.copy(0.26f),
                            offset = Offset(0f, 4f),
                            blurRadius = 3f
                        )
                    )
                ),
            )
            Spacer(modifier = Modifier.weight(0.5f))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SplashV2Preview() {
    ParikshaProLibraryTheme {
        SplashV2Screen()
    }
}
