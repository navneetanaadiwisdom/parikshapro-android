package com.parikshapro.library.ui.resources.extends.modifier

import android.graphics.BlurMaskFilter
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Created by Niraj on 03-01-2025.
 */

fun Modifier.drawBoxShadow(
    color: Color,

    shape: Shape,
//    alpha: Float = 0.2f,
//    borderRadius: Dp = 0.dp,
    blur: Dp = 20.dp,
    spread: Dp = 0.dp,
    offsetY: Dp = 0.dp,
    offsetX: Dp = 0.dp
) = this.drawBehind {

    val width = size.width + spread.toPx() * 2 + blur.toPx() * 2
    val height = size.height + spread.toPx() * 2 + blur.toPx() * 2

    val boundOffsetX =
        offsetX.toPx()  - size.width/2 -2*( spread.toPx() + blur.toPx())
    val boundOffsetY =
        offsetY.toPx()  - size.height/2 -2*( spread.toPx() + blur.toPx())

    val shadowedSize = Size(width, height )

    //    Timber.d("init innerShadow  : : $width,  $height,  ${spread.toPx()}")
    val rect = Rect(Offset(boundOffsetX, boundOffsetY), shadowedSize.times(2f))
//    val rect = Rect(Offset.Zero, shadowedSize.times(2f))
//    val rectSpread = Rect(Offset(spread.toPx(), spread.toPx()) , size)
    val paint = Paint().apply {
        this.color = Color.Red
        this.isAntiAlias = true

    }

    val shadowedOutline = shape.createOutline(shadowedSize, layoutDirection, this)
    val outline = shape.createOutline(size, layoutDirection, this)



    drawIntoCanvas { canvas ->
//        canvas.translate( - spread.toPx() , - spread.toPx())
        canvas.saveLayer(rect, paint)
//        canvas.saveLayer(rectSpread, paint)
//        canvas.drawOutline(outline, paint)
//        canvas.drawOutline(shadowOutline, paint)
//        paint.color = Color.Blue
        val frameworkPaint = paint.asFrameworkPaint()
//        frameworkPaint.xfermode = PorterDuffXfermode(PorterDuff.Mode.DST_OUT)

        if (blur.toPx() > 0) {
            frameworkPaint.maskFilter = BlurMaskFilter(blur.toPx(), BlurMaskFilter.Blur.NORMAL)
        }

        frameworkPaint.color = color.toArgb()
//        paint.color = Color.Black

        val spreadOffsetX =
            offsetX.toPx() - spread.toPx() - blur.toPx()//+ if (offsetX.toPx() < 0) -spread.toPx() else spread.toPx()
        val spreadOffsetY =
            offsetY.toPx()- spread.toPx() - blur.toPx() //if (offsetY.toPx() < 0) -spread.toPx() else spread.toPx()
//        canvas.translate(spreadOffsetX, spreadOffsetY)

        /*val shadowPath = Path().apply {
            shadowedOutline
            Offset(spreadOffsetX, spreadOffsetY)
        }*/


//        val painte = canvas.nativeCanvas.drawFilter
//        painte.setMaskFilter(BlurMaskFilter(blur.toPx(), BlurMaskFilter.Blur.NORMAL))
       /*canvas.drawPath(
            shadowPath, paint
        )*/

        canvas.translate(spreadOffsetX, spreadOffsetY)
        canvas.drawOutline(shadowedOutline, paint)
        canvas.restore()
    }

}


fun Modifier.drawColoredShadow(
    color: Color,
//    alpha: Float = 0.2f,
    borderRadius: Dp = 0.dp,
    shadowRadius: Dp = 20.dp,
    spread: Dp = 0.dp,
    offsetY: Dp = 0.dp,
    offsetX: Dp = 0.dp
) = this.drawBehind {
//    Color.
//    val transparentColor = color.copy(alpha = 0.0f)
//        .toArgb()//android.graphics.Color.toArgb(color.copy(alpha = 0.0f).value.toLong())
//    val shadowColor = color.copy(alpha = alpha)
//        .toArgb()//android.graphics.Color.toArgb(color.copy(alpha = alpha).value.toLong())
    this.drawIntoCanvas {
        val paint = Paint()
        val frameworkPaint = paint.asFrameworkPaint()
        if (shadowRadius != 0.dp) {
            frameworkPaint.maskFilter =
                (BlurMaskFilter(shadowRadius.toPx(), BlurMaskFilter.Blur.NORMAL))
        }
        frameworkPaint.color = color.toArgb()

//        frameworkPaint.color = transparentColor

        val leftPixel = offsetX.toPx() - spread.toPx()
        val topPixel = offsetY.toPx() - spread.toPx()
        val rightPixel = size.width + leftPixel + spread.toPx() * 2
        val bottomPixel = size.height + topPixel + spread.toPx() * 2
//
//        frameworkPaint.setShadowLayer(
//            shadowRadius.toPx(),
//            leftPixel,
//            topPixel,
//            shadowColor
//        )

        it.drawRoundRect(
            leftPixel,
            topPixel,
            rightPixel,
            bottomPixel,
            borderRadius.toPx(),
            borderRadius.toPx(),
            paint
        )
    }
}

