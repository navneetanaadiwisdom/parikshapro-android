package com.parikshapro.library.ui.utilities

import android.content.Context
import android.net.Uri
import androidx.browser.customtabs.CustomTabsIntent


/**
 * Created by Niraj on 19-12-2025
 */
object BrowserUtilities {

    fun openTermsWithCustomTab(
        context: Context,
        url: String
    ) {
        val customTabsIntent = CustomTabsIntent.Builder()
            .setShowTitle(false)
            .build()

        customTabsIntent.launchUrl(context, Uri.parse(url))
    }
}