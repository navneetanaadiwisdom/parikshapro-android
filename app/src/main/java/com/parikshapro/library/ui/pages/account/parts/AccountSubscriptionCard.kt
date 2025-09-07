package com.parikshapro.library.ui.pages.account.parts

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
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
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataSubscriptions
import com.parikshapro.library.data.dummy.DummyDataUser
import com.parikshapro.library.types.subscriptions.ClientSubscriptionRM
import com.parikshapro.library.types.users.UserDetailRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.info.TdInfoCard
import com.parikshapro.library.ui.widgets.info.TdInfoColumn
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.readableDate
import com.parikshapro.library.utils.orDash


/**
 * Created by Niraj on 07-09-2025
 */
@Composable
fun AccountSubscriptionCard(modifier: Modifier = Modifier,
                            clientSubscription: ClientSubscriptionRM?,
                            onEdit: () -> Unit = {}) {
    TdInfoCard(
        modifier,
        headerLabel = "Subscription",
        isForEdit = true,
        editContent = {
            Box(
                modifier = Modifier
                    .wrapContentHeight()
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.16f))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = LocalIndication.current,
                        onClick = onEdit

                    )
                    .padding(horizontal = 12.dp, vertical = 8.dp),

                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Update Plan",
                    style = TdResTextStyles.buttonSmall,
                    color = MaterialTheme.colorScheme.onSurface

                )
            }
        }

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
            TdInfoColumn(label = "Plan Type", value = clientSubscription?.subscriptionDto?.planType?: DataConstants.SubscriptionPackage.PLAN_TYPE_FREE)
            HorizontalDivider(

            )
            TdInfoColumn(label = "Description", value = clientSubscription?.subscriptionDto?.description.orDash())
            HorizontalDivider(

            )
            TdInfoColumn(
                label = "Start Date",
                value = clientSubscription?.startDate.fromIsoToDateOrNull()?.readableDate().orDash()
            )
            HorizontalDivider(

            )
            TdInfoColumn(
                label = "End Date",
                value = clientSubscription?.endDate.fromIsoToDateOrNull()?.readableDate().orDash()
            )


        }
    }

}



@Preview()
@Composable
fun AccountSubscriptionCardPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            AccountSubscriptionCard(
                clientSubscription = DummyDataSubscriptions.clientSubscription
            )

            AccountSubscriptionCard(
                clientSubscription = DummyDataSubscriptions.clientSubscription,
//                isForEdit = true
            )

        }
    }
}