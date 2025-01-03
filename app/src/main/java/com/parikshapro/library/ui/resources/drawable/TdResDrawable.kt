package com.parikshapro.library.ui.resources.drawable

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.LinearGradientShader
import androidx.compose.ui.graphics.RadialGradientShader
import androidx.compose.ui.graphics.Shader
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.Shadow
import com.parikshapro.library.ui.resources.themes.TdThemeBase
import com.parikshapro.library.ui.resources.values.TdResColors

/**
 * Created by Niraj on 3-01-2025.
 */
object TdResDrawable {


     fun surfaceRadialGradient(

         colorScheme: ColorScheme
     ): ShaderBrush {

         return object: ShaderBrush() {
             override fun createShader(size: Size): Shader {
                 val biggerDimension = maxOf(size.height, size.width)
                 return RadialGradientShader(
                     colors = listOf( colorScheme.surface,
                         colorScheme.background),
                     center =  Offset(size.width / 2f, 0f),//size.center,
                     radius = biggerDimension / 2f,
                     colorStops = listOf(0f, 0.95f)
                 )
             }
         }

         /*object : ShaderBrush() {
             override fun createShader(size: Size): Shader {
                 val biggerDimension = maxOf(size.height, size.width)
                 return RadialGradientShader(
                     colors = listOf( TdThemeBase.colorPrimary50,
                         TdThemeBase.colorPrimary30),
                     center =  Offset(size.width / 2f, 0f),//size.center,
                     radius = biggerDimension / 2f,
                     colorStops = listOf(0f, 0.95f)
                 )
             }
         }*/

    }

    val primaryDarkRadialGradient = object : ShaderBrush() {
        override fun createShader(size: Size): Shader {
            val biggerDimension = maxOf(size.height, size.width)
            return RadialGradientShader(
                colors = listOf( TdThemeBase.colorPrimary50,
                    TdThemeBase.colorPrimary30),
                center =  Offset(size.width / 2f, 0f),//size.center,
                radius = biggerDimension / 2f,
                colorStops = listOf(0f, 0.95f)
            )
        }
    }
    val primaryRadialGradient = object : ShaderBrush() {
        override fun createShader(size: Size): Shader {
            val biggerDimension = maxOf(size.height, size.width)

            return RadialGradientShader(
                colors = listOf( TdThemeBase.colorPrimary60,
                    TdThemeBase.colorPrimary40),
                center =  Offset(size.width / 2f, 0f),//size.center,
                radius = biggerDimension ,
                colorStops = listOf(0f, 0.95f)
            )
        }
    }

    val primaryDialogRadialGradient = object : ShaderBrush() {
        override fun createShader(size: Size): Shader {
            val biggerDimension = maxOf(size.height, size.width)
            return RadialGradientShader(
                colors = listOf( TdThemeBase.colorPrimary60,
                    TdThemeBase.colorPrimaryA2),
                center =  Offset(size.width / 2f, 0f),//size.center,
                radius = biggerDimension ,
                colorStops = listOf(0f, 0.95f)
            )
        }
    }

    val primarySuccessRadialGradient = object : ShaderBrush() {
        override fun createShader(size: Size): Shader {
            val biggerDimension = maxOf(size.height, size.width)
            return RadialGradientShader(
                colors = listOf( TdResColors.StateGreen,
                    TdThemeBase.colorPrimary40),
                center =  Offset(size.width / 2f, size.height/4f),//size.center,
                radius = biggerDimension ,
                colorStops = listOf(0f, 0.55f)
            )
        }
    }

    val primaryFailedRadialGradient = object : ShaderBrush() {
        override fun createShader(size: Size): Shader {
            val biggerDimension = maxOf(size.height, size.width)
            return RadialGradientShader(
                colors = listOf( TdResColors.StateRed,
                    TdThemeBase.colorPrimary40),
                center =  Offset(size.width / 2f, size.height/4f),//size.center,
                radius = biggerDimension ,
                colorStops = listOf(0f, 0.55f)
            )
        }
    }


    val cameraLinearGradient = object : ShaderBrush() {
        override fun createShader(size: Size): Shader {
//            val biggerDimension = maxOf(size.height, size.width)
            return LinearGradientShader(
                colors = listOf( TdResColors.CameraGreen,
                    TdResColors.CameraBlue),
                from =  Offset(size.width * 0.2f, 0f),//size.center,
                to =  Offset(size.width * 0.7f, 1f),
                colorStops = listOf(0f, 0.95f)
            )
        }
    }

    var textShadowNormal =  Shadow(
        color = Color.Black.copy(0.26f),
        offset = Offset(0f, 4f),
        blurRadius = 3f
    )

    val secondaryRadialGradient = object : ShaderBrush() {
        override fun createShader(size: Size): Shader {
            val biggerDimension = maxOf(size.height, size.width)
            return RadialGradientShader(
                colors = listOf( TdThemeBase.colorSecondary70,
                    TdThemeBase.colorSecondary30),
                center =  Offset(size.width / 2f, 0f),//size.center,
                radius = biggerDimension / 2f,
                colorStops = listOf(0f, 0.95f)
            )
        }
    }

    val secondaryButtonLinearGradient = object : ShaderBrush() {
        override fun createShader(size: Size): Shader {
            val biggerDimension = maxOf(size.height, size.width)
            return LinearGradientShader(
                colors = listOf( TdThemeBase.colorSecondary90,
                    TdThemeBase.colorSecondary50),
                from = Offset(0f, 0f),
                to = Offset(0f, size.height),
                colorStops = listOf(0f, 1f)
            )
        }
    }

    val secondaryTabLinearGradient = object : ShaderBrush() {
        override fun createShader(size: Size): Shader {
            val biggerDimension = maxOf(size.height, size.width)
            return LinearGradientShader(
                colors = listOf( TdThemeBase.colorSecondary99,
                    TdThemeBase.colorSecondary40),
                from = Offset(0f, 0f),
                to = Offset(0f, size.height),
                colorStops = listOf(0f, 1f)
            )
        }
    }

    val secondaryProgressLinearGradient = object : ShaderBrush() {
        override fun createShader(size: Size): Shader {
            val biggerDimension = maxOf(size.height, size.width)
            return LinearGradientShader(
                colors = listOf( TdThemeBase.colorSecondary,
                    TdThemeBase.colorSecondary70),
                from = Offset(0f, 0f),
                to = Offset(size.width, 0f),
                colorStops = listOf(0f, 1f)
            )
        }
    }

    val starsRadialGradient = object : ShaderBrush() {
        override fun createShader(size: Size): Shader {
            val biggerDimension = maxOf(size.height, size.width)
            return RadialGradientShader(
                colors = listOf( TdResColors.ParikshaProGreen40,
                    TdThemeBase.colorPrimary),
                center =  Offset(size.width / 2f, size.height/5f),//size.center,
                radius = biggerDimension ,
                colorStops = listOf(0f, 0.65f)
            )
        }
    }

    val mainTabPrimaryRadialGradient = object : ShaderBrush() {
        override fun createShader(size: Size): Shader {
            val biggerDimension = maxOf(size.height, size.width)
            return RadialGradientShader(
                colors = listOf( TdThemeBase.colorPrimary90,
                    TdThemeBase.colorPrimary50),
                center =  Offset(size.width / 2f, 0f),//size.center,
                radius = biggerDimension ,
                colorStops = listOf(0f, 0.95f)
            )
        }
    }


}