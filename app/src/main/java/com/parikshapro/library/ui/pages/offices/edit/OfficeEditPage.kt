package com.parikshapro.library.ui.pages.offices.edit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.pages.offices.list.OfficesUiState
import com.parikshapro.library.ui.pages.offices.list.parts.OfficeItem
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.pager.ErrorMessage
import com.parikshapro.library.ui.sections.pager.LoadingNextPageItem
import com.parikshapro.library.ui.sections.pager.PageLoader
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.AddButtonWidget
import com.parikshapro.library.ui.widgets.search.SearchInputWidget
import kotlinx.coroutines.flow.MutableStateFlow


/**
 * Created by Niraj on 29/06/2025
 */
@Composable
fun OfficeEditPage(
    viewModel: OfficeEditViewModel = hiltViewModel(),
    id: String? =  null
) {
    LaunchedEffect(Unit) {
        viewModel.loadStates()
    }


    OfficeEditScreen(
        uiState = viewModel.uiState,
        navigateBack = {
            viewModel.navigateBack()
        }

        )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OfficeEditScreen(
    uiState: OfficeEditUiState,
//    onEdit: (Shift) -> Unit,
    navigateBack: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Shifts") },
                navigationIcon = {
                    IconButton(onClick = { /* Back */ }) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                    }
                }
            )
        },
//        floatingActionButton = {
//            FloatingActionButton(onClick = onAdd) {
//                Icon(Icons.Default.Add, contentDescription = null)
//            }
//        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
//            SearchBar(uiState.searchQuery, onSearch)
            Spacer(Modifier.height(8.dp))


//            OfficeSelector(
//                modifier = Modifier
//                    .padding(horizontal = 20.dp)
//            )

            Row(
                modifier = Modifier
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8)
            ) {
                SearchInputWidget(Modifier.weight(1f))
                AddButtonWidget()
            }
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = TdResDimens.dp24),
                horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8, Alignment.End),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Button(
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = Color.White.copy(alpha = 0.9f),
                        disabledContentColor = Color.White.copy(alpha = 0.48f),
                        disabledContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.26f)
                    ),
                    modifier = Modifier
                        .height(TdResDimens.dp48)
                        .defaultMinSize(minWidth = TdResDimens.dp132),
                    shape = RoundedCornerShape(TdResDimens.dp20),
//                        enabled = loginEditFormState.value.isEnabled,
                    onClick = {
                        navigateBack()
                    }) {
                    Text(
                        modifier = Modifier.padding(bottom = 0.dp),
                        text = "Submit",
                        textAlign = TextAlign.Center,
                        style = TdResTextStyles.button,
                    )
                }


            }
        }
    }
}


@Preview()
@Composable
fun OfficeEditScreenPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        OfficeEditScreen(uiState = OfficeEditUiState())
    }
}