fun Modifier.drawAlphaBackdrop(
    color: Color,
    alpha: Float = 0.2f,
    borderRadius: Dp = 0.dp,
//    shadowRadius: Dp = 20.dp,
    spread: Dp = 0.dp,
    offsetY: Dp = 0.dp,
    offsetX: Dp = 0.dp
) = this.drawBehind {
//    Color.
    val transparentColor = color.copy(alpha = 0.0f)
        .toArgb()//android.graphics.Color.toArgb(color.copy(alpha = 0.0f).value.toLong())
    val shadowColor = color.copy(alpha = alpha)
        .toArgb()//android.graphics.Color.toArgb(color.copy(alpha = alpha).value.toLong())
    this.drawIntoCanvas {
        val paint = Paint()
        val frameworkPaint = paint.asFrameworkPaint()
        frameworkPaint.color = color.toArgb()
        val leftPixel = offsetX.toPx() - spread.toPx()
        val topPixel = offsetY.toPx() - spread.toPx()
        val rightPixel = size.width + leftPixel + spread.toPx() * 2
        val bottomPixel = size.height + topPixel + spread.toPx() * 2
        it.drawRoundRect(
            leftPixel,
            topPixel,
            rightPixel,
            bottomPixel,
            borderRadius.toPx(),
            borderRadius.toPx(),
            paint
        )
    }


}

fun Modifier.innerShadow(
    shape: Shape,
    color: Color = Color.Black,
    blur: Dp = 4.dp,
    offsetY: Dp = 0.dp,
    offsetX: Dp = 0.dp,
    spread: Dp = 0.dp
) = drawWithContent {



//    val sizeCalc = size.copy(width =  Size.)

    val width = size.width - spread.toPx() * 2
    val height = size.height - spread.toPx() * 2
//    val spreadedSize = Size(width , height)
    val shadowedSize = Size(width - blur.toPx() * 2, height - blur.toPx() * 2)

//    Timber.d("init innerShadow  : : $width,  $height,  ${spread.toPx()}")
    val rect = Rect(Offset.Zero, size)
//    val rectSpread = Rect(Offset(spread.toPx(), spread.toPx()) , size)
    val paint = Paint().apply {
        this.color = color
        this.isAntiAlias = true
    }

    val shadowedOutline = shape.createOutline(shadowedSize, layoutDirection, this)
    val outline = shape.createOutline(size, layoutDirection, this)


    drawIntoCanvas { canvas ->
//        canvas.translate( - spread.toPx() , - spread.toPx())
        canvas.saveLayer(rect, paint)
//        canvas.saveLayer(rectSpread, paint)
        canvas.drawOutline(outline, paint)
//        canvas.drawOutline(shadowOutline, paint)

        val frameworkPaint = paint.asFrameworkPaint()
        frameworkPaint.xfermode = PorterDuffXfermode(PorterDuff.Mode.DST_OUT)

        if (blur.toPx() > 0) {
            frameworkPaint.maskFilter = BlurMaskFilter(blur.toPx(), BlurMaskFilter.Blur.NORMAL)
        }

        paint.color = Color.Black

        val spreadOffsetX =
            offsetX.toPx() + spread.toPx() + blur.toPx()//+ if (offsetX.toPx() < 0) -spread.toPx() else spread.toPx()
        val spreadOffsetY =
            offsetY.toPx() + spread.toPx() + blur.toPx() //if (offsetY.toPx() < 0) -spread.toPx() else spread.toPx()
        canvas.translate(spreadOffsetX, spreadOffsetY)

//        canvas.translate(spreadOffsetX, spreadOffsetY)
        canvas.drawOutline(shadowedOutline, paint)
        canvas.restore()
    }
    drawContent()
}

