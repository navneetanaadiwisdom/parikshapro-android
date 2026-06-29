package com.parikshapro.library.ui.widgets.v2.buttons

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonElevation
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 29-06-2026
 */
@Composable
fun AppIconButtonV2Widget(
    modifier: Modifier = Modifier,
    colorSurface: Color = MaterialTheme.colorScheme.surface,
    colorOnSurface: Color = MaterialTheme.colorScheme.onSurface,
    icon: @Composable (() -> Unit)? = null,


    enabled: Boolean = false,
    onClick: () -> Unit = {},

    ) {



    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .size(48.dp)

            // Shadow
            .graphicsLayer {

                shape = RoundedCornerShape(20.dp)
                clip = false

                shadowElevation = 12.dp.toPx()

                ambientShadowColor =
                    Color.Black.copy(alpha = 0.10f)

                spotShadowColor =
                    Color.Black.copy(alpha = 0.20f)
            }

            // Glass
            .clip(RoundedCornerShape(20.dp))

            .background(colorSurface.copy(alpha = 0.5f))

            // Border
            .border(
                width = 1.dp,
                color = colorSurface,
                shape = RoundedCornerShape(20.dp)
            )

            // Ripple
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(
                    bounded = true,
                    radius = 48.dp / 2,
                    color = Color.White.copy(alpha = .25f)
                ),
                onClick = onClick
            ),

        contentAlignment = Alignment.Center
    ) {

        // Top highlight
        Box(
            Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        0f to Color.White.copy(alpha = .12f),
                        .45f to Color.White.copy(alpha = .03f),
                        1f to Color.Transparent
                    ),
                    RoundedCornerShape(20.dp)
                )
        )

        icon?.invoke()
    }

    /*
    Box(
        modifier = Modifier
//            .shadow(
//                elevation = 12.dp,
//                shape = RoundedCornerShape(20.dp),
//                clip = false
//            )

//            .clip(RoundedCornerShape(20.dp))
    ) {

        Button(
            contentPadding = PaddingValues(0.dp),

             elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 8.dp,
                pressedElevation = 3.dp
            ),
            modifier = modifier
                .size(TdResDimens.dp44)
//            .defaultMinSize(minWidth = TdResDimens.dp44)

                .border(
                    color = MaterialTheme.colorScheme.surface,
//                brush = Brush.verticalGradient(
//                    colorStops = arrayOf(
//                        0.0f to Color.Transparent.copy(alpha = 0.0f),
//                        0.8f to Color.Transparent.copy(alpha = 0.0f),
//                        1f to TdResColors.blendColors(Color.Black.copy(0.3f), colorSurface),
//                    ),
//
//                    startY = 0f,
//                    endY = Float.POSITIVE_INFINITY,
//
//                    ),

                    width = TdResDimens.dp1,
                    shape = RoundedCornerShape(TdResDimens.dp20)
                )
                .padding(0.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = colorSurface.copy(alpha = 0.6f),
                contentColor = colorOnSurface.copy(alpha = 0.9f),
                disabledContentColor = colorOnSurface.copy(alpha = 0.48f),
                disabledContainerColor = colorSurface.copy(alpha = 0.26f)
            ),
            shape = RoundedCornerShape(TdResDimens.dp20),
            enabled = enabled,

            onClick = onClick,
        ) {

            icon?.invoke()
//        Text(
//            label, color = Color.White,
//            style = TdResTextStyles.button,
//        )
        }
    }

     */
}


@Preview(
    showBackground = false,

    showSystemUi = false
)
@Composable
fun AppIconButtonV2WidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }


    Column() {
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Box(
            Modifier
                .background(color = MaterialTheme.colorScheme.background)
                .padding(32.dp)
        ) {
            AppIconButtonV2Widget(
                enabled = true,
                icon = {
                    Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                }

            )
        }

    }

    ParikshaProLibraryTheme(
        darkTheme = false,

        dynamicColor = false,
    ) {

        Box(
            Modifier
                .background(color = MaterialTheme.colorScheme.background)
                .padding(32.dp)
        ) {
            AppIconButtonV2Widget(
                enabled = true,
                icon = {
                    Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                }

            )
        }

    }

    }
}