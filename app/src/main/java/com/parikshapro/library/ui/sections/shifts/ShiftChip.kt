package com.parikshapro.library.ui.sections.shifts

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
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
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.pages.shifts.list.ShiftsScreen
import com.parikshapro.library.ui.pages.shifts.list.ShiftsUiState
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 30/06/2025
 */
@Composable
fun ShiftChip(
    shift: ShiftRM,
    selected: Boolean = false,
    onClick: () -> Unit = {}
) {
    Box(
    modifier = Modifier
    .clip(RoundedCornerShape(12.dp))
    .background(
    if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.1f) else Color.Transparent,
    shape = RoundedCornerShape(12.dp)
    )
    .border(
    width = 1.dp,
    color = if (selected) Color.Transparent else MaterialTheme.colorScheme.primary,
    shape = RoundedCornerShape(12.dp)
    )
    .clickable(onClick = onClick)
    .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (selected) {
                Icon(
                    Icons.Default.Check,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = Color(0xFF9C27B0)
                )
                Spacer(Modifier.width(4.dp))
            }
            Text("${shift.startTime} – ${shift.endTime}", color = MaterialTheme.colorScheme.onSurface)
        }
    }
}

@Preview()
@Composable
fun ShiftsScreenPreview() {



    var shift =   ShiftRM(
        id = 204,
        officeId = null,
        shiftName = "dsds",
        startTime = "09:53",
        endTime = "04:53",
        amountPerMonth = 500.00,
        isActive = true
    )
    ParikshaProLibraryTheme(darkTheme = true) {
        ShiftChip( shift = shift)
    }
}
