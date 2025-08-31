package com.parikshapro.library.ui.widgets.charts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.pages.students.edit.StudentEditScreen
import com.parikshapro.library.ui.pages.students.edit.StudentEditUiState
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 30-07-2025
 */
@Composable
fun BarChartWidget(
    modifier: Modifier= Modifier,
    filled: Int,
    vacant: Int,
    filledColor: Color = MaterialTheme.colorScheme.onSurface,
    vacantColor: Color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
) {
    val max = maxOf(filled, vacant).takeIf { it > 0 } ?: 1

    Row(
        modifier
    .padding(horizontal = 24.dp),
    horizontalArrangement = Arrangement.SpaceEvenly,
    verticalAlignment = Alignment.Bottom
    ) {
        Box(
            Modifier
                .weight(1f)
                .fillMaxHeight(fraction = vacant.toFloat() / max)
                .background(color = vacantColor, shape = RoundedCornerShape(34))
        )
        Spacer(Modifier.width(24.dp))
        Box(
            Modifier
                .weight(1f)
                .fillMaxHeight(fraction = filled.toFloat() / max)
                .background(color = filledColor, shape = RoundedCornerShape(34))
        )
    }
}



@Preview(

//    heightDp = 2000
)
@Composable
fun BarChartWidgetPreview() {

//    var formStateInfo = remember {
//        mutableStateOf(DummyDataStudent.FORM_INFO)
//    }


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        BarChartWidget(
            vacant = 12,
            filled = 20
        )
    }
}