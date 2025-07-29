package com.parikshapro.library.ui.pages.configure

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.ui.pages.offices.list.OfficesViewModel


/**
 * Created by Niraj on 29-07-2025
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfigurePage(
//    viewModel: OfficesViewModel = hiltViewModel()
) {

//    OfficesScreen(
//    uiState = viewModel.uiState,
//    pagingStateFlow = viewModel.pagingDataState,
//
//    )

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
    )
    {
        padding ->
        Column(modifier = Modifier
            .padding(padding)
            .fillMaxSize()) {  }
    }

}