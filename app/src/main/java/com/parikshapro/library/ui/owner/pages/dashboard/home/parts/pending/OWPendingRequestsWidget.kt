package com.parikshapro.library.ui.owner.pages.dashboard.home.parts.pending

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

/**
 * Created by Niraj Agent on 26-08-2026
 */

@Composable
fun OWPendingRequestsWidget(
    modifier: Modifier = Modifier,
    joiningRequestsCount: Int = 0,
    joiningRequestAvatars: List<String?> = emptyList(),
    onJoiningRequestsClick: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(TdResDimens.dp24))
            .border(
                width = 1.dp,
                color = TdResColors.ParikshaProPurple.copy(alpha = 0.5f),
                shape = RoundedCornerShape(TdResDimens.dp24)
            )
            .background(TdResColors.ParikshaProPurple.copy(alpha = 0.05f))
            .padding(TdResDimens.dp20)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_if_info_circle),
                contentDescription = null,
                tint = TdResColors.ParikshaProPurple,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = "Pending Requests",
                style = TdResTextStyles.h6Medium,
                color = TdResColors.ParikshaProPurple
            )
        }

        Spacer(modifier = Modifier.height(TdResDimens.dp16))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(TdResDimens.dp20))
                .background(MaterialTheme.colorScheme.surface)
        ) {
            PendingRequestItem(
                label = "$joiningRequestsCount Student Joining Requests",
                avatars = joiningRequestAvatars,
                onClick = onJoiningRequestsClick
            )

            // Placeholder for Seat Update Requests as per design
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = TdResDimens.dp16),
                thickness = 0.5.dp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f)
            )
            
            PendingRequestItem(
                label = "1 Seat Update Requests",
                avatars = joiningRequestAvatars.take(1),
                onClick = {}
            )

            HorizontalDivider(
                modifier = Modifier.padding(horizontal = TdResDimens.dp16),
                thickness = 0.5.dp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f)
            )

            PendingRequestItem(
                label = "5 Locker Updates request",
                avatars = joiningRequestAvatars,
                onClick = {}
            )
        }
    }
}

@Composable
private fun PendingRequestItem(
    label: String,
    avatars: List<String?>,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(TdResDimens.dp16),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = TdResTextStyles.p1,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy((-8).dp)
        ) {
            avatars.forEach { avatar ->
                StudentAvatarWidget(
                    photoPath = avatar,
                    size = 24.dp,
                    name = "",
                    isCircular = true,
                    modifier = Modifier.border(1.dp, MaterialTheme.colorScheme.surface, CircleShape)
                )
            }
        }

        Spacer(modifier = Modifier.width(TdResDimens.dp8))

        Icon(
            painter = painterResource(id = R.drawable.ic_if_arrow_right),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(16.dp)
        )
    }
}

@Preview
@Composable
fun OWPendingRequestsWidgetPreview() {
    ParikshaProLibraryTheme(darkTheme = true) {
        Box(Modifier.padding(20.dp)) {
            OWPendingRequestsWidget(
                joiningRequestsCount = 4,
                joiningRequestAvatars = listOf(null, null, null)
            )
        }
    }
}
