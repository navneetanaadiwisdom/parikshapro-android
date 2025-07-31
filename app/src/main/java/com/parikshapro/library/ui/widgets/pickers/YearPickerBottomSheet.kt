package com.parikshapro.library.ui.widgets.pickers

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.sections.office.OfficeSelectorScreen
import com.parikshapro.library.ui.sections.office.OfficeSelectorUiState
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import java.time.LocalDate


/**
 * Created by Niraj on 31-07-2025
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun YearPickerBottomSheet(
    latestYear: Int? = null,
    oldestYear: Int? = null,
    selectedYear: Int? = null,
    onSubmit: (Int) -> Unit = {},
    dismissTouchOutside: () -> Unit = {},
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
//    var selectedYear by remember { mutableStateOf(initialYear) }

    ModalBottomSheet(
        onDismissRequest = dismissTouchOutside,
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = TdResDimens.dp20, topEnd = TdResDimens.dp20),
        dragHandle = null,
    ) {

        Box(Modifier) {
            YearPickerWidget(
                modifier = Modifier.fillMaxHeight(0.85f),
                selectedYear = selectedYear,
                latestYear = latestYear,
                oldestYear = oldestYear,
                onYearSelected = {
                    onSubmit.invoke(it)
                }

            )

        }
    }
}

@Preview()
@Composable
fun YearPickerBottomSheetPreview() {
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        YearPickerBottomSheet()
    }
}