@file:Suppress("COMPOSE_APPLIER_CALL_MISMATCH")

package com.parikshapro.library.ui.pages.others

import android.annotation.SuppressLint
import android.webkit.WebView
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable

import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController

/**
 * Created by Niraj on 19-12-2025
 */

@Composable
fun RefundsPage(
    navController: NavController,) {
    RefundsScreen(navController, url = "https://parikshapro.com/refund");
    // https://parikshapro.com/privacy
}

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("SetJavaScriptEnabled")
@Composable
fun RefundsScreen(
    navController: NavController,
    url: String,
    onBack: () -> Unit = {
        navController.navigateUp()
    }
) {
    Column {
        TopAppBar(
            title = { Text("Refunds ") },
            navigationIcon = {

                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                }

            }
        )

        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { context ->
                WebView(context).apply {
                    settings.javaScriptEnabled = true
                    loadUrl(url)
                }
            }
        )
    }
}