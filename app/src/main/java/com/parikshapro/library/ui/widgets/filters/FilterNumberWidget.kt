package com.parikshapro.library.ui.widgets.filters

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation.Companion.keyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.types.filters.FilterDateRange
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import timber.log.Timber


/**
 * Created by Niraj on 29-10-2025
 */
@Composable
fun FilterNumberWidget(
    modifier: Modifier = Modifier,
    label: String = "",
    hint: String = "type ..",

    isClearable: Boolean = false,
    value: Number? = null,
    onValueChange: (Int?) -> Unit = {},
    onClear: () -> Unit = {},
) {


    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(
            TdResDimens.dp6
        )
    )
    {
        if (label.isNotBlank()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    label,
                    modifier = Modifier.padding(start = 8.dp),
                    style = TdResTextStyles.h6,
                    color = MaterialTheme.colorScheme.onSurface
                )
                /*if (uiState.studentFilters.status != null) {
                MiniButtonWidget(
                    label = "Clear"
                ) {
                    onClearOffice.invoke()
                }
            }*/
            }
        }

        FilterInputWidget(
            modifier = Modifier.fillMaxWidth(),
//    selectedLabel: String? = null,
            hint = hint,
            isClearable = isClearable,

            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//        label = label,
            value = value?.toString() ?: "",
            onValueChange = {
                val number = it.toIntOrNull()  // or .toIntOrNull()
                Timber.d("onValueChange: ${it} ${number}")
                onValueChange(number)
//            onValueChange.invoke(it.)
            },
            onClickRemove = onClear
        )

    }
}


@Preview()
@Composable
fun FilterNumberWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FilterNumberWidget(
                modifier = Modifier.fillMaxWidth()
            )




            FilterNumberWidget(
                modifier = Modifier.fillMaxWidth(),
                label = "Locker Number",
                value = 23
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterNumberWidget(
                    isClearable = true,
                    value = 45,
                )
                FilterNumberWidget(
                    isClearable = true,
//                    selectedLabel = "Selected"
                )
            }
        }


    }
}