package com.parikshapro.library.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.applevel.AppLevelRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject


/**
 * Created by Niraj on 2/01/2025
 */

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: AppLevelRepository
): ViewModel(){

    var forceUpdateRequired by mutableStateOf(false)
        private set

    fun checkForceUpdate(appVersion: Int) {
        viewModelScope.launch {
            when (val result = repository.getForceUpdate(appVersion)) {
                is DomainResult.Success -> {
                    forceUpdateRequired = result.value
                }
                else -> { /* ignore */ }
            }
        }
    }


}