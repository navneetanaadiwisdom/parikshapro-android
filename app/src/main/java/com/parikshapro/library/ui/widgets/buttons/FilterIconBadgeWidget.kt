package com.parikshapro.library.ui.widgets.buttons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 17-08-2025
 */
@Composable
fun FilterIconBadgeWidget(
    modifier: Modifier = Modifier,
    count: Int,
    onClick: () -> Unit = {}
) {
    BadgedBox(
        modifier = modifier,

        badge = {
            if (count > 0) {
                Badge(
                    containerColor = MaterialTheme.colorScheme.primary, // light red background
                    contentColor = Color.White
                ) {
                    Text(
                        text = if (count > 999) "${count / 1000}k" else count.toString(),
                        style = TdResTextStyles.caption
                    )
                }
            }
        }
    ) {

        IconButton(
            modifier = Modifier
                .size(32.dp) // adjust size as needed

                .padding(0.dp)
            ,
            onClick = onClick
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_if_filter_search), // your bell icon
                contentDescription = "Notifications",
                tint = MaterialTheme.colorScheme.primary // blue
            )
        }
    }
}

@Preview()
@Composable
fun FilterIconBadgePreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(
            modifier = Modifier.defaultMinSize(64.dp),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12),
            horizontalAlignment = Alignment.Start
        ) {
            FilterIconBadgeWidget(
                count = 0

            )
            FilterIconBadgeWidget(
                count = 1

            )

            FilterIconBadgeWidget(
                count = 101

            )


        }
    }
}