package com.parikshapro.library.domain.parts.tenants.states

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.data.dummy.DummyDataTenant
import com.parikshapro.library.di.entries.TenantsRepositoryEntryPoint
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.tenants.TenantRM
import dagger.hilt.android.EntryPointAccessors
import timber.log.Timber


/**
 * Created by Niraj on 30-08-2025
 */
@Composable
fun rememberTenantById(
    tenantId: String?,

    initialTenant: TenantRM? = null,
    isLocalFirst: Boolean = false
): MutableState<TenantRM?> {

    val isInPreview = LocalInspectionMode.current
    val tenantState = remember { mutableStateOf(initialTenant) }
    if (isInPreview) {

        tenantState.value = DummyDataTenant.TENANT
        return tenantState;
    }
    val context = LocalContext.current.applicationContext
    val tenantsRepository = remember {
        EntryPointAccessors.fromApplication(
            context,
            TenantsRepositoryEntryPoint::class.java
        ).tenantRepository()
    }
//
//
    LaunchedEffect(tenantId, isLocalFirst) {
        if (tenantId != null && tenantState.value == null) {
            when (val result = tenantsRepository.byId(tenantId, isLocalFirst)) {
                is DomainResult.Success -> {
                    tenantState.value = result.value
                }

                is DomainResult.Failure -> {
                    Timber.e(result.throwable, "Failed to fetch tenant by ID: $tenantId")
                }
            }
        }
    }


    return tenantState
}