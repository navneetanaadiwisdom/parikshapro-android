package com.parikshapro.library.ui.widgets.v2.buttons

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LocalMinimumInteractiveComponentEnforcement
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResStyles
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.SubmitButtonWidget


/**
 * Created by Niraj on 19-06-2026
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SolidMiniButtonV2Widget(
    modifier: Modifier = Modifier,
    label: String = "Submit",
    colorPrimary: Color = MaterialTheme.colorScheme.primary,
    colorText: Color = Color.White,

    enabled: Boolean = false,
    onClick: () -> Unit = {},

    ) {
    CompositionLocalProvider(
        LocalMinimumInteractiveComponentSize provides 24.dp
    ) {
        Button(
            modifier = modifier
                .height(TdResDimens.dp24)


//            .drawBehind {
//                drawRoundRect(
//                    color = TdResColors.StateGreen,
//                    cornerRadius = CornerRadius(TdResDimens.dp20.toPx()),
//                    topLeft = Offset(0f, size.height - 4.dp.toPx()),
//                    size = Size(size.width, 4.dp.toPx())
//                )
//            }
                .border(
                    brush = Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to Color.Transparent.copy(alpha = 0.0f),
                            0.8f to Color.Transparent.copy(alpha = 0.0f),
                            1f to TdResColors.blendColors(Color.Black.copy(0.3f), colorPrimary),
//                    Color(0x00FFFFFF),
                        ),

                        startY = 0f,
                        endY = Float.POSITIVE_INFINITY,

                        ),

                    width = TdResDimens.dp1,
                    shape = RoundedCornerShape(TdResDimens.dp20)
                ),
            contentPadding = PaddingValues(vertical = 0.dp, horizontal = 6.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorPrimary,
                contentColor = Color.White.copy(alpha = 0.9f),
                disabledContentColor = Color.White.copy(alpha = 0.48f),
                disabledContainerColor = colorPrimary.copy(alpha = 0.26f)
            ),
//        border = BorderStroke(1.dp,
//            TdResColors.blendColors(
//                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
//                TdResColors.StateGreen
//            )),
            shape = RoundedCornerShape(TdResDimens.dp20),
            enabled = enabled,

            onClick = onClick,
        ) {
            Text(
                label, color = colorText,
                style = TdResTextStyles.buttonSmall,
            )
        }
    }
}


@Preview(
    showBackground = false,

    showSystemUi = false
)
@Composable
fun SolidMiniButtonV2WidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {
        SolidMiniButtonV2Widget(
            enabled = true
        )
    }
}