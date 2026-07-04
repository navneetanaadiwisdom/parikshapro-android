package com.parikshapro.library.ui.student.pages.dashboard.spaces

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * Created by Niraj on 20-06-2026
 */

data class StudentSpacesUiState(
    val spaces: List<StudentSpaceRM> = emptyList(),
    val isLoading: Boolean = false
)

@HiltViewModel
class StudentSpacesViewModel @Inject constructor() : ViewModel() {

    var uiState by mutableStateOf(StudentSpacesUiState())
        private set

    init {
        loadSpaces()
    }

    fun loadSpaces() {
        uiState = uiState.copy(isLoading = true)
        // Simulate loading dummy data
        uiState = uiState.copy(
            spaces = dummySpaces,
            isLoading = false
        )
    }
}
