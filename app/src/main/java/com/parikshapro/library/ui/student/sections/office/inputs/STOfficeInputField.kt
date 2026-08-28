package com.parikshapro.library.ui.student.sections.office.inputs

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
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.student.sections.office.selector.STOfficeSelectorModal
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField

/**
 * Created by Niraj Agent on 27-08-2026
 */
@Composable
fun STOfficeInputField(
    tenantId: String?,
    modifier: Modifier = Modifier,
    value: OfficeRM? = null,
    onValueChange: (OfficeRM?) -> Unit = { },
) {
    val showOfficeSelector = remember { mutableStateOf(false) }

    if (showOfficeSelector.value) {
        STOfficeSelectorModal(
            tenantId = tenantId,
            selectedOffice = value,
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
        modifier = modifier.clickable {
            showOfficeSelector.value = true
        },
        label = if (value?.name != null) "Office" else "",
        placeholder = {
            Text(
                "Select Office",
                style = TdResTextStyles.h5,
                color = MaterialTheme.colorScheme.onSurface.copy(0.6f)
            )
        },
        readOnly = true,
        disableTypingForClick = true,
        value = value?.name ?: "",
        onValueChange = {},
        trailingIcon = {
            Icon(Icons.Default.ArrowDropDown, contentDescription = null)
        }
    )
}

@Preview(showBackground = false)
@Composable
fun STOfficeInputFieldPreview() {
    ParikshaProLibraryTheme(darkTheme = true) {
        Column(modifier = Modifier.fillMaxWidth()) {
            STOfficeInputField(tenantId = "test")
        }
    }
}
