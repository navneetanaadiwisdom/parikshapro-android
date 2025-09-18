package com.parikshapro.library.ui.utilities.capture

import android.app.Activity
import android.content.ContentValues
import android.content.Context
import android.graphics.Canvas
import android.graphics.Rect
import android.graphics.pdf.PdfDocument
import android.os.Build
import android.os.Environment
import android.os.Handler
import android.os.Looper
import android.provider.MediaStore
import android.view.Gravity
import android.view.PixelCopy
import android.view.PixelCopy.*
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.FrameLayout
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.unit.Dp
import java.io.File
import java.io.FileOutputStream
import androidx.core.graphics.createBitmap
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.utilities.files.FilesUtilities
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import timber.log.Timber
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

/**
 * Created by Niraj on 15-09-2025
 */


suspend fun capturePreviewToDownload(
    activity: Activity,
    widthInDp: Dp,
    heightInDp: Dp? = null,
    composable: @Composable () -> Unit,
//    file: File,
    fileName: String,
    asPdf: Boolean = false,
    forceLightTheme: Boolean = true,
    stableDelayMs: Long = 120,                 // small wait after pre-draw to let surface settle
    maxPixelCopyAttempts: Int = 3,             // retry PixelCopy a couple times if it grabs background
    pixelCopyRetryDelayMs: Long = 80
): String? = withContext(Dispatchers.Main) {

    val parent = activity.window.decorView as? ViewGroup
        ?: throw IllegalStateException("Activity has no decorView to attach to")

    // make a clean container that will NOT get unexpected padding from decorView

//    val windowWidthPx = activity.resources.displayMetrics.widthPixels
    val parentWidthPx = if (parent.width > 0) {
        parent.width
    } else {
        // fall back to display metrics if parent not laid out yet
        activity.resources.displayMetrics.widthPixels
    }

  /*  Timber.d("#preview parentWidthPx: ${parentWidthPx} ${ parent.width} ${activity.resources.displayMetrics.widthPixels}")
    Timber.d("#preview widthPx: ${widthPx} ")

    val scale = if (widthPx != parentWidthPx) {
        parentWidthPx.toFloat() / widthPx.toFloat()
    } else {
        1f
    }

    Timber.d("#preview scale:${scale}, ${parentWidthPx} ${widthPx} ")

    // scaled pixel width we'll actually render to
    val scaledWidthPx = (widthPx * scale).toInt()*/


//    val widthDp = (widthPx / density)
    (parent as? ViewGroup)?.setPadding(0, 0, 0, 0)

//    parent.setBackgroundColor(android.graphics.Color.CYAN)
    val composeView = ComposeView(activity).apply {
        setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnDetachedFromWindow)
        // ensure view background is white (avoids underlying window showing through)
//        setBackgroundColor(android.graphics.Color.YELLOW)

        setPadding(0, 0, 0, 0)
        fitsSystemWindows = false
        ViewCompat.setOnApplyWindowInsetsListener(this) { _, _ -> WindowInsetsCompat.CONSUMED }

        // ✅ set LayoutParams here with zero margins
        layoutParams = FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT,
            FrameLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            leftMargin = 0
            rightMargin = 0
            topMargin = 0
            bottomMargin = 0
            gravity = Gravity.TOP or Gravity.START
        }
        setContent {
            val density = LocalDensity.current


            val parentWidthDp = with(density) { parentWidthPx.toDp() }
            Timber.d("#preview parentWidthPx: ${parentWidthPx} ${ parent.width} ${activity.resources.displayMetrics.widthPixels}")
            Timber.d("#preview widthInDp: ${widthInDp} ${parentWidthDp} ")

            val scale = if (widthInDp != parentWidthDp) {
                parentWidthDp.div(widthInDp)
            } else {
                1f
            }

            Timber.d("#preview scale:${scale}, ${parentWidthDp} ${widthInDp} ")

            // scaled pixel width we'll actually render to
//            val scaledWidthPx = (widthPx * scale).toInt()

            Timber.d("#preview density: ${density}")
//            val scaledWidthDp = with(density) { scaledWidthPx.toDp() }
//            val widthDp = with(density) { widthPx.toDp() }
//            Timber.d("widthDp: ${widthDp} ${density}");
            if (forceLightTheme) {
                ParikshaProLibraryTheme(
                    darkTheme = false,

                    ) {
                    Surface(
                        modifier = Modifier
                            .requiredWidth(parentWidthDp)
                            .background(color = MaterialTheme.colorScheme.surface),
                        ) {

                        Box(
                            modifier = Modifier
                                .requiredWidth(widthInDp)
                                .scale(scale)
                        ) {
                            composable()
                        }
                    }

                }
            } else {
                Surface(modifier = Modifier.requiredWidth(parentWidthDp)
                    .background(color = MaterialTheme.colorScheme.surface)) {
                    Box(
                        modifier = Modifier
                            .width(widthInDp)
                            .scale(scale)
                    ) {
                        composable()
                    }
                }
            }
        }
    }

