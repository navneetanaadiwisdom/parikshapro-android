package com.parikshapro.library.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.lifecycle.Observer
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import timber.log.Timber


/**
 * Created by Niraj on 29/06/2025
 */

fun SavedStateHandle.getNonBlankOrNullString(key: String): String? =
    get<String>(key)?.takeIf { it.isNotBlank() }

//
//inline fun <reified T> SavedStateHandle.consumeOnce(key: String, crossinline block: (T) -> Unit) {
//    val value = get<T>(key)
//    if (value != null) {
//        block(value)
//        remove<T>(key)
//    } else {
//        getLiveData<T>(key).observeForever(object : Observer<T> {
//            override fun onChanged(value: T) {
//
//                Timber.d("consumeOnce 1: ")
//                if (value != null) {
//                    Timber.d("consumeOnce  2: ")
//                    block(value)
//                    remove<T>(key)
//                    getLiveData<T>(key).removeObserver(this)
//                }
//            }
//        })
//    }
//}
//
//inline fun <reified T> SavedStateHandle.consumeResultOnce(
//    key: String,
//    crossinline onResult: (T) -> Unit
//) {
//    val liveData = getLiveData<T>(key)
//    val observer = object : Observer<T> {
//        override fun onChanged(value: T) {
//
//
//            onResult(value)
//            remove<T>(key)       // Remove result
//            liveData.removeObserver(this) // Detach observer
//        }
//    }
//    liveData.observeForever(observer)
//}

@Composable
inline fun <reified T> rememberNavigationResult(
    entry: NavBackStackEntry?,
    key: String,
    crossinline onResult: (T) -> Unit
) {
//    val entry = navController.currentBackStackEntry
//    val result = entry?.savedStateHandle?.getLiveData<T>(key)
    val result = remember(entry) {
        entry?.savedStateHandle?.getLiveData<T>(key)
    }
    Timber.d("rememberNavigationResult: ${result}")
    LaunchedEffect(result) {
        Timber.d("rememberNavigationResult 1: ")
        result?.observeForever { value ->
            if (value != null) {
                Timber.d("rememberNavigationResult 2: ${value}")
                onResult(value)
                entry?.savedStateHandle?.remove<T>(key)
            }
        }
    }
}