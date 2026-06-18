package com.parikshapro.library.ui.pages.helpbook

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.remote.DataHelpBook
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.types.instructions.InstructionLM
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named


/**
 * Created by Niraj on 13-08-2025
 */
data class HelpbookUiState(
    val isLoading: Boolean = false,
    val items: List<InstructionLM> = emptyList(),

    val groupedItems: List<Pair<String, List<InstructionLM>>> = emptyList(),
    val expandedIds: Set<String> = emptySet(),

    val errorMessage: String? = null
)


@HiltViewModel
class HelpbookViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    var uiState by mutableStateOf(HelpbookUiState())
        private set

    init {
       loadStates()
    }



    fun loadStates(){
        uiState = uiState.copy(isLoading = true, errorMessage = null)
        viewModelScope.launch {
            val fetched = DataHelpBook.INSTRUCTIONS

            val grouped= groupByTitlePreserveOrder(fetched)
            uiState = uiState.copy(
                isLoading = false,
                items = fetched,
                groupedItems = grouped,
                expandedIds = emptySet()
            )
        }

    }

    fun navigateToSupportChat() {
        appNavigator.tryNavigateToOtherApp(
           NavDirectionsOwnerApp.SupportChat.route,
            appRoute = com.parikshapro.library.ui.UiConstants.AppRoute.ROOT,
            startRoute = null,
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack<Any>()
    }


    fun toggleExpanded(id: String) {
        val set = uiState.expandedIds.toMutableSet()
        if (set.contains(id)) set.remove(id) else set.add(id)
        uiState = uiState.copy(expandedIds = set)
    }

    fun collapseAll() {
        uiState = uiState.copy(expandedIds = emptySet())
    }

    fun groupByTitlePreserveOrder(fetched: List<InstructionLM>): List<Pair<String, List<InstructionLM>>> {

        val map = linkedMapOf<String, MutableList<InstructionLM>>()
        fetched.forEach { item ->
            val key = item.title.ifBlank { "Other" }
            val list = map.getOrPut(key) { mutableListOf() }
            list.add(item)
        }
        return map.map { it.key to it.value.toList() }


    }
}