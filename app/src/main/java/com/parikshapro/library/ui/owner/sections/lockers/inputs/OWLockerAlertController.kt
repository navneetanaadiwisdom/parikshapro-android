package com.parikshapro.library.ui.owner.sections.lockers.inputs

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.parikshapro.library.types.branch.owner.OWLockerRequestRM

/**
 * Created by Niraj Agent on 01-09-2026
 */
class OWLockerAlertController {
    var showConflictAlert by mutableStateOf(false)
        private set

    var conflictCount by mutableIntStateOf(0)
        private set

    var conflictingRequests by mutableStateOf<List<OWLockerRequestRM>>(emptyList())
        private set

    private var pendingSelection: Int? = null
    private var onIgnoreCallback: ((Int?) -> Unit)? = null

    fun checkConflicts(
        selected: Int?,
        lockerRequests: List<OWLockerRequestRM>,
        onNoConflict: (Int?) -> Unit,
        onIgnore: (Int?) -> Unit
    ) {
        if (selected != null && lockerRequests.isNotEmpty()) {
            val conflicts = lockerRequests.filter { req ->
                req.requestedLockerNumber == selected
            }

            if (conflicts.isNotEmpty()) {
                pendingSelection = selected
                conflictingRequests = conflicts
                conflictCount = conflicts.size
                onIgnoreCallback = onIgnore
                showConflictAlert = true
            } else {
                onNoConflict(selected)
            }
        } else {
            onNoConflict(selected)
        }
    }

    fun onIgnore() {
        showConflictAlert = false
        pendingSelection?.let { onIgnoreCallback?.invoke(it) }
        clear()
    }

    fun onView(callback: (List<OWLockerRequestRM>) -> Unit) {
        showConflictAlert = false
        callback(conflictingRequests)
        clear()
    }

    fun dismiss() {
        showConflictAlert = false
        clear()
    }

    private fun clear() {
        pendingSelection = null
        onIgnoreCallback = null
        conflictingRequests = emptyList()
    }
}

@Composable
fun rememberLockerAlertController(): OWLockerAlertController {
    return remember { OWLockerAlertController() }
}
