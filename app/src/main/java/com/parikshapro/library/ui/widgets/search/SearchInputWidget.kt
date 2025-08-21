package com.parikshapro.library.ui.widgets.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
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
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField


/**
 * Created by Niraj on 27/06/2025
 */
@Composable
fun SearchInputWidget(
    modifier: Modifier = Modifier, query: String = "",
    hint: String = "type ..",
    onQueryChange: (String) -> Unit = {},
    trailingIcon: @Composable (() -> Unit)? = null,
    disableTypingForClick: Boolean = false,

//    badge:
) {


    TdOutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
//        label = hint,
        modifier = modifier
            .height(56.dp),
        disableTypingForClick = disableTypingForClick,
        shape = RoundedCornerShape(24.dp),
        singleLine = true,
        placeholder = {
            Text(
                hint,
                style = TdResTextStyles.h5,
                color = MaterialTheme.colorScheme.onSurface.copy(0.6f)
            )
        },
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
            focusedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
            unfocusedBorderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
            focusedBorderColor = MaterialTheme.colorScheme.primary
        ),
        disableTypingColors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
            focusedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
            unfocusedBorderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            disabledTextColor = MaterialTheme.colorScheme.onSurface,
            disabledBorderColor = MaterialTheme.colorScheme.primary,
            disabledLabelColor = MaterialTheme.colorScheme.onSurface,
            disabledContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
            disabledTrailingIconColor = MaterialTheme.colorScheme.primary,
        ),
        leadingIcon = {
            Icon(
                painterResource(R.drawable.ic_if_search),
                contentDescription = null,
                modifier = Modifier.size(TdResDimens.dp20),
                tint = MaterialTheme.colorScheme.primary
            )
        },
        trailingIcon = {
            trailingIcon?.invoke()
        }
    )

   /* OutlinedTextField(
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
            unfocusedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
            focusedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
            unfocusedBorderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
            focusedBorderColor = MaterialTheme.colorScheme.primary
        ),
        modifier = modifier
            .height(56.dp),
        shape = RoundedCornerShape(24.dp),
        singleLine = true,
        trailingIcon = {
            trailingIcon?.invoke()
        }
    )*/
}


@Preview()
@Composable
fun OfficeSelectorButtonPreview() {


    ParikshaProLibraryTheme(darkTheme = true) {

        Column(verticalArrangement = Arrangement.spacedBy(32.dp)) {

            SearchInputWidget()
            SearchInputWidget(
                disableTypingForClick = true
            )
        }

    }
}