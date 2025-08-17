package com.parikshapro.library.ui.widgets.search

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
 * Created by Niraj on 27/06/2025
 */
@Composable
fun SearchInputWidget(
    modifier: Modifier = Modifier, query: String = "",
    hint: String = "type ..",
    onQueryChange: (String) -> Unit = {},
    trailingIcon: @Composable (() -> Unit)? = null
//    badge:
) {

    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        placeholder = {
            Text(
                hint,
                style = TdResTextStyles.h5,
                color = MaterialTheme.colorScheme.onSurface.copy(0.6f)
            )
        },
        leadingIcon = {
            Icon(
                painterResource(R.drawable.ic_if_search),
                contentDescription = null,
                modifier = Modifier.size(TdResDimens.dp20),
                tint = MaterialTheme.colorScheme.primary
            )
        },
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor =  MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
            focusedContainerColor =  MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
            unfocusedBorderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
            focusedBorderColor = MaterialTheme.colorScheme.primary
        ),
        modifier = modifier
            .height(56.dp),
        shape = RoundedCornerShape(24.dp),
        singleLine = true,
        trailingIcon= {
            trailingIcon?.invoke()
        }
    )
}


@Preview()
@Composable
fun OfficeSelectorButtonPreview() {


    ParikshaProLibraryTheme(darkTheme = true) {
        SearchInputWidget()
    }
}