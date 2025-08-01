package com.parikshapro.library.ui.widgets.buttons

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.shared.office.OfficeSelectorButton
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import org.w3c.dom.Text


/**
 * Created by Niraj on 31-07-2025
 */
@Composable
fun OutlineButtonWidget(
    label: String = "",
    textColor: Color= Color.Black,
    outlineColor: Color = Color.Black.copy(0.3f),

    onClick: () -> Unit = {}
) {

    OutlinedButton(
    onClick = onClick,
    colors = ButtonDefaults.outlinedButtonColors(
    containerColor = Color.Transparent, // Purple
    contentColor = textColor
    ),
    shape = RoundedCornerShape(12.dp),
    border = BorderStroke(1.dp, outlineColor),
    modifier = Modifier.height(36.dp).wrapContentWidth().padding(0.dp),
    contentPadding = PaddingValues(horizontal = 12.dp),

    ) {

        Text(label, style = TdResTextStyles.buttonSmall)
        Spacer(Modifier.size(6.dp))

        Icon(
            painterResource(R.drawable.ic_if_arrow_down),
            contentDescription = null,
            tint = textColor,
            modifier = Modifier.size(16.dp)
        )
    }
}
@Preview()
@Composable
fun OutlineButtonWidgetPreview() {


    ParikshaProLibraryTheme(darkTheme = true) {
        OutlineButtonWidget("test")
    }
}
