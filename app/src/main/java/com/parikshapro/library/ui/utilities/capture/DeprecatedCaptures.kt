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
import android.view.PixelCopy.OnPixelCopyFinishedListener
import android.view.PixelCopy.SUCCESS
import android.view.PixelCopy.request
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.FrameLayout
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.core.graphics.createBitmap
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import timber.log.Timber
import java.io.File
import java.io.FileOutputStream
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException


/**
 * Created by Niraj on 17-09-2025
 */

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




@RequiresApi(Build.VERSION_CODES.Q)
fun savePdfToDownloadsApi29Plus(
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
fun savePdfToDownloadsLegacy(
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
