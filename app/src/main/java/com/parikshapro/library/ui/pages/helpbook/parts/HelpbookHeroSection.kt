package com.parikshapro.library.ui.pages.helpbook.parts

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataAllocation
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.ui.pages.dashboard.seats.SeatsScreen
import com.parikshapro.library.ui.pages.dashboard.seats.SeatsUiState
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 13-08-2025
 */

@Composable
fun HelpbookHeroSection() {


    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.secondary)
            .padding(32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    )
    {
        // small icon - replace with your painterResource if you have asset
        Box(
            modifier = Modifier
                .size(88.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.illustration_mascot),
                contentDescription = null
            )
        }


        Text("Hey!", color = Color.White, style = TdResTextStyles.h1Bold)
        Text(
            "These\ninstructions can\nhelp you",
            color = TdResColors.blendColors(Color.Black.copy(0.4f), MaterialTheme.colorScheme.secondary),
            style = TdResTextStyles.h1Bold
        )
    }
}

@Preview(
//    widthDp = 1000
)
@Composable
fun HelpbookHeroSectionPreview() {
//    var profileEditFormState = remember {
//        mutableStateOf(ProfileEditFormState())
//    }
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        HelpbookHeroSection(

        )
    }
}