package com.parikshapro.library.ui.pages.account.parts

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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataTenant
import com.parikshapro.library.data.dummy.DummyDataUser
import com.parikshapro.library.types.users.UserDetailRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.readableDate
import com.parikshapro.library.utils.orDashIfBlank
import com.parikshapro.library.utils.orDefaultIfBlank


/**
 * Created by Niraj on 15/08/2025
 */
@Composable
fun UserDetailsHeaderCard(userDetail: UserDetailRM, modifier: Modifier = Modifier) {
    Row(
        modifier ,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(
            TdResDimens.dp12
        )
    ) {
        StudentAvatarWidget(
            photoPath = userDetail.photoPath,
            size = TdResDimens.dp96,
            name = userDetail.getFirstAndLastName()
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)
        ) {
            Text(
                userDetail.getFirstAndLastName().orDefaultIfBlank("Unknown"),
                style = TdResTextStyles.h4Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                userDetail.getContactAndEmail().orDashIfBlank(),
                style = TdResTextStyles.h5,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )

        }
    }

}

@Preview()
@Composable
fun UserDetailsHeaderCardPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            UserDetailsHeaderCard(
                userDetail = DummyDataUser.USER_DETAIL
            )

        }
    }
}