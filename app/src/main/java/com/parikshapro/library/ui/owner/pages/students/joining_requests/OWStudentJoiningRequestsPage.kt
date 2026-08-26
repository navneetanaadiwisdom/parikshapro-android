package com.parikshapro.library.ui.owner.pages.students.joining_requests

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.parikshapro.library.types.students.OWJoinLibraryRequestRM
import com.parikshapro.library.ui.owner.pages.students.joining_requests.parts.OWStudentJoiningRequestAlerts
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.widgets.v2.buttons.SolidMiniButtonV2Widget
import de.palm.composestateevents.EventEffect

/**
 * Created by AI Agent on 26-08-2026
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OWStudentJoiningRequestsPage(
    viewModel: OWStudentJoiningRequestsViewModel,
    onBack: () -> Unit,
    onOpenStudent: (Int) -> Unit
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    OWStudentJoiningRequestAlerts(
        successRequest = uiState.successRequest,
        onOpenStudent = onOpenStudent,
        onDismiss = viewModel::onDismissSuccess
    )

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Student Joining Requests",
                        style = TdResTextStyles.h5Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(TdResDimens.dp16),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
        ) {
            items(uiState.requests, key = { it.id ?: 0 }) { request ->
                OWJoiningRequestItem(
                    request = request,
                    onAccept = { viewModel.approveRequest(request) }
                )
            }
        }
    }
}

@Composable
private fun OWJoiningRequestItem(
    request: OWJoinLibraryRequestRM,
    onAccept: () -> Unit
) {
    val student = request.student ?: return

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(TdResDimens.dp20))
            .background(MaterialTheme.colorScheme.surface)
            .padding(TdResDimens.dp12),
        verticalAlignment = Alignment.CenterVertically
    ) {
        StudentAvatarWidget(
            photoPath = student.photoPath,
            size = TdResDimens.dp48,
            name = student.getFirstAndLastName(),
            isCircular = true
        )

        Spacer(modifier = Modifier.width(TdResDimens.dp12))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = student.getFirstAndLastName(),
                style = TdResTextStyles.h6Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = student.getContactInfo(),
                style = TdResTextStyles.p2,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
        }

        SolidMiniButtonV2Widget(
            label = "Accept",
            colorPrimary = TdResColors.ParikshaProPurple.copy(alpha = 0.1f),
            colorText = TdResColors.ParikshaProPurple,
            enabled = true,
            onClick = onAccept
        )
    }
}
