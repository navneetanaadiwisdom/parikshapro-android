package com.parikshapro.library.ui.pages.splash

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 *Created by Niraj on 05-03-2024
 */

data class SplashUiState(
    val state: Int = 0,

//    val search: String = "",


)

@HiltViewModel
class SplashViewModel @Inject constructor(
//    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context
) : ViewModel() {

    var uiState by mutableStateOf(SplashUiState())
        private set



    /* ************************************************************************
                                 navigation
  */




    /* ******************************************************************
     *                              load
     */


}