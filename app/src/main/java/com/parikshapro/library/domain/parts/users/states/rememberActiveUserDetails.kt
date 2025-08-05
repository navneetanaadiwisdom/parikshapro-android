package com.parikshapro.library.domain.parts.users.states

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.data.dummy.DummyDataShared
import com.parikshapro.library.data.dummy.DummyDataUser
import com.parikshapro.library.di.entries.SharedRepositoryEntryPoint
import com.parikshapro.library.di.entries.UsersRepositoryEntryPoint
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.types.users.UserDetailRM
import dagger.hilt.android.EntryPointAccessors
import timber.log.Timber

/**
 * Created by Niraj on 05-08-2025
 */
@Composable
fun rememberActiveUserDetails(initialDetail: UserDetailRM? = null): MutableState<UserDetailRM?> {
    val isInPreview = LocalInspectionMode.current


    if (isInPreview) {
        return remember { mutableStateOf(DummyDataUser.USER_DETAIL) }

    }

    val context = LocalContext.current.applicationContext
    val sharedRepository = remember {
        EntryPointAccessors.fromApplication(
            context,
            SharedRepositoryEntryPoint::class.java
        ).sharedRepository()
    }
    val userRepository = remember {
        EntryPointAccessors.fromApplication(
            context,
            UsersRepositoryEntryPoint::class.java
        ).usersRepository()
    }
    val userDetailState = remember { mutableStateOf(initialDetail) }

    LaunchedEffect(Unit) {
        val userDetailId = sharedRepository.getUserDetailId()
        if (userDetailId == null) {

            return@LaunchedEffect
        }
        when (val result = userRepository.detailsById(userDetailId, isLocalFirst = true)) {
            is DomainResult.Success -> {
                userDetailState.value = result.value
            }

            is DomainResult.Failure -> {
                Timber.e(result.throwable, "Failed to fetch user detail by ID: $userDetailId")
            }
        }

    }
    return userDetailState

}