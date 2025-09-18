package com.parikshapro.library.ui.pages.auth.tenant.form

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.ui.resources.drawable.TdResDrawable
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import timber.log.Timber


/**
 * Created by Niraj on 10/06/2025
 */

//@OptIn(ExperimentalMaterial3Api::class)
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun  AuthTenantFormWidget( profileEditFormState: MutableState<AuthTenantFormState>,
                          modifier: Modifier = Modifier) {

    Column(
        modifier = modifier

            .fillMaxWidth()
            .padding(start = TdResDimens.dp24, end = TdResDimens.dp24),
        verticalArrangement = Arrangement.SpaceBetween,
//        horizontalAlignment =
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Column() {
            Text(
                text = "Use your existing Library Id Or create one",
                modifier = Modifier.padding(0.dp),
                style = TdResTextStyles.h5.merge(
                    other = TextStyle(
                        textAlign = TextAlign.Left,


                        color = MaterialTheme.colorScheme.onSurface,


                    )
                ),
            )


            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(

                modifier = Modifier
                    .border(2.dp, MaterialTheme.colorScheme.onSurface.copy(0.64f),
                        shape = RoundedCornerShape(12.dp))
//                    .background(color = TdResColors.PaheliPurple40)
                    .fillMaxWidth(),


                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.onSurface,
                    cursorColor = Color.Black.copy(0.75f),
                    unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(0.75f),

                    ),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii),


                value = profileEditFormState.value.tenantId,
                onValueChange = { it ->
                    profileEditFormState.value = profileEditFormState.value.copy(tenantId = it.trimStart().take(20))
                },

                textStyle = TdResTextStyles.h4.copy(shadow = TdResDrawable.textShadowNormal),

                /*...*/
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AuthTenantFormWidgetPreview() {
    var state = remember {
        mutableStateOf(AuthTenantFormState())
    }
    ParikshaProLibraryTheme {
        Box(

            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surface
                ),
        ) {
            AuthTenantFormWidget(state)
        }

    }
}