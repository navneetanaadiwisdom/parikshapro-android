package com.parikshapro.library.ui.pages.splash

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.drawable.TdResDrawable
import com.parikshapro.library.ui.resources.themes.ParikshaProM3Theme
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import de.palm.composestateevents.EventEffect
import kotlinx.coroutines.delay

/**
 * Created by Niraj on 3-01-2025.
 */

@Composable
fun SplashPage(viewModel: SplashViewModel = hiltViewModel()) {
//    val systemUiController = rememberSystemUiController()
////    if(darkTheme){
//        systemUiController.setSystemBarsColor(
//            color = Color.Transparent
//        )

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(key1 = true) {
        /*scaleAnimation.animateTo(
            targetValue = 0.5F,
            animationSpec = tween(
                durationMillis = durationMillisAnimation,
                easing = {
                    OvershootInterpolator(3F).getInterpolation(it)
                }
            )
        )*/

        viewModel.checkAuth()

//        navController.navigate(NavDirectionsApp.HomePage.route)

        /*navController.navigate(route = DestinationScreen.MainScreenDest.route) {
            popUpTo(route = DestinationScreen.SplashScreenDest.route) {
                inclusive = true
            }
        }*/
    }

    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    Box(){
        SplashScreen()

    }


}


@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    colorScheme: ColorScheme = MaterialTheme.colorScheme
//    imagePainter: Painter,
//    scaleAnimation: Animatable<Float, AnimationVector1D>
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
            /*Image(
                painter = imagePainter,
                contentDescription = "Logotipo Splash Screen",
                modifier = modifier
                    .size(400.dp)
                    .scale(scale = scaleAnimation.value),
            )*/
            Spacer(modifier = Modifier.weight(1f))
            Image(
                painter = painterResource(id = R.drawable.pariksha_pro),
                contentDescription = "Logo tipo Splash Screen",
                modifier = modifier
                    .fillMaxSize(0.6f)
//                    .scale(scale = scaleAnimation.value),
            )
            Spacer(modifier = Modifier.weight(0.6f))
            Text(
                text = "Pariksha Pro Library",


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
fun SplashPreview() {
    ParikshaProM3Theme {
        SplashScreen()
    }
}