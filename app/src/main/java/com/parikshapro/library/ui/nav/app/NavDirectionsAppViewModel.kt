package com.parikshapro.library.ui.nav.app

import androidx.lifecycle.ViewModel
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.ui.nav.base.AppNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import javax.inject.Named

/**
 *Created by Niraj on 3-01-2025
 */
@HiltViewModel
class NavDirectionsAppViewModel @Inject constructor(
    @Named(AppModule.Companion.NAVIGATOR_ROOT) val appNavigator: AppNavigator

) : ViewModel() {

    val navigationChannel = appNavigator.navigationChannel

}