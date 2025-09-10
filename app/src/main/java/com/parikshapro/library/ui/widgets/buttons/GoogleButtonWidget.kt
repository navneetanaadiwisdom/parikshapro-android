package com.parikshapro.library.ui.widgets.buttons

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 10-09-2025
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GoogleButtonWidget(
    modifier: Modifier = Modifier,
    submitLabel: String = "Login with google",
    isSubmitEnabled: Boolean = true,
    onSubmit: () -> Unit = {},
) {

    var containerColor = TdResColors.blendColors(MaterialTheme.colorScheme.onSurface.copy(0.05f),MaterialTheme.colorScheme.surface)
    var disabledContainerColor = TdResColors.blendColors(MaterialTheme.colorScheme.onSurface.copy(0.15f),MaterialTheme.colorScheme.surface)
    OutlinedButton(
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = containerColor,
            contentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f),
            disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.48f),
            disabledContainerColor = disabledContainerColor,


        ),
//        border = ButtonDefaults.outlinedButtonBorder(),
        modifier = modifier
            .height(TdResDimens.dp48)
            .defaultMinSize(minWidth = TdResDimens.dp132),
        shape = RoundedCornerShape(TdResDimens.dp20),
        enabled = isSubmitEnabled,

        onClick = onSubmit,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),

            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp, alignment = Alignment.CenterHorizontally)) {
            Image(
                painter = painterResource(R.drawable.illustration_google_icon,),
                contentScale = ContentScale.FillWidth,
                contentDescription = null,
                colorFilter = if(!isSubmitEnabled)ColorFilter.tint(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)) else null,
                modifier = Modifier.size(28.dp)
            )


            Text(
                submitLabel,

                style = TdResTextStyles.button,
            )
        }
    }

}

@Preview()
@Composable
fun GoogleButtonWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {
        GoogleButtonWidget(
        )

        GoogleButtonWidget(
            isSubmitEnabled = false
        )
    }
}