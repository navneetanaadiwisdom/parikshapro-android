package com.parikshapro.library.ui.pages.auth.common

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MailOutline
import androidx.compose.material3.Icon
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.ui.pages.auth.login.form.AuthLoginFormState
import com.parikshapro.library.ui.pages.auth.login.form.AuthLoginFormWidget
import com.parikshapro.library.ui.resources.drawable.TdResDrawable
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 12/06/2025
 */
@Composable
fun AuthTenantOverview(
    tenant: TenantRM,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier

            .fillMaxWidth()

            .border(
                1.dp,
                MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                shape = RoundedCornerShape(
                    TdResDimens.dp20
                )
            )
            .background(
                MaterialTheme.colorScheme.primary.copy(alpha = 0.06f),
                shape = RoundedCornerShape(TdResDimens.dp20)
            )


            .padding(horizontal = TdResDimens.dp24, vertical = TdResDimens.dp12),
        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12),
//        horizontalAlignment =
    ) {

        Text(
            text = "Your Tenant Id",
            style = TdResTextStyles.h6.copy(color = MaterialTheme.colorScheme.onSurface.copy(0.64f))
        )
        Text(
            text = tenant.tenantId,
            style = TdResTextStyles.h4.copy(color = MaterialTheme.colorScheme.onSurface)
        )


    }
}

@Preview(showBackground = true)
@Composable
fun AuthTenantOverviewPreview() {
    var state = remember {
        mutableStateOf(AuthLoginFormState())
    }
    ParikshaProLibraryTheme(
        darkTheme = true
    ) {
        Box(

            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surface
                ),
        ) {
            AuthTenantOverview(
                tenant = TenantRM(
                    tenantId = "IWOERKL",
                    isActive = true
                )
            )
        }

    }
}