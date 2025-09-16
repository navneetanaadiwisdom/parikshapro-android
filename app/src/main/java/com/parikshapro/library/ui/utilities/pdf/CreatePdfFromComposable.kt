package com.parikshapro.library.ui.utilities.pdf

import android.app.Activity
import android.app.Dialog
import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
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
import android.view.WindowManager
import android.widget.FrameLayout
import androidx.activity.ComponentActivity
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.unit.dp
import java.io.File
import java.io.FileOutputStream
import androidx.core.graphics.createBitmap
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.marginBottom
import androidx.core.view.marginEnd
import androidx.core.view.marginStart
import androidx.core.view.marginTop
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import timber.log.Timber
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

/**
 * Created by Niraj on 15-09-2025
 */


suspend fun createPdfAndSaveToDownloads(
    activity: Activity,
    widthPx: Int,
    heightPx: Int? = null,
    composable: @Composable () -> Unit,
//    file: File,
    fileName: String,
    forceLightTheme: Boolean = true,
    stableDelayMs: Long = 120,                 // small wait after pre-draw to let surface settle
    maxPixelCopyAttempts: Int = 3,             // retry PixelCopy a couple times if it grabs background
    pixelCopyRetryDelayMs: Long = 80
): String? = withContext(Dispatchers.Main) {

    val parent = activity.window.decorView as? ViewGroup
        ?: throw IllegalStateException("Activity has no decorView to attach to")

    // make a clean container that will NOT get unexpected padding from decorView
    /* val container = FrameLayout(activity).apply {
         // absolutely no padding/margins
         setPadding(0, 0, 0, 0)
         clipToPadding = false

         // consume window insets so children aren't pushed by system bars
         ViewCompat.setOnApplyWindowInsetsListener(this) { _, _ -> WindowInsetsCompat.CONSUMED }

         // defensive: ensure no default layout params margins will be applied
         layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
             ViewGroup.LayoutParams.WRAP_CONTENT)
     }*/

// Convert px -> dp for constraining the composable width inside setContent
//    val density = activity.resources.displayMetrics.density
    // 1) compute device window width and scale factor
//    val windowWidthPx = activity.resources.displayMetrics.widthPixels
    val parentWidthPx = if (parent.width > 0) {
        parent.width
    } else {
        // fall back to display metrics if parent not laid out yet
        activity.resources.displayMetrics.widthPixels
    }
    val scale = if (widthPx != parentWidthPx) {
        parentWidthPx.toFloat() / widthPx.toFloat()
    } else {
        1f
    }
    // scaled pixel width we'll actually render to
    val scaledWidthPx = (widthPx * scale).toInt()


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
//        layoutParams = ViewGroup.MarginLayoutParams(
//            marginEnd =0,
//            marginStart=0,
//            marginTop=0,
//            marginBottom = 0
//        )
//        ViewCompat.setOnApplyWindowInsetsListener(this) { _, _ -> WindowInsetsCompat.CONSUMED }


        setContent {
            val density = LocalDensity.current
            val scaledWidthDp = with(density) { scaledWidthPx.toDp() }
            val parentWidthDp = with(density) { parentWidthPx.toDp() }
            val widthDp = with(density) { widthPx.toDp() }
            Timber.d("widthDp: ${widthDp} ${density}");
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
                                .requiredWidth(widthDp)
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
                            .width(widthDp)
                            .scale(scale)
                    ) {
                        composable()
                    }
                }
            }
        }
    }

