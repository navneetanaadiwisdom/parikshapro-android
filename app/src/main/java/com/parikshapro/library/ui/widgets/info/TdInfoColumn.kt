package com.parikshapro.library.ui.widgets.info

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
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
 * Created by Niraj on 14-08-2025
 */
@Composable
fun TdInfoColumn(
    modifier: Modifier =  Modifier,
    label: String,
    value: String,
    trailingIcon: @Composable (() -> Unit)? = null
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                label,
                style = TdResTextStyles.h6,
                color = MaterialTheme.colorScheme.onSurface.copy(0.6f)
            )

            Text(value, style = TdResTextStyles.h5, color = MaterialTheme.colorScheme.onSurface)

        }
        trailingIcon?.invoke()
    }
}

@Preview()
@Composable
fun TdInfoColumnPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12),
        ) {
            TdInfoColumn(
                label = "Sd",
                value = "Dsds",
                trailingIcon = {
                    Icon(
                        painterResource(R.drawable.ic_if_whatsapp),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface.copy(0.4f)
                    )
                }
            )

        }
    }
}