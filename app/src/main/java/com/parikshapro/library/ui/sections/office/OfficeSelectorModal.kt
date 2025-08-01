package com.parikshapro.library.ui.sections.office

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.pages.auth.login.AuthLoginScreen
import com.parikshapro.library.ui.pages.auth.login.AuthLoginUiState
import com.parikshapro.library.ui.pages.auth.login.form.AuthLoginFormState
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.pager.ErrorMessage
import com.parikshapro.library.ui.sections.pager.LoadingNextPageItem
import com.parikshapro.library.ui.sections.pager.PageLoader
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch


/**
 * Created by Niraj on 24/06/2025
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OfficeSelectorModal(

    isCancelable: Boolean = true,
    dismissTouchOutside: () -> Unit,

    onDone: () -> Unit = {},
    viewModel: OfficeSelectorViewModel = hiltViewModel()
) {

    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    LaunchedEffect(Unit) {
        viewModel.loadStates()
    }
    ModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = dismissTouchOutside,
        shape = RoundedCornerShape(topStart = TdResDimens.dp20, topEnd = TdResDimens.dp20),
        dragHandle = null,
    ) {

        Box(Modifier) {
            OfficeSelectorScreen(
                uiState = viewModel.uiState,
                pagingStateFlow = viewModel.pagingDataState,
//                dismissTouchOutside,
//                onLanguageSelected = {
//                    viewModel.bLanguageChange(it)
//                },
                onSelected = {
                    viewModel.onSelected(it)
                },
                onClickSubmit = {
                    scope.launch {
                        sheetState.hide()

                        onDone()
                    }


                }

//                leadersStateFlow = viewModel.pagingDataState,
            )
        }


    }
//        sheetContent = {
//
//
//        }
//    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OfficeSelectorScreen(
//    modifier: Modifier = Modifier.widthIn(max = 264.dp),
    uiState: OfficeSelectorUiState,
    pagingStateFlow: MutableStateFlow<PagingData<OfficeRM>> = MutableStateFlow(value = PagingData.empty()),
//    dismissTouchOutside: () -> Unit = {},
    onSelected: (value: OfficeRM?) -> Unit = {},
    onClickSubmit: () -> Unit = {},
//    clearSelection: () -> Unit = {},
) {

    var context = LocalContext.current
    val pagingItems: LazyPagingItems<OfficeRM> = pagingStateFlow.collectAsLazyPagingItems()

    Column(
        modifier = Modifier
            .fillMaxHeight(0.85f).padding(TdResDimens.dp16), verticalArrangement = Arrangement.spacedBy(
            TdResDimens.dp16
        )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Select Office", style = TdResTextStyles.h5, color = MaterialTheme.colorScheme.onSurface)
            TextButton(onClick = {
                onClickSubmit()
//                scope.launch { sheetState.hide(); onDone() }
            }) {
                Text(
                    "Done",
                    color = TdResColors.blendColors(
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
                        MaterialTheme.colorScheme.primary
                    ),
                    style = TdResTextStyles.button
                )
            }
        }

        if (uiState.selectedOffice != null) {
            TextButton(
                onClick = { onSelected(null) },
                modifier = Modifier
                    .height(TdResDimens.dp24)
                    .clip(RoundedCornerShape(8.dp)) // clip to shape
                    .background(Color.Black.copy(alpha = 0.02f))
                    .padding(horizontal = 0.dp, vertical = 0.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = MaterialTheme.colorScheme.primary
                ),
                contentPadding = PaddingValues(0.dp),
            ) {
                Icon(
                    painterResource(R.drawable.ic_if_broom),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text("Clear", style = TdResTextStyles.buttonSmall)
            }
        }



        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
//            .padding(horizontal = 12.dp)
                .padding(horizontal = 12.dp),

            verticalArrangement = Arrangement.spacedBy(6.dp)
//        .verticalScroll(rememberScrollState())
        ) {
            items(pagingItems.itemCount) { index ->

                val entity = pagingItems[index];
                val isSelected = entity == uiState.selectedOffice
                val bgColor =
                    if (isSelected) TdResColors.ParikshaProGreen.copy(alpha = 0.1f) else MaterialTheme.colorScheme.onSurface.copy(
                        alpha = 0.04f
                    )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(bgColor)
                        .clickable { onSelected(entity) }
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(entity?.name ?: "")
                        if (isSelected) {
                            Icon(Icons.Default.Check, contentDescription = null)
                        }
                    }
                }
            }

            pagingItems.apply {
                when {
                    loadState.refresh is LoadState.Loading -> {
                        item { PageLoader(modifier = Modifier.fillParentMaxSize()) }
                    }

                    loadState.refresh is LoadState.Error -> {
                        val error = pagingItems.loadState.refresh as LoadState.Error
                        item {
                            ErrorMessage(
                                modifier = Modifier.fillParentMaxSize(),
                                message = error.error.localizedMessage!!,
                                onClickRetry = { retry() })
                        }
                    }

                    loadState.append is LoadState.Loading -> {
                        item { LoadingNextPageItem(modifier = Modifier) }
                    }

                    loadState.append is LoadState.Error -> {
                        val error = pagingItems.loadState.append as LoadState.Error
                        item {
                            ErrorMessage(
                                modifier = Modifier,
                                message = error.error.localizedMessage!!,
                                onClickRetry = { retry() })
                        }
                    }
//                    else -> {
//                        item { Spacer(modifier = Modifier) }
//                    }
                }
            }
        }





      /*  uiState.offices.forEach { office ->
            val isSelected = office == uiState.selectedOffice
            val bgColor =
                if (isSelected) TdResColors.ParikshaProGreen.copy(alpha = 0.1f) else MaterialTheme.colorScheme.onSurface.copy(
                    alpha = 0.04f
                )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(bgColor)
                    .clickable { onSelected(office) }
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(office.name ?: "")
                    if (isSelected) {
                        Icon(Icons.Default.Check, contentDescription = null)
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }*/
    }

}

@Preview()
@Composable
fun OfficeSelectorScreenPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        OfficeSelectorScreen(uiState = OfficeSelectorUiState(
            selectedOffice = DummyDataOffice.OFFICE
        ))
    }
}