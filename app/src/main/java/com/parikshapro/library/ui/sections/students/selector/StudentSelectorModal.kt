package com.parikshapro.library.ui.sections.students.selector

import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.pager.LoadingNextPageItem
import com.parikshapro.library.ui.sections.pager.PageLoader
import com.parikshapro.library.ui.sections.students.selector.item.StudentSelectorItem
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.chips.InputChipSelectableWidget
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch


/**
 * Created by Niraj on 22-07-2025
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentSelectorModal(

    isCancelable: Boolean = true,
    dismissTouchOutside: () -> Unit = {},
    student: StudentRM? = null,
    onlyUnallocated: Boolean =  false,
    forLocker: Boolean = false,
    isMock: Boolean = false,

    onDone: (student: StudentRM?) -> Unit = {},
    viewModel: StudentSelectorViewModel = hiltViewModel()
) {

    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    LaunchedEffect(student, onlyUnallocated, forLocker, isMock) {
        viewModel.loadStates(student, onlyUnallocated, forLocker, isMock)
    }
    ModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = dismissTouchOutside,
        shape = RoundedCornerShape(topStart = TdResDimens.dp20, topEnd = TdResDimens.dp20),
        dragHandle = null,
    ) {

        Box(Modifier) {
            StudentSelectorScreen(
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

                        onDone(viewModel.uiState.selectedStudent)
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
fun StudentSelectorScreen(
//    modifier: Modifier = Modifier.widthIn(max = 264.dp),
    uiState: StudentSelectorUiState,
    pagingStateFlow: MutableStateFlow<PagingData<StudentRM>> = MutableStateFlow(value = PagingData.empty()),
//    dismissTouchOutside: () -> Unit = {},
    onSelected: (value: StudentRM?) -> Unit = {},
    onClickSubmit: () -> Unit = {},
//    clearSelection: () -> Unit = {},
) {

    var context = LocalContext.current
    val pagingItems: LazyPagingItems<StudentRM> = pagingStateFlow.collectAsLazyPagingItems()

    Column(
        modifier = Modifier
            .fillMaxHeight(0.85f)
            .padding(TdResDimens.dp16),
        verticalArrangement = Arrangement.spacedBy(
            TdResDimens.dp16
        )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                "Select Student",
                style = TdResTextStyles.h5,
                color = MaterialTheme.colorScheme.onSurface
            )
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

        if (uiState.selectedStudent != null) {

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                TextButton(
                    onClick = { onSelected(null) },
                    modifier = Modifier
                        .height(TdResDimens.dp24)
                        .clip(RoundedCornerShape(8.dp)) // clip to shape
                        .background(Color.Black.copy(alpha = 0.02f))
                        .padding(horizontal = 0.dp, vertical = 0.dp),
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

                InputChipSelectableWidget(
                    selected = true,
                    onClick = {  },

                    label =
                            uiState.selectedStudent.getFirstAndLastName(),


                )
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
            if(uiState.onlyUnallocated) {
                items(uiState.unallocated.size) { index ->

                    val entity = uiState.unallocated[index];
                    StudentSelectorItem(
                        entity,  uiState.selectedStudent, onSelected
                    )
                }

                if (uiState.unallocated.isEmpty()) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth().background(
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.01f),
                                shape = RoundedCornerShape(TdResDimens.dp20)
                            ).padding( 20.dp)
                        ) {
                            Text("No students available", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f))
                        }
                    }
                }
            }else {

                items(pagingItems.itemCount) { index ->

                    val entity = pagingItems[index];
                    StudentSelectorItem(
                        entity,  uiState.selectedStudent, onSelected
                    )
                }

                pagingItems.apply {
                    when {
                        loadState.refresh is LoadState.Loading -> {
                            item { PageLoader(modifier = Modifier.fillParentMaxSize()) }
                        }

                        /*loadState.refresh is LoadState.Error -> {
                            val error = pagingItems.loadState.refresh as LoadState.Error
                            item {
                                ErrorMessage(
                                    modifier = Modifier.fillParentMaxSize(),
                                    message = error.error.localizedMessage!!,
                                    onClickRetry = { retry() })
                            }
                        }*/

                        loadState.append is LoadState.Loading -> {
                            item { LoadingNextPageItem(modifier = Modifier) }
                        }
                        pagingItems.loadState.refresh is LoadState.NotLoading &&
                                pagingItems.itemCount == 0 -> {


                            item {
                                Row(
                                    modifier = Modifier.fillMaxWidth().background(
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.01f),
                                        shape = RoundedCornerShape(TdResDimens.dp20)
                                    ).padding( 20.dp)
                                ) {
                                    Text("No students available", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f))
                                }
                            }
                        }

                        /*loadState.append is LoadState.Error -> {
                            val error = pagingItems.loadState.append as LoadState.Error
                            item {
                                ErrorMessage(
                                    modifier = Modifier,
                                    message = error.error.localizedMessage!!,
                                    onClickRetry = { retry() })
                            }
                        }*/
//                    else -> {
//                        item { Spacer(modifier = Modifier) }
//                    }
                    }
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
fun StudentSelectorScreenPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        StudentSelectorScreen(uiState = StudentSelectorUiState())
    }
}