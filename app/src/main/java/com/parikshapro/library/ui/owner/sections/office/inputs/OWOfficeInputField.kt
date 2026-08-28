package com.parikshapro.library.ui.owner.sections.office.inputs

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.office.selector.OfficeSelectorModal
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField
import timber.log.Timber

/**
 * Created by Niraj Agent on 28-08-2026
 */
@Composable
fun OWOfficeInputField(
    modifier: Modifier = Modifier,
    value: OfficeRM? = null,
    restrictSelectorIfInitial: Boolean = false,
    isMock: Boolean = false,
    onValueChange: (OfficeRM?) -> Unit = { },
) {
    val showOfficeSelector = remember { mutableStateOf(false) }
    val isSelectorEnabled = !restrictSelectorIfInitial

    Timber.d("#allocation OWOfficeInputField: value $value")
    if (showOfficeSelector.value) {
        OfficeSelectorModal(
            selectedOffice = value,
            isGlobal = false,
            isMock = isMock,
            dismissTouchOutside = {
                showOfficeSelector.value = false
            },
            onDone = {
                onValueChange.invoke(it)
                showOfficeSelector.value = false
            }
        )
    }

    TdOutlinedTextField(
        modifier = modifier
            .then(if (isSelectorEnabled) Modifier.clickable {
                showOfficeSelector.value = true
            } else Modifier),
        label = if (value?.name != null) "Office" else "",
        placeholder = {
            Text(
                "Select Office",
                style = TdResTextStyles.h5,
                color = MaterialTheme.colorScheme.onSurface.copy(0.6f)
            )
        },
        readOnly = !isSelectorEnabled,
        disableTypingForClick = isSelectorEnabled,
        value = value?.name ?: "",
        onValueChange = {},
        trailingIcon = if (isSelectorEnabled) {
            {
                Icon(Icons.Default.ArrowDropDown, contentDescription = null)
            }
        } else null
    )
}

@Preview(showBackground = false)
@Composable
fun OWOfficeInputFieldPreview() {
    ParikshaProLibraryTheme(darkTheme = true) {
        Column(modifier = Modifier.fillMaxWidth()) {
            OWOfficeInputField(modifier = Modifier.fillMaxWidth())
        }
    }
}
