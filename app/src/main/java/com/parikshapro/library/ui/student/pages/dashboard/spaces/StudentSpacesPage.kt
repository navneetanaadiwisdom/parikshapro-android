package com.parikshapro.library.ui.student.pages.dashboard.spaces

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.branch.student.STDummyDataTenant
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.v2.buttons.AppIconButtonV2Widget

/**
 * Created by Niraj on 20-06-2026
 */

@Composable
fun StudentSpacesPage(
    viewModel: StudentSpacesViewModel = hiltViewModel()
) {
    StudentSpacesScreen(
        uiState = viewModel.uiState,
        onAddSpace = { /* TODO */ }
    )
}

@Composable
fun StudentSpacesScreen(
    uiState: StudentSpacesUiState,
    onAddSpace: () -> Unit = {}
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = TdResDimens.dp24, vertical = TdResDimens.dp16),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Spaces",
                    style = TdResTextStyles.h3SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                
                AppIconButtonV2Widget(
                    icon = {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_if_add),
                            contentDescription = "Add Space",
                            modifier = Modifier.size(TdResDimens.dp24)
                        )
                    },
                    enabled = true,
                    onClick = onAddSpace
                )
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = TdResDimens.dp24,
                end = TdResDimens.dp24,
                top = paddingValues.calculateTopPadding(),
                bottom = TdResDimens.dp24
            ),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp24)
        ) {
            items(uiState.spaces) { tenant ->
                StudentSpaceItemV2(
                    tenant = tenant,
                    onCancelJoin = { /* TODO */ },
                    onMoreSeat = { /* TODO */ },
                    onCancelSeatPending = { /* TODO */ },
                    onEditSeatPending = { /* TODO */ },
                    onMoreLocker = { /* TODO */ },
                    onCancelLockerPending = { /* TODO */ },
                    onEditLockerPending = { /* TODO */ }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudentSpacesPagePreview() {
    ParikshaProLibraryTheme {
        StudentSpacesScreen(
            uiState = StudentSpacesUiState(
                spaces = STDummyDataTenant.TENANTS
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StudentSpacesPageDarkPreview() {
    ParikshaProLibraryTheme(darkTheme = true) {
        StudentSpacesScreen(
            uiState = StudentSpacesUiState(
                spaces = STDummyDataTenant.TENANTS
            )
        )
    }
}
