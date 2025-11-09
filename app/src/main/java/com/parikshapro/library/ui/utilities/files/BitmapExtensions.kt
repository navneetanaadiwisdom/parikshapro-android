package com.parikshapro.library.ui.utilities.files

import android.graphics.Bitmap
import android.graphics.Matrix


/**
 * Created by Niraj on 10-11-2025
 */
 fun Bitmap.rotate(degrees: Float, flipH: Boolean = false): Bitmap {
    val m = Matrix().apply {
        postRotate(degrees)
        if (flipH) postScale(-1f, 1f)
    }
    return Bitmap.createBitmap(this, 0, 0, width, height, m, true).also {
        if (it != this) recycle()
    }
}

 fun Bitmap.flip(horizontal: Boolean): Bitmap {
    val m = Matrix().apply { postScale(if (horizontal) -1f else 1f, if (horizontal) 1f else -1f) }
    return Bitmap.createBitmap(this, 0, 0, width, height, m, true).also {
        if (it != this) recycle()
    }
}