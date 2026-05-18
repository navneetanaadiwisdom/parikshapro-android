package com.parikshapro.library.ui.pages.helpbook

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.DataHelpBook
import com.parikshapro.library.ui.pages.helpbook.parts.HelpbookHeroSection
import com.parikshapro.library.ui.pages.helpbook.parts.HelpbookInstructionItem
import com.parikshapro.library.ui.pages.shifts.list.ShiftsScreen
import com.parikshapro.library.ui.pages.shifts.list.ShiftsUiState
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import timber.log.Timber


/**
 * Created by Niraj on 13-08-2025
 */
@Composable
fun HelpbookPage(viewModel: HelpbookViewModel = hiltViewModel()) {
    BackHandler(enabled = true) {
        Timber.d("haha here")

        viewModel.navigateBack()
    }

    HelpbookScreen(
        uiState = viewModel.uiState,
        onToggleExpanded = { viewModel.toggleExpanded(it) },
        onClickSupportChat = { viewModel.navigateToSupportChat() },
        navigateBack = {
            viewModel.navigateBack()
        },
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelpbookScreen(
    uiState: HelpbookUiState,
    navigateBack: () -> Unit = {},
    onToggleExpanded: (String) -> Unit = {},
    onClickSupportChat: () -> Unit = {},
    onBack: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Helpbook") },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                    }
                }
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Hero section (use the first item group or first item)

            // Render grouped sections
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 32.dp)
            ) {
                item {
                    HelpbookHeroSection(onClickSupportChat = onClickSupportChat)
                }
                uiState.groupedItems.forEach { (groupTitle, items) ->
                    // group header
                    item(key = "group-$groupTitle") {
                        Text(
                            text = groupTitle,
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding( horizontal = 20.dp).padding(top = 12.dp,
                                bottom = 4.dp,)
                        )
                    }

                    // group's items
                    itemsIndexed(items, key = { _, it -> it.id }) { _, item ->
                        HelpbookInstructionItem(
                            modifier = Modifier.padding(horizontal = 20.dp),
                            item = item,
                            expanded = uiState.expandedIds.contains(item.id),
                            onToggle = { onToggleExpanded(item.id) }
                        )
                    }
                }
            }
        }
    }
}


@Preview()
@Composable
fun HelpbookScreenPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        HelpbookScreen(
            uiState = HelpbookUiState(
                items = DataHelpBook.INSTRUCTIONS
            )
        )
    }
}
