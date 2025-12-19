package com.parikshapro.library.ui.pages.account.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.core.getAppVersionName
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataTenant
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.ui.pages.configure.parts.TenantDocumentsCard
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.utilities.BrowserUtilities
import com.parikshapro.library.ui.widgets.buttons.EditButtonWidget
import com.parikshapro.library.ui.widgets.images.DocumentViewerWidget


/**
 * Created by Niraj on 15-08-2025
 */
@Composable
fun  AccountActionsWidget(
    modifier: Modifier = Modifier,
    onForgotPassword: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    val context = LocalContext.current
    val versionName = getAppVersionName()
    Column(
        modifier,
//        verticalAlignment = Alignment.CenterVertically,
        verticalArrangement = Arrangement.spacedBy(
            TdResDimens.dp16
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "More",
                modifier = Modifier.weight(1f),
               style = TdResTextStyles.h5Medium, color = MaterialTheme.colorScheme.onSurface
            )

        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.primary.copy(
                    alpha = 0.04f
                ))
                .clickable {
                    BrowserUtilities.openTermsWithCustomTab(
                        context,
                        "https://parikshapro.com/refund"
                    )
                }
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(56.dp)
            ) {
                Icon(painterResource(R.drawable.security_card_outlined), contentDescription = null, tint = MaterialTheme.colorScheme.onSurface.copy(0.48f))

                Text( "Refund Policy", style = TdResTextStyles.button, color = MaterialTheme.colorScheme.onSurface)

            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.primary.copy(
                    alpha = 0.04f
                ))
                .clickable {
                    BrowserUtilities.openTermsWithCustomTab(
                        context,
                        "https://parikshapro.com/privacy"
                    )
                }
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(56.dp)
            ) {
                Icon(painterResource(R.drawable.ic_security_user_outlined), contentDescription = null, tint = MaterialTheme.colorScheme.onSurface.copy(0.48f))

                Text( "Privacy Policy", style = TdResTextStyles.button, color = MaterialTheme.colorScheme.onSurface)

            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.primary.copy(
                    alpha = 0.04f
                ))
                .clickable { onForgotPassword() }
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(56.dp)
            ) {
                Icon(painterResource(R.drawable.ic_if_repeat), contentDescription = null, tint = MaterialTheme.colorScheme.onSurface.copy(0.48f))

                Text( "Change Password", style = TdResTextStyles.button, color = MaterialTheme.colorScheme.onSurface)

            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            "verson ${versionName}",
            modifier = Modifier.align(Alignment.CenterHorizontally),
            style = TdResTextStyles.caption,
            color = MaterialTheme.colorScheme.onSurface.copy(0.3f)
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.onSurface.copy(
                    alpha = 0.04f
                ))
                .clickable { onLogout() }
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Text( "logout", color = TdResColors.StateRed, style = TdResTextStyles.buttonSmall)

            }
        }



        Spacer(Modifier.height(16.dp))




    }
}


@Preview(

    heightDp = 1400 // or use a large value
)
@Composable
fun AccountActionsWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(
            modifier = Modifier.wrapContentHeight(),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp48)) {
            AccountActionsWidget(

            )



        }
    }
}