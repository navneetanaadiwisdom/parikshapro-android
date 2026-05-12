package com.parikshapro.library.ui.widgets.inputs

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 30/06/2025
 */
@Composable
fun TdOutlinedTextField(
    modifier: Modifier = Modifier,
    label: String = "",
    value: String = "",
    onValueChange: (String) -> Unit = {},
    placeholder: @Composable (() -> Unit)? = null,
    supportingText: @Composable (() -> Unit)? = null,
    singleLine: Boolean = true,
    prefix: @Composable (() -> Unit)? = null,

    trailingIcon: @Composable (() -> Unit)? = null,
    leadingIcon: @Composable (() -> Unit)? = null,

    shape: Shape = RoundedCornerShape(12.dp),
    colors: TextFieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = MaterialTheme.colorScheme.onSurface,
        cursorColor = Color.Black.copy(0.75f),
        unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(0.75f),
        disabledTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f),
        disabledBorderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f),
        disabledLabelColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f),
        disabledTrailingIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f),
    ),
    disableTypingColors: TextFieldColors = OutlinedTextFieldDefaults.colors(
        disabledTextColor = MaterialTheme.colorScheme.onSurface,
        disabledBorderColor = MaterialTheme.colorScheme.onSurface,
        disabledLabelColor = MaterialTheme.colorScheme.onSurface,
        disabledTrailingIconColor = MaterialTheme.colorScheme.onSurface,
    ),
    keyboardOptions: KeyboardOptions? = KeyboardOptions(keyboardType = KeyboardType.Ascii),
    readOnly: Boolean = false,
    enabled: Boolean = true,
    disableTypingForClick: Boolean = false
) {


    OutlinedTextField(

        modifier = modifier,
//                    .border(2.dp, MaterialTheme.colorScheme.onSurface.copy(0.64f), shape = RoundedCornerShape(12.dp))
//                    .background(color = TdResColors.PaheliPurple40)

        label = if (label.isNotBlank()) {
            {
                Text(text = label, style = TdResTextStyles.h5)
            }
        } else null,


        shape = shape,
        colors = if (disableTypingForClick) disableTypingColors else colors,
        singleLine = singleLine,
        keyboardOptions = if (disableTypingForClick) KeyboardOptions.Default else keyboardOptions
            ?: KeyboardOptions.Default,
        readOnly = if (disableTypingForClick) true else readOnly,

        placeholder = placeholder,
        supportingText = supportingText,
        value = value,
        onValueChange = onValueChange,

        textStyle = TdResTextStyles.h4,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        prefix = prefix,
        enabled = if (disableTypingForClick) false else enabled

        /*...*/
    )

}


@Preview()
@Composable
fun ShiftsScreenPreview() {


    ParikshaProLibraryTheme(darkTheme = true) {
        TdOutlinedTextField()
    }
}