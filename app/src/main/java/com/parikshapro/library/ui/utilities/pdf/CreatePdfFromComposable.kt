package com.parikshapro.library.ui.utilities.pdf
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.pdf.PdfDocument
import android.view.View
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.ComposeView
import java.io.File
import java.io.FileOutputStream
import androidx.core.graphics.createBitmap

/**
 * Created by Niraj on 15-09-2025
 */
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