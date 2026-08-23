package com.parikshapro.library.ui.student.pages.dashboard.spaces

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.student.pages.dashboard.spaces.parts.StudentSpaceLibraryHeader
import com.parikshapro.library.ui.student.pages.dashboard.spaces.parts.StudentSpaceLockerCard
import com.parikshapro.library.ui.student.pages.dashboard.spaces.parts.StudentSpacePendingJoinCard
import com.parikshapro.library.ui.student.pages.dashboard.spaces.parts.StudentSpaceSeatCard
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

/**
 * Created by Niraj on 20-06-2026
 */

@Composable
fun StudentSpaceItem(
    space: StudentSpaceRM,
    modifier: Modifier = Modifier,
    onCancelJoin: () -> Unit = {},
    onMoreSeat: () -> Unit = {},
    onCancelSeatPending: () -> Unit = {},
    onEditSeatPending: () -> Unit = {},
    onCancelSeatRemove: () -> Unit = {},
    onMoreLocker: () -> Unit = {},
    onCancelLockerPending: () -> Unit = {},
    onEditLockerPending: () -> Unit = {},
    onCancelLockerRemove: () -> Unit = {}
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
    ) {
        StudentSpaceLibraryHeader(
            name = space.library.name,
            imageUrl = space.library.imageUrl
        )
        
        if (space.isPendingJoin) {
            StudentSpacePendingJoinCard(onCancel = onCancelJoin)
        } else {
            space.seatAllocation?.let { seat ->
                StudentSpaceSeatCard(
                    allocation = seat,
                    onMoreClick = onMoreSeat,
                    onCancelPending = onCancelSeatPending,
                    onEditPending = onEditSeatPending,
                    onCancelRemove = onCancelSeatRemove
                )
            }
            
            space.lockerAllocation?.let { locker ->
                StudentSpaceLockerCard(
                    allocation = locker,
                    onMoreClick = onMoreLocker,
                    onCancelPending = onCancelLockerPending,
                    onEditPending = onEditLockerPending,
                    onCancelRemove = onCancelLockerRemove
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudentSpaceItemPendingJoinPreview() {
    ParikshaProLibraryTheme {
        StudentSpaceItem(
            space = dummySpaces[0],
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StudentSpaceItemAllocatedPreview() {
    ParikshaProLibraryTheme {
        StudentSpaceItem(
            space = dummySpaces[1],
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StudentSpaceItemPendingChangesPreview() {
    ParikshaProLibraryTheme {
        StudentSpaceItem(
            space = dummySpaces[2],
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StudentSpaceItemPendingRemovePreview() {
    ParikshaProLibraryTheme {
        StudentSpaceItem(
            space = dummySpaces[3],
            modifier = Modifier.padding(16.dp)
        )
    }
}
