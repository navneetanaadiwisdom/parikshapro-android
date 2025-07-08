package com.parikshapro.library.ui.pages.students.list.parts

import android.R.attr.name
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.pages.offices.list.parts.OfficeItem
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 9/07/2025
 */
@Composable
fun StudentItem( student: StudentRM,
                 onEdit: () -> Unit = {},
                 onDelete: () -> Unit = {},
                 onAssignLibraryClick: () -> Unit = {},
                 onOptionsClick: () -> Unit = {},
                 onPaymentClick: () -> Unit ={}) {

    val name = listOfNotNull(student.firstName, student.middleName, student.lastName).joinToString(" ")
    val avatarUrl = student.photoPath
    val phone = student.contact.orEmpty()
    val email = student.emailId.orEmpty()

    val libraryName = student.officeId?.let { "Common Library" } // Replace with actual mapping if needed
    val seatNo = student.seatAllocation?.seatNumber
    val shifts = student.seatAllocation?.shiftId
        ?.split(",")
        ?.map { shiftId -> shiftId.trim() } ?: emptyList()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            // Avatar
            if (!avatarUrl.isNullOrBlank()) {
                AsyncImage(
                    model = avatarUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .border(1.dp, Color.Gray.copy(alpha = 0.2f), CircleShape),
                    contentScale = ContentScale.Crop
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFECECEC)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = name.firstOrNull()?.uppercase() ?: "",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.Black
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text("$phone, $email", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }

            IconButton(onClick = onOptionsClick) {
                Icon(painterResource(R.drawable.ic_if_more_circle), contentDescription = "Options")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (student.officeId != null) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFFFF5D3))
                    .padding(12.dp)
            ) {
                Text(libraryName ?: "", fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Seat No  : $seatNo", style = MaterialTheme.typography.bodySmall)
                Text("Shift     : ${shifts.joinToString(", ")}", style = MaterialTheme.typography.bodySmall)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .align(Alignment.End)
                    .clip(CircleShape)
                    .background(Color(0xFFFFE7AC))
                    .clickable { onPaymentClick() }
                    .padding(10.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_if_payments),
                    contentDescription = "Payment",
                    tint = Color.Black,
                    modifier = Modifier.size(16.dp)
                )
            }
        } else {
            Text("No Library Connected", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFEFE2FF))
                    .clickable { onAssignLibraryClick() }
                    .padding(vertical = 12.dp, horizontal = 16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Assign Library", modifier = Modifier.weight(1f))
                    Icon(Icons.Default.Add, contentDescription = "Add")
                }
            }
        }
    }
}



@Preview()
@Composable
fun StudentItemPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {
        StudentItem(
            student = student
        )
    }
}