package com.parikshapro.library.ui.resources.themes

import android.app.Activity
import android.content.res.Configuration
import android.os.Build
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.core.util.Consumer
import androidx.core.view.WindowCompat
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.distinctUntilChanged


/**
 * Created by Niraj on 2/01/2025
 */

object TdThemeM3 {


    /**
     * The default light scrim, as defined by androidx and the platform:
     * https://cs.android.com/androidx/platform/frameworks/support/+/androidx-main:activity/activity/src/main/java/androidx/activity/EdgeToEdge.kt;l=35-38;drc=27e7d52e8604a080133e8b842db10c89b4482598
     */
    val lightScrim = android.graphics.Color.argb(0xe6, 0xFF, 0xFF, 0xFF)

    /**
     * The default dark scrim, as defined by androidx and the platform:
     * https://cs.android.com/androidx/platform/frameworks/support/+/androidx-main:activity/activity/src/main/java/androidx/activity/EdgeToEdge.kt;l=40-44;drc=27e7d52e8604a080133e8b842db10c89b4482598
     */
    val darkScrim = android.graphics.Color.argb(0x80, 0x1b, 0x1b, 0x1b)


    val LightColorScheme = lightColorScheme(
        primary = TdThemeBase.colorPrimary40,
        onPrimary = Color.White,
        primaryContainer =TdThemeBase.colorPrimary90,
        onPrimaryContainer =TdThemeBase.colorPrimary10,
        secondary = TdThemeBase.colorSecondary40,
        onSecondary = Color.White,
        secondaryContainer =TdThemeBase.colorSecondary90,
        onSecondaryContainer =TdThemeBase.colorSecondary10,
        tertiary = TdThemeBase.colorTertiary60,
        onTertiary = TdThemeBase.colorTertiary20,
        tertiaryContainer = TdThemeBase.colorTertiary90,
        onTertiaryContainer = TdThemeBase.colorTertiary10,
        error = TdResColors.StateErrorRed,
        onError = Color.White,
        errorContainer = TdResColors.StateErrorRed90,
        onErrorContainer = TdResColors.StateErrorRed10,
        background = TdResColors.lightBackgroundColor,
        onBackground = TdResColors.darkBackgroundColor,
        surface = TdResColors.lightSurfaceColor,
        onSurface = TdResColors.darkSurfaceColor,
//        surfaceVariant =TdThemeBase.colorPrimaryGray90,
//        onSurfaceVariant =TdThemeBase.colorPrimaryGray30,
//        inverseSurface = DarkPurpleGray20,
//        inverseOnSurface = DarkPurpleGray95,
        outline =Color.Black.copy(alpha = 0.12f),

    )


    val DarkColorScheme = darkColorScheme(
        primary =TdThemeBase.colorPrimary60,
        onPrimary =TdThemeBase.colorPrimary20,
        primaryContainer =TdThemeBase.colorPrimary30,
        onPrimaryContainer =TdThemeBase.colorPrimary90,
        secondary = TdThemeBase.colorSecondary80,
        onSecondary = TdThemeBase.colorSecondary20,
        secondaryContainer = TdThemeBase.colorSecondary30,
        onSecondaryContainer = TdThemeBase.colorSecondary90,
        tertiary =TdThemeBase.colorTertiary80,
        onTertiary =TdThemeBase.colorTertiary20,
        tertiaryContainer =TdThemeBase.colorTertiary30,
        onTertiaryContainer =TdThemeBase.colorTertiary90,
        error = TdResColors.StateErrorRed80,
        onError = Color.White,
        errorContainer = TdResColors.StateErrorRed,
        onErrorContainer = TdResColors.StateErrorRed90,

//        error = Red80,
//        onError = Red20,
//        errorContainer = Red30,
//        onErrorContainer = Red90,

        background = TdResColors.darkBackgroundColor,
        onBackground = TdResColors.lightBackgroundColor,
        surface = TdResColors.darkSurfaceColor,
        onSurface = TdResColors.lightSurfaceColor,


//        surfaceVariant =TdThemeBase.colorPrimaryGray30,
//        onSurfaceVariant =TdThemeBase.colorPrimaryGray80,
//        inverseSurface = DarkPurpleGray90,
//        inverseOnSurface = DarkPurpleGray10,
        outline =Color.White.copy(alpha = 0.3f),
    )

    val m3Typography = Typography(

        headlineSmall = TdResTextStyles.h5.merge(
            other = TextStyle(
                lineHeight = TdResDimens.sp16,
                letterSpacing = TdResDimens.sp0_8,
            )
        ),

        headlineMedium = TdResTextStyles.h3.merge(
            other = TextStyle(
                lineHeight = TdResDimens.sp22,
                letterSpacing = TdResDimens.sp0_4,
            )
        ),

        headlineLarge = TdResTextStyles.h1.merge(
            other = TextStyle(
                lineHeight = TdResDimens.sp36,
                letterSpacing = TdResDimens.sp0_4,
            )
        ),

        bodyLarge = TdResTextStyles.p1.merge(
            other = TextStyle(
                lineHeight = TdResDimens.sp22,
                letterSpacing = TdResDimens.sp0_6,
            )
        ),

        titleLarge = TdResTextStyles.h4.merge(
            other = TextStyle(
                lineHeight = TdResDimens.sp20,
                letterSpacing = TdResDimens.sp0_0,
            )
        ),


        labelSmall = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Medium,
            fontSize = 11.sp,
            lineHeight = 16.sp,
            letterSpacing = 0.5.sp
        )
    )


}


//
//@Composable
//fun ParikshaProM3Theme(
//    darkTheme: Boolean = isSystemInDarkTheme(),
//    dynamicColor: Boolean = false,
//    content: @Composable () -> Unit
//) {
////    val colorScheme = when {
////        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
////            val context = LocalContext.current
////            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
////        }
////
////        darkTheme -> {
////            Log.i("Theme", "DarkMode is On")
////            TdThemeM3.DarkColorScheme
////        }
////        else -> TdThemeM3.DarkColorScheme
////    }
//
//    val colorScheme = when {
//
//        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
//            val context = LocalContext.current
//            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
//        }
//
//
//        darkTheme -> {
//            Log.i("Theme", "DarkMode is On")
//            TdThemeM3.DarkColorScheme
//        }
//
////        else -> if (darkTheme) DarkDefaultColorScheme else LightDefaultColorScheme
//        else -> TdThemeM3.LightColorScheme
//    }
//
////    val systemUiController = rememberSystemUiController()
////    val useDarkIcons = !isSystemInDarkTheme()
//
//    /*val view = LocalView.current
//    if (!view.isInEditMode) {
//
//        SideEffect {
//            val window = (view.context as Activity).window
//            window.statusBarColor = Color.Transparent.toArgb()
//            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = darkTheme
//        }
//    }*/
//
//    /*   SideEffect {
//   //        systemUiController.isSystemBarsVisible = false
//           systemUiController.setSystemBarsColor(
//               color = Color.Transparent,
//               darkIcons = useDarkIcons
//           )
//       }*/
//
//    MaterialTheme(
//        colorScheme = colorScheme,
//        typography = TdThemeM3.m3Typography,
//        content = content,
//
//
//        )
//
//}


/**
 * Class for the system theme settings.
 * This wrapping class allows us to combine all the changes and prevent unnecessary recompositions.
 */
data class ThemeSettings(
    val darkTheme: Boolean,
//    val androidTheme: Boolean,
//    val disableDynamicTheming: Boolean,
)