// Add to decor view with exact width; height wrap or exact
    /*val lp = FrameLayout.LayoutParams(
        widthPx,
        heightPx ?: FrameLayout.LayoutParams.WRAP_CONTENT,

    ).apply {
        leftMargin = 0
        rightMargin = 0
        topMargin = 0
        bottomMargin = 0
        gravity = Gravity.TOP or Gravity.START
    }*/
    parent.addView(composeView)

    try {
        // Measure: width EXACT, height EXACT or UNSPECIFIED (wrap)
        val widthSpec = android.view.View.MeasureSpec.makeMeasureSpec(
            widthPx,
            android.view.View.MeasureSpec.EXACTLY
        )
        val heightSpec = if (heightPx != null) {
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

        // Build PDF page
        val pdf = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(bitmap.width, bitmap.height, 1).create()
        val page = pdf.startPage(pageInfo)
        page.canvas.drawBitmap(bitmap, 0f, 0f, null)
        pdf.finishPage(page)

        // Save
        val path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            savePdfToDownloadsApi29Plus(activity, fileName, pdf)
        } else {
            savePdfToDownloadsLegacy(fileName, pdf)
        }
        pdf.close()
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


suspend fun createPdfAndSaveToDownloads2(
    activity: Activity,
    widthPx: Int,
    heightPx: Int? = null,
    composable: @Composable () -> Unit,
//    file: File,
    fileName: String,
    forceLightTheme: Boolean = true
): String? {
    return withContext(Dispatchers.Main) {
        val parent = activity.window.decorView as? ViewGroup
            ?: throw IllegalStateException("Activity has no decorView to attach to")

        val composeView = ComposeView(activity).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnDetachedFromWindow)
            // wrap theme if needed
            setContent {
                if (forceLightTheme) {
                    ParikshaProLibraryTheme(
                        darkTheme = false
                    ) {
                        composable()
                    }
                } else {
                    composable()
                }
            }
        }

        val lp = FrameLayout.LayoutParams(
            widthPx,
            heightPx ?: FrameLayout.LayoutParams.WRAP_CONTENT
        )
        parent.addView(composeView, lp)

        try {
            // measure & layout
            val wSpec = android.view.View.MeasureSpec.makeMeasureSpec(
                widthPx,
                android.view.View.MeasureSpec.EXACTLY
            )
//            val hSpec = android.view.View.MeasureSpec.makeMeasureSpec(heightPx, android.view.View.MeasureSpec.EXACTLY)
            val hSpec = if (heightPx != null) {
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

            composeView.measure(wSpec, hSpec)

            val measuredWidth = composeView.measuredWidth
            val measuredHeight = composeView.measuredHeight

            composeView.layout(0, 0, measuredWidth, measuredHeight)

            // wait for first composition/draw
            suspendCancellableCoroutine<Unit> { cont ->
                val listener = object : android.view.ViewTreeObserver.OnPreDrawListener {
                    override fun onPreDraw(): Boolean {
                        if (composeView.viewTreeObserver.isAlive) {
                            composeView.viewTreeObserver.removeOnPreDrawListener(this)
                        }
                        if (!cont.isCompleted) cont.resume(Unit)
                        return true
                    }
                }
                composeView.viewTreeObserver.addOnPreDrawListener(listener)
                cont.invokeOnCancellation {
                    if (composeView.viewTreeObserver.isAlive) {
                        try {
                            composeView.viewTreeObserver.removeOnPreDrawListener(listener)
                        } catch (_: Exception) {
                        }
                    }
                }
            }

            // Be careful: very tall measuredHeight may OOM when creating bitmap.
            if (measuredHeight > 50_000) {
                // defensive guard: you can either cap height or switch to multi-page rendering
                throw IllegalStateException("Content too tall to render as single bitmap (${measuredHeight}px). Use multi-page rendering.")
            }

            // Create a software bitmap target
            val bitmap = createBitmap(measuredWidth, measuredHeight)

            // Capture pixels: prefer PixelCopy (safe for hardware views)
            var captured = false
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                try {
                    val window: Window = activity.window
                    val location = IntArray(2)
                    composeView.getLocationInWindow(location)
                    val rect = Rect(
                        location[0],
                        location[1],
                        location[0] + composeView.width,
                        location[1] + composeView.height
                    )

                    suspendCancellableCoroutine<Unit> { cont ->
                        val handler = Handler(Looper.getMainLooper())
                        val listener = OnPixelCopyFinishedListener { copyResult ->
                            if (copyResult == SUCCESS) {
                                if (!cont.isCompleted) cont.resume(Unit)
                            } else {
                                cont.resumeWithException(RuntimeException("PixelCopy failed with code $copyResult"))
                            }
                        }
                        // PixelCopy requires a hardware-backed window; this copies into our bitmap
                        request(window, rect, bitmap, listener, handler)
                        cont.invokeOnCancellation {
                            // There's no direct cancellation token for PixelCopy, but we can just ignore
                        }
                    }
                    captured = true
                } catch (e: Exception) {
                    // fallback to software draw below
                    captured = false
                }
            }

            if (!captured) {

                Timber.d("Capture 2 ")
                // Fallback: temporarily force software layer and draw to canvas
                val previousLayer = composeView.layerType
                try {
                    composeView.setLayerType(android.view.View.LAYER_TYPE_SOFTWARE, null)
                    val canvas = Canvas(bitmap)
                    composeView.draw(canvas)
                } finally {
                    // restore original layer type
                    composeView.setLayerType(previousLayer, null)
                }
            }

            // write bitmap into PDF
            val pdf = PdfDocument()
            val pageInfo = PdfDocument.PageInfo.Builder(bitmap.width, bitmap.height, 1).create()
            val page = pdf.startPage(pageInfo)
            page.canvas.drawBitmap(bitmap, 0f, 0f, null)
            pdf.finishPage(page)

            // Save to Downloads
            val path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                savePdfToDownloadsApi29Plus(activity, fileName, pdf)
            } else {
                savePdfToDownloadsLegacy(fileName, pdf)
            }

            /*            FileOutputStream(file).use { out ->
                            pdf.writeTo(out)
                        }*/
            pdf.close()
            Timber.d("PDF saved at: $path")
            path
        } finally {
            // cleanup: detach
            try {
                parent.removeView(composeView)
            } catch (_: Exception) {
            }
        }
    }
}


