package com.parikshapro.library.ui.widgets.filters

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField


/**
 * Created by Niraj on 30-10-2025
 */
@Composable
fun FilterInputWidget(
    modifier: Modifier = Modifier,
//    selectedLabel: String? = null,
    color: Color = MaterialTheme.colorScheme.onSurface,
    hint:  String = "type ..",
    isClearable: Boolean = false,
    disabled: Boolean = false,
    trailingIcon: @Composable (() -> Unit)? = null,
    keyboardOptions: KeyboardOptions? = null,
    label: String = "",
    placeholder: @Composable (() -> Unit)? = null,
    value: String = "",
    onValueChange: (String) -> Unit = {},
    onClickRemove: () -> Unit = {},
) {
    val tint =
        if (disabled) MaterialTheme.colorScheme.onSurface.copy(0.24f) else TdResColors.blendColors(
            MaterialTheme.colorScheme.onSurface.copy(0.7f), color
        )

    TdOutlinedTextField(
        modifier = modifier,
        label = label,
        placeholder = placeholder ?: if(hint.isNotBlank()) {
            {
                Text(
                    hint,
                    style = TdResTextStyles.h5,
                    color = MaterialTheme.colorScheme.onSurface.copy(0.6f)
                )
            }
        } else null,
        value = value,
        //            null
        trailingIcon = trailingIcon
            ?: if (isClearable && value.isNotBlank()) {
                {
                    IconButton(
                        modifier = Modifier
                            .size(32.dp) // adjust size as needed
                            .padding(all = 0.dp),
                        onClick = {
                            onClickRemove.invoke()
                        }
                    ) {
                        Icon(
                            painterResource(R.drawable.ic_if_cancel),
                            contentDescription = null,
                            tint = tint,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
//                null
            } else null,
        onValueChange = onValueChange,
        keyboardOptions = keyboardOptions,// KeyboardOptions(keyboardType = KeyboardType.Number),,
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.07f),
//            unfocusedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
            focusedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
            unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.17f),
            focusedBorderColor = MaterialTheme.colorScheme.primary
        ),
        disableTypingColors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.07f),
            focusedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
            unfocusedBorderColor = Color.Transparent,
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            disabledTextColor = MaterialTheme.colorScheme.onSurface,
            disabledBorderColor = Color.Transparent,
            disabledLabelColor = MaterialTheme.colorScheme.onSurface,
            disabledContainerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.07f),
            disabledTrailingIconColor = MaterialTheme.colorScheme.primary,
        ),
    )


}


@Preview()
@Composable
fun FilterInputWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FilterInputWidget(
                modifier = Modifier.fillMaxWidth()
            )

            FilterInputWidget(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary
            )

            FilterInputWidget(
                modifier = Modifier.fillMaxWidth(),
                disabled = true
            )


            FilterInputWidget(
                modifier = Modifier.fillMaxWidth(),
                value = "Selected"
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterInputWidget(
                    isClearable = true,
                    value = "Selected",
                )
                FilterInputWidget(
                    isClearable = true,
//                    selectedLabel = "Selected"
                )
                FilterInputWidget(
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }


    }
}