package com.parikshapro.library.ui.pages.account.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataUser
import com.parikshapro.library.types.users.UserDetailRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.EditButtonWidget
import com.parikshapro.library.ui.widgets.info.TdInfoCard
import com.parikshapro.library.ui.widgets.info.TdInfoColumn
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.readableDate
import com.parikshapro.library.utils.orDash
import com.parikshapro.library.utils.orDashIfBlank


/**
 * Created by Niraj on 15/08/2025
 */
@Composable
fun UserInfoCard(
    modifier: Modifier = Modifier, userDetail: UserDetailRM?,
    isForEdit: Boolean = false, onEdit: () -> Unit = {}
) {

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp16)
    ) {


        if (userDetail != null) {


            UserDetailsHeaderCard(
                userDetail = userDetail, modifier = Modifier
                    .fillMaxWidth()
            )
        }

        TdInfoCard(
            Modifier,
            headerLabel = "Basic Info",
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
                TdInfoColumn(
                    modifier = Modifier
                        .fillMaxWidth(),
                    label = "Name",
                    value = userDetail?.getFullName().orDashIfBlank())
                HorizontalDivider(

                )
                TdInfoColumn(
                    modifier = Modifier
                        .fillMaxWidth(),
                    label = "Email", value = userDetail?.emailId.orDash())

                HorizontalDivider(

                )
                TdInfoColumn(
                    modifier = Modifier
                        .fillMaxWidth(),
                    label = "Gender", value = userDetail?.gender.orDash())

                HorizontalDivider(

                )
                TdInfoColumn(
                    modifier = Modifier
                        .fillMaxWidth(),
                    label = "Phone",
                    value = userDetail?.contact.orDash()
                )
                if (userDetail?.sameAsContact() == true && userDetail.whatsAppContact?.isNotBlank() == true) {
                    HorizontalDivider(

                    )
                    TdInfoColumn(
                        modifier = Modifier
                            .fillMaxWidth(),
                        label = "Whatsapp",
                        value = userDetail.whatsAppContact.orDash()
                    )
                }
            }
        }


        /* Column(
             modifier = Modifier
                 .fillMaxWidth()
                 .clip(RoundedCornerShape(TdResDimens.dp20))
                 .background(
                     color = MaterialTheme.colorScheme.surface
                 ) // Round top corners
                 .padding(horizontal = TdResDimens.dp20, vertical = TdResDimens.dp20),
             verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)
         ) {


             Spacer(modifier = Modifier.height(2.dp))





         }*/
    }

}

@Preview()
@Composable
fun UserInfoCardPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            UserInfoCard(
                userDetail = DummyDataUser.USER_DETAIL
            )

            UserInfoCard(
                userDetail = DummyDataUser.USER_DETAIL,
                isForEdit = true
            )

        }
    }
}