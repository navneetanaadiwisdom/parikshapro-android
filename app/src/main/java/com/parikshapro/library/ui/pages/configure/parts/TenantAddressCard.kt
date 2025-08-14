package com.parikshapro.library.ui.pages.configure.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataTenant
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.EditButtonWidget
import com.parikshapro.library.ui.widgets.info.InfoRow
import com.parikshapro.library.ui.widgets.info.TdInfoCard
import com.parikshapro.library.ui.widgets.info.TdInfoColumn
import com.parikshapro.library.utils.orDash


/**
 * Created by Niraj on 14/08/2025
 */
@Composable
fun TenantAddressCard(
    modifier: Modifier = Modifier,
                      tenant: TenantRM?,
                      isForEdit: Boolean = false,
                      onEdit: () -> Unit = {}) {


    TdInfoCard(
        modifier,
        headerLabel = "Address",
        isForEdit = isForEdit,
        onEdit = onEdit
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(),
//                .clip(RoundedCornerShape(TdResDimens.dp20))
//                .background(
//                    color = MaterialTheme.colorScheme.surface
//                ) // Round top corners
//                .padding(horizontal = TdResDimens.dp20, vertical = TdResDimens.dp20),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
        ) {
            TdInfoColumn(label = "Address Line", value = tenant?.address.orDash())
            HorizontalDivider(

            )
            TdInfoColumn(label = "City", value = tenant?.city.orDash())
            HorizontalDivider(

            )
            TdInfoColumn(
                label = "State",
                value = tenant?.state.orDash()
            )
            HorizontalDivider(

                    )
            TdInfoColumn(
                label = "Pin Code",
                value = tenant?.zipcode.orDash()
            )


        }
    }



}

@Preview()
@Composable
fun TenantAddressCardPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            TenantAddressCard(
                tenant = DummyDataTenant.TENANT
            )

            TenantAddressCard(
                tenant = DummyDataTenant.TENANT,
                isForEdit = true
            )

        }
    }
}