//
    parent.addView(composeView)

    try {
        // Measure: width EXACT, height EXACT or UNSPECIFIED (wrap)
        val widthSpec = android.view.View.MeasureSpec.makeMeasureSpec(
            parentWidthPx,
            android.view.View.MeasureSpec.EXACTLY
        )
        val heightSpec =
            android.view.View.MeasureSpec.makeMeasureSpec(
                0,
                android.view.View.MeasureSpec.UNSPECIFIED
            )


        /*
        * val heightSpec = if (heightPx != null) {
            android.view.View.MeasureSpec.makeMeasureSpec(
                heightPx,
                android.view.View.MeasureSpec.EXACTLY
            )
        } else {
            android.view.View.MeasureSpec.makeMeasureSpec(
                0,
                android.view.View.MeasureSpec.UNSPECIFIED
            )
        }
        * */
        composeView.measure(widthSpec, heightSpec)

        val measuredWidth = composeView.measuredWidth
        val measuredHeight = composeView.measuredHeight

        Timber.d("measuredWidth: ${measuredWidth} measuredHeight: ${measuredHeight}")
        composeView.layout(0, 0, measuredWidth, measuredHeight)

        // Wait for a pre-draw (compose prepared at least one frame)
        suspendCancellableCoroutine<Unit> { cont ->
            val listener = object : android.view.ViewTreeObserver.OnPreDrawListener {
                override fun onPreDraw(): Boolean {
                    try {
                        if (composeView.viewTreeObserver.isAlive) composeView.viewTreeObserver.removeOnPreDrawListener(
                            this
                        )
                    } catch (_: Exception) {
                    }
                    if (!cont.isCompleted) cont.resume(Unit)
                    return true
                }
            }
            composeView.viewTreeObserver.addOnPreDrawListener(listener)
            cont.invokeOnCancellation {
                try {
                    if (composeView.viewTreeObserver.isAlive) composeView.viewTreeObserver.removeOnPreDrawListener(
                        listener
                    )
                } catch (_: Exception) {
                }
            }
        }

        // Small stable delay to allow GPU surface to settle (helps avoid background capture)
        if (stableDelayMs > 0) {
            suspendCancellableCoroutine<Unit> { cont ->
                composeView.postDelayed({ if (!cont.isCompleted) cont.resume(Unit) }, stableDelayMs)
                cont.invokeOnCancellation { composeView.removeCallbacks(null) }
            }
        }

        // Defensive check for giant height
        if (measuredHeight > 60_000) throw IllegalStateException("Content too tall (${measuredHeight}px). Use multi-page rendering.")

        // Prepare target bitmap
        val bitmap = createBitmap(measuredWidth, measuredHeight)

        // Try PixelCopy with retries
        var captured = false
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            var attempt = 0
            var lastException: Exception? = null
            while (attempt < maxPixelCopyAttempts && !captured) {
                attempt++
                try {
                    val window = activity.window
                    // use getLocationOnScreen for reliability
                    val loc = IntArray(2)
                    composeView.getLocationOnScreen(loc)
                    val rect = Rect(loc[0], loc[1], loc[0] + measuredWidth, loc[1] + measuredHeight)

                    suspendCancellableCoroutine<Unit> { cont ->
                        composeView.post {
                            val handler = Handler(Looper.getMainLooper())
                            val listener = PixelCopy.OnPixelCopyFinishedListener { copyResult ->
                                if (copyResult == PixelCopy.SUCCESS) {
                                    if (!cont.isCompleted) cont.resume(Unit)
                                } else {
                                    cont.resumeWithException(RuntimeException("PixelCopy failed code $copyResult"))
                                }
                            }
                            try {
                                PixelCopy.request(window, rect, bitmap, listener, handler)
                            } catch (ex: Exception) {
                                cont.resumeWithException(ex)
                            }
                        }
                        cont.invokeOnCancellation { /* no-op */ }
                    }

                    // If we reach here, PixelCopy succeeded
                    captured = true
                } catch (e: Exception) {
                    lastException = e
                    // if not last attempt, wait a bit and retry (allows surface to stabilize)
                    if (attempt < maxPixelCopyAttempts) {
                        suspendCancellableCoroutine<Unit> { cont ->
                            composeView.postDelayed(
                                { if (!cont.isCompleted) cont.resume(Unit) },
                                pixelCopyRetryDelayMs
                            )
                            cont.invokeOnCancellation { composeView.removeCallbacks(null) }
                        }
                    }
                }
            }
            if (!captured) {
                Timber.w(
                    lastException,
                    "PixelCopy failed after $maxPixelCopyAttempts attempts, falling back to software draw"
                )
            }
        }

        if (!captured) {
            // Fallback to software draw
            val previousLayer = composeView.layerType
            try {
                composeView.setLayerType(View.LAYER_TYPE_SOFTWARE, null)
                val canvas = Canvas(bitmap)
                composeView.draw(canvas)
            } finally {
                composeView.setLayerType(previousLayer, null)
            }
        }



        val path = FilesUtilities.saveBitmapToDownloads(activity, bitmap,fileName, asPdf = asPdf, asImage = !asPdf)


        bitmap.recycle()

        Timber.d("PDF saved at: $path")
        path
    } finally {
        try {
            parent.removeView(composeView)
        } catch (_: Exception) {
        }
    }
}


