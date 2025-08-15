package com.parikshapro.library.ui.pages.account.parts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.data.dummy.DummyDataTenant
import com.parikshapro.library.data.dummy.DummyDataUser
import com.parikshapro.library.types.users.UserDetailRM
import com.parikshapro.library.ui.pages.configure.parts.TenantAddressCard
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.info.TdInfoCard
import com.parikshapro.library.ui.widgets.info.TdInfoColumn
import com.parikshapro.library.utils.orDash


/**
 * Created by Niraj on 15-08-2025
 */
@Composable
fun UserAddressCard(
    modifier: Modifier = Modifier,
    userDetail: UserDetailRM?,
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
            TdInfoColumn(label = "Address Line", value = userDetail?.address.orDash())
            HorizontalDivider(

            )
            TdInfoColumn(label = "City", value = userDetail?.city.orDash())
            HorizontalDivider(

            )
            TdInfoColumn(
                label = "State",
                value = userDetail?.state.orDash()
            )
            HorizontalDivider(

            )
            TdInfoColumn(
                label = "Pin Code",
                value = userDetail?.zipcode.orDash()
            )


        }
    }



}

@Preview()
@Composable
fun UserAddressCardPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            UserAddressCard(
                userDetail = DummyDataUser.USER_DETAIL
            )

            UserAddressCard(
                userDetail = DummyDataUser.USER_DETAIL,
                isForEdit = true
            )

        }
    }
}