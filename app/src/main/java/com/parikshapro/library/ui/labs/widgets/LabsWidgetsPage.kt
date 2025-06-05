package com.parikshapro.library.ui.labs.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens

/**
 * Created by Niraj on 03-01-2025.
 */
@Composable
fun LabsWidgetsPage() {
    Surface(
        color = Color.Transparent,
        modifier = Modifier.background(Color.Transparent)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White.copy(alpha = 0.2f))
                .padding(12.dp)
                .verticalScroll(rememberScrollState()),
        ) {

            Spacer(modifier = Modifier.height(30.dp))
            Spacer(modifier = Modifier.height(20.dp))
            HorizontalDivider(color = Color.White, thickness = TdResDimens.dp1)
            Text(
                text = "Main", modifier = Modifier
                    .align(alignment = Alignment.CenterHorizontally)
                    .padding(0.dp),
                fontSize = 16.sp
            )
            HorizontalDivider(color = Color.White, thickness = TdResDimens.dp1)

            Spacer(modifier = Modifier.height(TdResDimens.dp16))


            Spacer(modifier = Modifier.height(TdResDimens.dp16))
        }
    }
}