fun Modifier.innerShadowImage(
    shape: Shape,
    color: Color = Color.Black,
    blur: Dp = 4.dp,
    offsetY: Dp = 0.dp,
    offsetX: Dp = 0.dp,
    spread: Dp = 0.dp
) = drawWithContent {



//    val sizeCalc = size.copy(width =  Size.)

    val width = size.width - spread.toPx() * 2
    val height = size.height - spread.toPx() * 2
//    val spreadedSize = Size(width , height)
    val shadowedSize = Size(width - blur.toPx() * 2, height - blur.toPx() * 2)

//    Timber.d("init innerShadow  : : $width,  $height,  ${spread.toPx()}")
    val rect = Rect(Offset.Zero, size)
//    val rectSpread = Rect(Offset(spread.toPx(), spread.toPx()) , size)
    val paint = Paint().apply {
        this.color = color
        this.isAntiAlias = true
    }

    val shadowedOutline = shape.createOutline(shadowedSize, layoutDirection, this)
    val outline = shape.createOutline(size, layoutDirection, this)

    drawContent()
    drawIntoCanvas { canvas ->
//        canvas.translate( - spread.toPx() , - spread.toPx())
        canvas.saveLayer(rect, paint)
//        canvas.saveLayer(rectSpread, paint)
        canvas.drawOutline(outline, paint)
//        canvas.drawOutline(shadowOutline, paint)

        val frameworkPaint = paint.asFrameworkPaint()
        frameworkPaint.xfermode = PorterDuffXfermode(PorterDuff.Mode.DST_OUT)

        if (blur.toPx() > 0) {
            frameworkPaint.maskFilter = BlurMaskFilter(blur.toPx(), BlurMaskFilter.Blur.NORMAL)
        }

        paint.color = Color.Black

        val spreadOffsetX =
            offsetX.toPx() + spread.toPx() + blur.toPx()//+ if (offsetX.toPx() < 0) -spread.toPx() else spread.toPx()
        val spreadOffsetY =
            offsetY.toPx() + spread.toPx() + blur.toPx() //if (offsetY.toPx() < 0) -spread.toPx() else spread.toPx()
        canvas.translate(spreadOffsetX, spreadOffsetY)

//        canvas.translate(spreadOffsetX, spreadOffsetY)
        canvas.drawOutline(shadowedOutline, paint)
        canvas.restore()
    }
}

/*
fun Modifier.innerShadow(
shape: Shape,
color: Color = Color.Black,
blur: Dp = 4.dp,
offsetY: Dp = 1.dp,
offsetX: Dp = 1.dp,
spread: Dp = 0.dp
) = drawWithContent {

drawContent()

val rect = Rect(Offset.Zero, size)
val paint = Paint().apply {
this.color = color
this.isAntiAlias = true
}

val shadowOutline = shape.createOutline(size, layoutDirection, this)

drawIntoCanvas { canvas ->

canvas.saveLayer(rect, paint)
canvas.drawOutline(shadowOutline, paint)

val frameworkPaint = paint.asFrameworkPaint()
frameworkPaint.xfermode = PorterDuffXfermode(PorterDuff.Mode.DST_OUT)

if (blur.toPx() > 0) {
frameworkPaint.maskFilter = BlurMaskFilter(blur.toPx(), BlurMaskFilter.Blur.NORMAL)
}

paint.color = Color.Black

val spreadOffsetX =
offsetX.toPx() + if (offsetX.toPx() < 0) -spread.toPx() else spread.toPx()
val spreadOffsetY =
offsetY.toPx() + if (offsetY.toPx() < 0) -spread.toPx() else spread.toPx()

canvas.translate(spreadOffsetX, spreadOffsetY)
canvas.drawOutline(shadowOutline, paint)
canvas.restore()
}
}
*/

/**
fun Modifier.innerShadow(
shape: Shape,
color: Color = Color.Black,
blur: Dp = 4.dp,
offsetY: Dp = 1.dp,
offsetX: Dp = 1.dp,
spread: Dp = 0.dp
) = drawWithContent {

drawContent()

val rect = Rect(Offset.Zero, size)
val paint = Paint().apply {
this.color = color
this.isAntiAlias = true
}

val shadowOutline = shape.createOutline(size, layoutDirection, this)

drawIntoCanvas { canvas ->

canvas.saveLayer(rect, paint)
canvas.drawOutline(shadowOutline, paint)

val frameworkPaint = paint.asFrameworkPaint()
frameworkPaint.xfermode = PorterDuffXfermode(PorterDuff.Mode.DST_OUT)

if (blur.toPx() > 0) {
frameworkPaint.maskFilter = BlurMaskFilter(blur.toPx(), BlurMaskFilter.Blur.NORMAL)
}

paint.color = Color.Black

val spreadOffsetX =
offsetX.toPx() + if (offsetX.toPx() < 0) -spread.toPx() else spread.toPx()
val spreadOffsetY =
offsetY.toPx() + if (offsetY.toPx() < 0) -spread.toPx() else spread.toPx()

canvas.translate(spreadOffsetX, spreadOffsetY)
canvas.drawOutline(shadowOutline, paint)
canvas.restore()
}
}
 */