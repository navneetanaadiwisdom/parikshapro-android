package com.parikshapro.library.ui.sections.payments.inputs

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataPayment
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField


/**
 * Created by Niraj on 26-07-2025
 */
@Composable
fun PaymentModeInputField (
    modifier: Modifier = Modifier,
    value: String =  DataConstants.Payment.MODE_CASH,
    onValueChange: (String) -> Unit = { },
    enabled: Boolean = true
    ) {
    var expandedState by remember { mutableStateOf(false) }
    val selectedLabel = remember(value) {
        DataConstants.Payment.MODE_LABELS.find { it.first == value }?.second ?: value
    }
    Box(modifier = modifier) {
        TdOutlinedTextField(
//                    modifier = Modifier.weight(1f),
            modifier = Modifier
                .fillMaxWidth()
                .clickable(enabled = enabled) { expandedState = true },
            label = "Mode",
            disableTypingForClick = enabled,
            value = selectedLabel,
            enabled = enabled,
            onValueChange = {
//                        formState.value =
//                            formState.value.copy(state = it.trimStart().trimEnd())
//                text = it
//                it.toIntOrNull()?.let(onValueChange)
            },
            trailingIcon = {
                if (enabled) {
                    Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                }
            }
        )
        DropdownMenu(
            expanded = expandedState,
            onDismissRequest = { expandedState = false }
        ) {
            DataConstants.Payment.MODE_LABELS.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option.second) },
                    onClick = {
//                        Timber.d(" ${expandedState}")
                        onValueChange.invoke( option.first)
                        expandedState = false
                    }
                )
            }
        }
    }
}


@Preview(showBackground = false)
@Composable
fun PaymentModeInputFieldPreview() {
    var state = remember {
        mutableStateOf(DummyDataPayment.FORM_EDIT)
    }
    ParikshaProLibraryTheme(
        darkTheme = true
    ) {
        Column(

            modifier = Modifier
                .fillMaxWidth()
        ) {
            PaymentModeInputField()
        }

    }
}