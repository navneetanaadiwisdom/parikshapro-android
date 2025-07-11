package com.parikshapro.library.ui.pages.students.parts


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

/**
 * Created by Niraj on 10/07/2025
 */
@Composable
fun StudentSeatAllocationCard(student: StudentRM) {
    student.seatAllocation?.let { seat ->
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(TdResDimens.dp20))
                .background(
                    color = MaterialTheme.colorScheme.secondary
                ) // Round top corners
                .padding(horizontal = TdResDimens.dp20, vertical = TdResDimens.dp20),
//        shape = RoundedCornerShape(16.dp),
//        colors = MaterialTheme.colorScheme.background,
        ) {
            Column( verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)
            ) {
                Text("Seat Allocation", color = Color.White)
                Spacer(Modifier.height(8.dp))
                Text(
                    "Common Library",
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .background(Color.White, RoundedCornerShape(6.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text("${seat.seatNumber}", color = Color.Black)
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Spacer(Modifier.width(12.dp))
                    Text("Morning", color = Color.White)
                    Spacer(Modifier.width(6.dp))
                    Text("Evening", color = Color.White)
                }
            }

        }
    }
}



@Preview()
@Composable
fun StudentSeatAllocationCardPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            StudentSeatAllocationCard(
                student = DummyDataStudent.STUDENT
            )

        }
    }
}