package com.parikshapro.library.ui.widgets.buttons

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.filters.StudentFilters
import com.parikshapro.library.ui.sections.students.filters.StudentFiltersScreen
import com.parikshapro.library.ui.sections.students.filters.StudentFiltersUiState
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 18-08-2025
 */
@Composable
fun MiniButtonWidget(
    modifier: Modifier = Modifier,
    label: String = "",
    color: Color = MaterialTheme.colorScheme.onSurface,


    leadingIcon: @Composable (() -> Unit)? = null,
    onClick: () -> Unit = {},
) {
    TextButton(
        onClick = { /*onClearSelections()*/ },
        modifier = modifier
            .height(TdResDimens.dp24)
            .clip(RoundedCornerShape(8.dp)) // clip to shape
            .background(color.copy(alpha = 0.08f))
            .padding(horizontal = 0.dp, vertical = 0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = color
        ),
        contentPadding = PaddingValues(0.dp),
    ) {

        if(leadingIcon!=null) {
            leadingIcon.invoke()
            /*Icon(
            painterResource(R.drawable.ic_if_broom),
            contentDescription = null,
            modifier = Modifier.size(18.dp)
        )*/
            Spacer(Modifier.width(4.dp))
        }
        Text(label, style = TdResTextStyles.buttonSmall,
            color = color)
    }
}

@Preview()
@Composable
fun MiniButtonWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        Column {
            MiniButtonWidget(
                label = "Clear"
            )
        }


    }
}