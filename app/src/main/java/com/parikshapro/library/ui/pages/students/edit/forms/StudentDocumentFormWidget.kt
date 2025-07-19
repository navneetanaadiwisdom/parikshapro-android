package com.parikshapro.library.ui.pages.students.edit.forms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.EditButtonWidget
import com.parikshapro.library.ui.widgets.buttons.SubmitButtonWidget
import com.parikshapro.library.ui.widgets.images.DocumentPickerWidget
import com.parikshapro.library.ui.widgets.images.DocumentViewerWidget
import timber.log.Timber


/**
 * Created by Niraj on 17-07-2025
 */
@Composable
fun StudentDocumentFormWidget(
    modifier: Modifier = Modifier,
    formState: MutableState<StudentDocumentFormState>,
    onCancel: () -> Unit = {},
    onSubmit: () -> Unit = {}) {


    Column(
        modifier
            .fillMaxWidth()
            .padding(20.dp),
//        verticalAlignment = Alignment.CenterVertically,
        verticalArrangement = Arrangement.spacedBy(
            TdResDimens.dp12
        )
    ) {


        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Documents",
                modifier = Modifier.weight(1f),
                style = TdResTextStyles.h4Medium, color = MaterialTheme.colorScheme.onSurface
            )

        }

        Spacer(Modifier.height(16.dp))
        Text(
            "Government Id",
            style = TdResTextStyles.h6,
            color = MaterialTheme.colorScheme.onSurface
        )

        DocumentPickerWidget(
            imageUrl = if (formState.value.govtIdPath?.isNotBlank() == true) DataConstants.URLS.PHOTO + formState.value.govtIdPath else null,
            imageUri = formState.value.govtIdUri,

            onPicked = {
                if(it!=null) {
                    Timber.d("Image Picked ${it.path}")
                    formState.value = formState.value.copy(
                        govtIdUri = it,
                        govtIdSynced = false
                    )
                }
            }
        )

        Spacer(Modifier.height(16.dp))
        Text(
            "Signature",
            style = TdResTextStyles.h6,
            color = MaterialTheme.colorScheme.onSurface
        )

        DocumentPickerWidget(
            imageUrl = if (formState.value.signaturePath?.isNotBlank() == true) DataConstants.URLS.PHOTO + formState.value.signaturePath else null,
            imageUri = formState.value.signatureUri,

            onPicked = {
                if(it!=null) {
                    Timber.d("Image Picked ${it.path}")
                    formState.value = formState.value.copy(
                        signatureUri = it,
                        signatureSynced = false
                    )
                }
            })

        Spacer(Modifier.height(24.dp))

        SubmitButtonWidget(
            submitLabel = "Save",
            isSubmitEnabled = formState.value.isEnabled,
            onSubmit = onSubmit,
            onCancel = onCancel

        )
    }
}

@Preview(showBackground = true)
@Composable
fun StudentDocumentFormWidgetPreview() {
    var state = remember {
        mutableStateOf(DummyDataStudent.FORM_DOCUMENT)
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
            StudentDocumentFormWidget(formState = state)
        }

    }
}