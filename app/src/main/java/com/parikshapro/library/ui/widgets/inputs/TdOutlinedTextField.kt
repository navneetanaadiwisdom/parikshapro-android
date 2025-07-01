package com.parikshapro.library.ui.widgets.inputs

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.ui.resources.drawable.TdResDrawable
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 30/06/2025
 */
@Composable
fun TdOutlinedTextField(modifier: Modifier = Modifier,
                        label: String = "Input",
                        value: String ="",
                        onValueChange:  (String) -> Unit = {},

                        supportingText: @Composable (() -> Unit)? = null,
                        singleLine: Boolean =  true,
                        prefix:  @Composable (() -> Unit)? = null,

                        leadingIcon: @Composable (() -> Unit)? = null,
                        keyboardOptions : KeyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii)) {


    OutlinedTextField(

        modifier = modifier,
//                    .border(2.dp, MaterialTheme.colorScheme.onSurface.copy(0.64f), shape = RoundedCornerShape(12.dp))
//                    .background(color = TdResColors.PaheliPurple40)

        label = {
            Text(text = label, style = TdResTextStyles.h5,)
        },


        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.onSurface,
            cursorColor = Color.Black.copy(0.75f),
            unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(0.75f),
        ),
        singleLine = singleLine,
        keyboardOptions = keyboardOptions,

        supportingText = supportingText,
        value = value,
        onValueChange = onValueChange,

        textStyle = TdResTextStyles.h4.copy(shadow = TdResDrawable.textShadowNormal),
        leadingIcon = leadingIcon
        ,
        prefix =prefix

        /*...*/
    )

}


@Preview()
@Composable
fun ShiftsScreenPreview() {




    ParikshaProLibraryTheme(darkTheme = true) {
        TdOutlinedTextField( )
    }
}