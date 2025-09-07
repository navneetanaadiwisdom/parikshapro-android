package com.parikshapro.library.ui.widgets.info

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.EditButtonWidget


/**
 * Created by Niraj on 14-08-2025
 */
@Composable
fun TdInfoCard(
    modifier: Modifier = Modifier,
    isForEdit: Boolean = false,
    headerLabel: String? = null,
    onEdit: () -> Unit = {},
    editContent: @Composable (() -> Unit)? = null,
    content: @Composable (() -> Unit) = {}
) {

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                headerLabel ?: "",
                modifier = Modifier
                    .weight(1f)
                    .padding(start = TdResDimens.dp8),
                style = TdResTextStyles.h5Medium, color = MaterialTheme.colorScheme.onSurface
            )
            if (isForEdit)
                if(editContent!=null)editContent() else EditButtonWidget(
                    onClick = onEdit
                )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(TdResDimens.dp20))
                .background(
                    color = MaterialTheme.colorScheme.surface
                ) // Round top corners
                .padding(horizontal = TdResDimens.dp20, vertical = TdResDimens.dp20),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)
        ) {
            content.invoke()

        }
    }

}


@Preview()
@Composable
fun TdInfoCardPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12),
        ) {
            TdInfoCard(
                headerLabel = "Basic",
                isForEdit = true

            )

            TdInfoCard(
                headerLabel = "Basic",
                isForEdit = false

            )

        }
    }
}