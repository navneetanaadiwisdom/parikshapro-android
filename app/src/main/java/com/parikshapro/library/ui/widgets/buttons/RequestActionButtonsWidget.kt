package com.parikshapro.library.ui.widgets.buttons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

@Composable
fun RequestActionButtonsWidget(
    modifier: Modifier = Modifier,
    confirmLabel: String = "Confirm",
    confirmColor: Color = TdResColors.ParikshaProPurple,
    enabled: Boolean = true,
    onReject: () -> Unit = {},
    onConfirm: () -> Unit = {},
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(
            space = TdResDimens.dp20,
            alignment = Alignment.End
        )
    ) {
        Button(
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
                contentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f),
                disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.48f),
                disabledContainerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)
            ),
            modifier = Modifier
                .height(TdResDimens.dp48)
                .defaultMinSize(minWidth = TdResDimens.dp132),
            shape = RoundedCornerShape(TdResDimens.dp20),
            enabled = enabled,
            onClick = onReject,
        ) {
            Text(
                text = "Reject",
                color = MaterialTheme.colorScheme.onSurface,
                style = TdResTextStyles.button,
            )
        }

        Button(
            colors = ButtonDefaults.buttonColors(
                containerColor = confirmColor,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                disabledContentColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.48f),
                disabledContainerColor = confirmColor.copy(alpha = 0.26f)
            ),
            modifier = Modifier
                .height(TdResDimens.dp48)
                .defaultMinSize(minWidth = TdResDimens.dp132),
            shape = RoundedCornerShape(TdResDimens.dp20),
            enabled = enabled,
            onClick = onConfirm,
        ) {
            Text(
                text = confirmLabel,
                color = MaterialTheme.colorScheme.onPrimary,
                style = TdResTextStyles.button,
            )
        }
    }
}

@Preview
@Composable
fun RequestActionButtonsWidgetPreview() {
    ParikshaProLibraryTheme {
        RequestActionButtonsWidget()
    }
}
