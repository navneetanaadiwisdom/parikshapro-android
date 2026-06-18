package com.parikshapro.library.ui.owner.pages.dashboard.home.parts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataShared
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 30-07-2025
 */
@Composable
fun SectionHeadingWidget(title: String= "", subTitle: String= "") {

    Column(
modifier = Modifier.fillMaxWidth().padding(start = 4.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(title, style = TdResTextStyles.h5Medium, color = MaterialTheme.colorScheme.onSurface)
        Text(subTitle, style = TdResTextStyles.h6, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.64f))
    }
}

@Preview(

//    heightDp = 2000
    widthDp = 300
)
@Composable
fun SectionHeadingWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        SectionHeadingWidget(
            title = "Heading",
            subTitle = "Sub title"
        )
    }
}
