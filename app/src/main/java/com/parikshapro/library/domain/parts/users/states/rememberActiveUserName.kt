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
 * Created by Niraj on 14-08-2025
 */
@Composable
fun rememberActiveUserName(initialDetail: UserDetailRM? = null): MutableState<String?> {
    val isInPreview = LocalInspectionMode.current


    if (isInPreview) {
        return remember { mutableStateOf(DummyDataUser.USER_DETAIL.getFirstAndLastName()) }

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
    val userNameState = remember { mutableStateOf(initialDetail?.getFirstAndLastName()) }

    LaunchedEffect(Unit) {
        val userDetailId = sharedRepository.getUserDetailId()

        val username = sharedRepository.getUsername()
        if (userDetailId == null) {
            userNameState.value = username
            return@LaunchedEffect
        }
        when (val result = userRepository.detailsById(userDetailId, isLocalFirst = true)) {
            is DomainResult.Success -> {

                var name = result.value.getFirstAndLastName()
                if (name.isEmpty()) {
                    userNameState.value = username
                } else {
                    userNameState.value = name
                }
            }

            is DomainResult.Failure -> {
                Timber.e(result.throwable, "Failed to fetch user detail by ID: $userDetailId")
            }
        }


    }
    return userNameState

}