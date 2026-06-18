package com.parikshapro.library.ui.widgets.charts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataShared
import com.parikshapro.library.ui.owner.pages.dashboard.home.parts.StudentJoiningOverviewWidget
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 30-07-2025
 */
@Composable
fun ChartLegendItem(label: String, color: Color,
                    textColor:  Color = MaterialTheme.colorScheme.onSurface ) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(16.dp)
                .background(color = color, shape = RoundedCornerShape(6.dp))
        )
        Spacer(Modifier.width(8.dp))
        Text(label, color = textColor, style = TdResTextStyles.h5)
    }
}

@Preview(

//    heightDp = 2000
    widthDp = 300
)
@Composable
fun ChartLegendItemPreview() {

//    var formStateInfo = remember {
//        mutableStateOf(DummyDataStudent.FORM_INFO)
//    }


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        ChartLegendItem(
            label = "lace", color = Color.Black
        )
    }
}