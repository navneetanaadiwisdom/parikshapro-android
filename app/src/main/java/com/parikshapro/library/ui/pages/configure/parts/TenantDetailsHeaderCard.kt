package com.parikshapro.library.ui.pages.configure.parts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataTenant
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.shared.photo.PhotoWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.readableDate
import com.parikshapro.library.utils.orDashIfBlank


/**
 * Created by Niraj on 14/08/2025
 */
@Composable
fun TenantDetailsHeaderCard(tenant: TenantRM, modifier: Modifier = Modifier) {
    Row(
        modifier ,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(
            TdResDimens.dp12
        )
    ) {

        PhotoWidget(
            size = 96.dp,
            heightIn = 96.dp,
            widthIn = 96.dp,
            contentScale = ContentScale.Fit,
            localIcon = R.drawable.ic_round_apartment_24,
            name = tenant?.organizationName?:tenant.tenantId,
            photoPath = tenant?.logoPath
        )
        /*StudentAvatarWidget(
            photoPath = tenant.logoPath,
            size = TdResDimens.dp96,
            name = tenant.organizationName?:tenant.tenantId
        )*/

        Column(
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)
        ) {
            Text(
                tenant.organizationName?:tenant.tenantId,
                style = TdResTextStyles.h4Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                tenant.getContactAndEmail().orDashIfBlank(),
                style = TdResTextStyles.h5,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )

        }
    }

}

@Preview()
@Composable
fun TenantDetailsHeaderCardPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            TenantDetailsHeaderCard(
                tenant = DummyDataTenant.TENANT
            )

        }
    }
}