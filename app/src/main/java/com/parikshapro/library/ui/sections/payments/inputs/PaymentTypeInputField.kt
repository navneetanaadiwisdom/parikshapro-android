package com.parikshapro.library.ui.sections.payments.inputs

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
fun PaymentTypeInputField(
    modifier: Modifier = Modifier,
    value: String =  DataConstants.Payment.TYPE_MONTHLY_FEE,
    onValueChange: (String) -> Unit = { },
    enabled: Boolean = true
    ) {
    var expandedState by remember { mutableStateOf(false) }
    val selectedLabel = remember(value) {
        DataConstants.Payment.TYPE_LABELS.find { it.first == value }?.second ?: value
    }
    Box(modifier = modifier) {
        TdOutlinedTextField(
//                    modifier = Modifier.weight(1f),
            modifier = Modifier
                .fillMaxWidth()
                .clickable(enabled = enabled) { expandedState = true },
            label = "Payment Type",
            disableTypingForClick = enabled,
            value = selectedLabel,
            enabled = enabled,
            onValueChange = {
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
            DataConstants.Payment.TYPE_LABELS.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option.second) },
                    onClick = {
//                        Timber.d("expandedGender ${expandedState}")
                        onValueChange.invoke( option.first)
                        expandedState = false
                    }
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PaymentTypeInputFieldPreview() {
    var state = remember {
        mutableStateOf(DummyDataPayment.FORM_EDIT)
    }
    ParikshaProLibraryTheme(
        darkTheme = true
    ) {
        Box(

            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surface
                ),
        ) {
            PaymentTypeInputField()
        }

    }
}