package com.parikshapro.library.ui.student.pages.dashboard.account

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.parikshapro.library.ui.resources.values.TdResTextStyles

@Composable
fun StudentAccountPage() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "Account Page", style = TdResTextStyles.h2)
    }
}