@RequiresApi(Build.VERSION_CODES.Q)
private fun savePdfToDownloadsApi29Plus(
    context: Context,
    fileName: String,
    pdf: PdfDocument
): String? {
    val resolver = context.contentResolver
    val values = ContentValues().apply {
        put(MediaStore.Downloads.DISPLAY_NAME, fileName)
        put(MediaStore.Downloads.MIME_TYPE, "application/pdf")
        put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
        put(MediaStore.Downloads.IS_PENDING, 1)
    }

    val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
        ?: return null

    resolver.openOutputStream(uri)?.use { out ->
        pdf.writeTo(out)
    }

    values.clear()
    values.put(MediaStore.Downloads.IS_PENDING, 0)
    resolver.update(uri, values, null, null)

    return uri.toString()
}

@Suppress("DEPRECATION")
private fun savePdfToDownloadsLegacy(
    fileName: String,
    pdf: PdfDocument
): String? {
    val downloads =
        Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
    if (!downloads.exists()) downloads.mkdirs()

    val file = File(downloads, fileName)
    FileOutputStream(file).use { out -> pdf.writeTo(out) }
    return file.absolutePath
}

suspend fun createPdfFromComposableAttachedToActivityHardware(
    activity: Activity,
    widthPx: Int,
    heightPx: Int,
    composable: @Composable () -> Unit,
    file: File,
    forceLightTheme: Boolean = true // optional
) {
    // All view operations must be on Main
    withContext(Dispatchers.Main) {
        // container in which we'll temporarily add the ComposeView
        val parent = activity.window.decorView as? ViewGroup
            ?: throw IllegalStateException("Activity has no decorView to attach to")

        // ComposeView setup
        val composeView = ComposeView(activity).apply {
            // Ensure composition is disposed when view is detached
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnDetachedFromWindow)

            // Optionally force a light theme wrapper here (depends on your app's theme)
            setContent {
                if (forceLightTheme) {
                    // If you have an app theme, use it with darkTheme=false.
                    // Example: MyAppTheme(darkTheme = false) { composable() }
                    // Fallback to MaterialTheme light color scheme if you don't have a custom wrapper:
                    androidx.compose.material3.MaterialTheme(
                        colorScheme = androidx.compose.material3.lightColorScheme()
                    ) {
                        composable()
                    }
                } else {
                    composable()
                }
            }
        }

        // Create layout params and add the ComposeView to the activity's decor view.
        val layoutParams = FrameLayout.LayoutParams(widthPx, heightPx)
        parent.addView(composeView, layoutParams)

        try {
            // Measure & layout
            val widthSpec = android.view.View.MeasureSpec.makeMeasureSpec(
                widthPx,
                android.view.View.MeasureSpec.EXACTLY
            )
            val heightSpec = android.view.View.MeasureSpec.makeMeasureSpec(
                heightPx,
                android.view.View.MeasureSpec.EXACTLY
            )
            composeView.measure(widthSpec, heightSpec)
            composeView.layout(0, 0, composeView.measuredWidth, composeView.measuredHeight)

            // Wait for first draw / composition to complete.
            // Use doOnPreDraw or post; use suspendCancellableCoroutine to wait.
            suspendCancellableCoroutine<Unit> { cont ->
                val listener = object : android.view.ViewTreeObserver.OnPreDrawListener {
                    override fun onPreDraw(): Boolean {
                        // remove listener and resume
                        val obs = composeView.viewTreeObserver
                        if (obs.isAlive) {
                            obs.removeOnPreDrawListener(this)
                        }
                        if (!cont.isCompleted) cont.resume(Unit)
                        return true
                    }
                }

                composeView.viewTreeObserver.addOnPreDrawListener(listener)

                // If coroutine cancelled, remove listener
                cont.invokeOnCancellation {
                    if (composeView.viewTreeObserver.isAlive) {
                        try {
                            composeView.viewTreeObserver.removeOnPreDrawListener(listener)
                        } catch (_: Exception) {
                        }
                    }
                }
            }

            // Now create bitmap and draw the view onto it
            val bitmap = createBitmap(composeView.width, composeView.height)
            val canvas = Canvas(bitmap)
            composeView.draw(canvas)

            // Write the bitmap into a single-page PDF
            val pdfDocument = PdfDocument()
            val pageInfo = PdfDocument.PageInfo.Builder(bitmap.width, bitmap.height, 1).create()
            val page = pdfDocument.startPage(pageInfo)
            page.canvas.drawBitmap(bitmap, 0f, 0f, null)
            pdfDocument.finishPage(page)



            FileOutputStream(file).use { out ->
                pdfDocument.writeTo(out)
            }
            pdfDocument.close()

        } catch (e: Exception) {
            throw e
        } finally {
            // cleanup: remove view from parent (this will also dispose composition per strategy)
            try {
                parent.removeView(composeView)
            } catch (_: Exception) { /* ignore */
            }
        }
    }
}


fun createPdfFromComposable(
    context: Context,
    composable: @Composable () -> Unit,
    file: File
) {
    // Step 1: Create a ComposeView offscreen
    val composeView = ComposeView(context).apply {
        setContent { composable() }
        measure(
            View.MeasureSpec.makeMeasureSpec(1080, View.MeasureSpec.EXACTLY),
            View.MeasureSpec.makeMeasureSpec(1920, View.MeasureSpec.EXACTLY)
        )
        layout(0, 0, measuredWidth, measuredHeight)
    }

    // Step 2: Render composable to bitmap
    val bitmap = createBitmap(composeView.width, composeView.height)
    val canvas = Canvas(bitmap)
    composeView.draw(canvas)

    // Step 3: Write bitmap into a PDF
    val pdfDocument = PdfDocument()
    val pageInfo = PdfDocument.PageInfo.Builder(bitmap.width, bitmap.height, 1).create()
    val page = pdfDocument.startPage(pageInfo)
    page.canvas.drawBitmap(bitmap, 0f, 0f, null)
    pdfDocument.finishPage(page)

    FileOutputStream(file).use { output ->
        pdfDocument.writeTo(output)
    }
    pdfDocument.close()
}