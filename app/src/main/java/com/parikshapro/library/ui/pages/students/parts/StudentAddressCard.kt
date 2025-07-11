package com.parikshapro.library.ui.pages.students.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataPayment
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResShapes
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 10/07/2025
 */
@Composable
fun StudentAddressCard(student: StudentRM) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(TdResDimens.dp20))
            .background(
                color = MaterialTheme.colorScheme.surface
            ) // Round top corners
            .padding(horizontal = TdResDimens.dp20, vertical = TdResDimens.dp20),
//        shape = RoundedCornerShape(16.dp),
//        colors = MaterialTheme.colorScheme.background,
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)) {
            Text("Address", style = TdResTextStyles.h5Medium, color = MaterialTheme.colorScheme.onSurface)

            Spacer(modifier = Modifier.height(2.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8)) {

                Text(
                    "Line",
                    modifier = Modifier.defaultMinSize(TdResDimens.dp56),
                    style = TdResTextStyles.h6,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
                Text(
                    ":",
                    style = TdResTextStyles.h6,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
                Text(
                    student.address.orEmpty(),
                    style = TdResTextStyles.h6,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8)) {

                Text(
                    "City",
                    modifier = Modifier.defaultMinSize(TdResDimens.dp56),
                    style = TdResTextStyles.h6,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
                Text(
                    ":",
                    style = TdResTextStyles.h6,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
                Text(
                    "${ student.city.orEmpty() }, ${student.zipcode}",
                    style = TdResTextStyles.h6,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }


            Row(horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8)) {

                Text(
                    "State",
                    modifier = Modifier.defaultMinSize(TdResDimens.dp56),
                    style = TdResTextStyles.h6,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
                Text(
                    ":",
                    style = TdResTextStyles.h6,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
                Text(
                    "${student.state.orEmpty()}, ${student.country.orEmpty()}",
                    style = TdResTextStyles.h6,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }



        }
    }
}

@Preview()
@Composable
fun StudentAddressCardPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            StudentAddressCard(
                student = DummyDataStudent.STUDENT
            )

        }
    }
}