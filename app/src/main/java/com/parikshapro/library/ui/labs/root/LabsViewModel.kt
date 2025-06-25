package com.parikshapro.library.ui.labs.root

import android.content.Context
import android.content.res.AssetFileDescriptor
import android.media.MediaPlayer
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.domain.parts.shared.SharedRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import timber.log.Timber
import javax.inject.Inject

/**
 * Created by Niraj on 3-01-2025.
 */

data class LabsUiState(
    val state: Int = 0,

    val selectedOldTab: Int = 1,
    val selectedTab: Int = 1,
)

@HiltViewModel
class LabsViewModel @Inject constructor(
    @ApplicationContext var context: Context,

    val sharedRepository: SharedRepository
) : ViewModel() {

    var isPlaying = false
    var uiState by mutableStateOf(LabsUiState())
        private set

    private var mediaPlayer = MediaPlayer()


//    private
//    private val posterIdSharedFlow: MutableSharedFlow<Long> = MutableSharedFlow(replay = 1)
//
//    val posterDetailsFlow = posterIdSharedFlow.flatMapLatest {
//        detailRepository.getPosterById(it)
//    }

    init {
        Timber.tag("gjkf").d("init LabsViewModel $uiState")

    }


}
