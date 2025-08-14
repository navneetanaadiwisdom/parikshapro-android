package com.parikshapro.library.ui.pages.configure.parts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataTenant
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.EditButtonWidget
import com.parikshapro.library.ui.widgets.images.DocumentViewerWidget


/**
 * Created by Niraj on 14-08-2025
 */
@Composable
fun TenantDocumentsCard(
    tenant: TenantRM?,
    modifier: Modifier = Modifier,
    isForEdit: Boolean = false,
    onEdit: () -> Unit = {}
) {

    Column(
        modifier,
//        verticalAlignment = Alignment.CenterVertically,
        verticalArrangement = Arrangement.spacedBy(
            TdResDimens.dp12
        )
    ) {


        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Documents",
                modifier = Modifier.weight(1f),
                style = TdResTextStyles.h4Medium, color = MaterialTheme.colorScheme.onSurface
            )
            if (isForEdit) {
                EditButtonWidget(
                    onClick = onEdit
                )
            }
        }

        Spacer(Modifier.height(16.dp))
        Text(
            "Qr Code Id",
            style = TdResTextStyles.h6,
            color = MaterialTheme.colorScheme.onSurface
        )

        DocumentViewerWidget(
            imageUrl = if (tenant?.qrCodePath?.isNotBlank() == true) DataConstants.URLS.PHOTO + tenant.qrCodePath else null,
        )

    }
}


@Preview(

    heightDp = 1400 // or use a large value
     )
@Composable
fun TenantDocumentsCardPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(
modifier = Modifier.wrapContentHeight(),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp48)) {
            TenantDocumentsCard(
                tenant = DummyDataTenant.TENANT
            )

            TenantDocumentsCard(
                tenant = DummyDataTenant.TENANT,
                isForEdit = true
            )

        }
    }
}