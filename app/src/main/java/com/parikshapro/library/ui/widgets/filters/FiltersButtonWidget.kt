package com.parikshapro.library.ui.widgets.filters

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButtonDefaults.Icon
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
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 18-08-2025
 */
@Composable
fun FiltersButtonWidget(
    modifier: Modifier = Modifier,
    selectedLabel: String? = null,
    color: Color = MaterialTheme.colorScheme.onSurface,
    defaultLabel: String = "Add",
    isAddAction: Boolean = true,
    isDropdownAction: Boolean = false,
    isCompact: Boolean = false,
    isClearable: Boolean = false,
    disabled: Boolean = false,
    trailingIcon: @Composable (() -> Unit)? = null,
    onClickRemove: () -> Unit = {},
    onClick: () -> Unit = {},
) {

    val tint =
        if (disabled) MaterialTheme.colorScheme.onSurface.copy(0.24f) else TdResColors.blendColors(
            MaterialTheme.colorScheme.onSurface.copy(0.7f), color
        )
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(
                color.copy(
                    alpha = 0.08f
                )
            )
            .clickable {
                if (!disabled) {
                    onClick()
                }
            }
            .defaultMinSize(minHeight = if (isCompact) 36.dp else 48.dp)
            .padding(horizontal = 16.dp, vertical = 4.dp)
    ) {
        /*Checkbox(
            checked = isSelected,
            onCheckedChange = { onSelected(!isSelected) },
            colors = CheckboxDefaults.colors(checkedColor = TdResColors.ParikshaProGreen.copy(alpha = 0.5f))
        )*/

//        Spacer(Modifier.width(8.dp))
        Text(
            selectedLabel?.takeIf { it.isNotBlank() } ?: defaultLabel,
            modifier = Modifier.weight(1f).padding(start = 8.dp),
            style = TdResTextStyles.h5,
            color = tint
        )

        Spacer(Modifier.width(8.dp))

        if (trailingIcon != null) {
            trailingIcon.invoke()

        } else if (isClearable && selectedLabel != null) {

            IconButton(
                modifier = Modifier
                    .size(32.dp) // adjust size as needed
                    .padding(all = 0.dp),
                onClick = {
                    onClickRemove.invoke()
                }
            ) {
                Icon(
                    painterResource(R.drawable.ic_if_cancel),
                    contentDescription = null,
                    tint = tint,
                    modifier = Modifier.size(18.dp)
                )
            }
        } else if (isDropdownAction) {
            Icon(
                painterResource(R.drawable.ic_if_arrow_down),
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(18.dp)
            )
        } else if (selectedLabel != null) {
            Icon(
                painterResource(R.drawable.ic_if_tick_square),
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(18.dp)
            )
        } else if (isAddAction) {
            Icon(
                painterResource(R.drawable.ic_if_add),
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(18.dp)
            )
        }

    }
}

@Preview()
@Composable
fun FiltersButtonWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FiltersButtonWidget(
                modifier = Modifier.fillMaxWidth()
            )

            FiltersButtonWidget(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary
            )

            FiltersButtonWidget(
                modifier = Modifier.fillMaxWidth(),
                disabled = true
            )

            FiltersButtonWidget(
                modifier = Modifier.fillMaxWidth(),
                isDropdownAction = true
            )
            FiltersButtonWidget(
                modifier = Modifier.fillMaxWidth(),
                selectedLabel = "Selected"
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FiltersButtonWidget(
                    isClearable = true,
                    selectedLabel = "Selected",
                )
                FiltersButtonWidget(
                    isClearable = true,
//                    selectedLabel = "Selected"
                )
                FiltersButtonWidget(
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }


    }
}