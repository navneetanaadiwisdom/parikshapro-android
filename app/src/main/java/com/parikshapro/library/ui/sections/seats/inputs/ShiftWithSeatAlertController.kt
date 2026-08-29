package com.parikshapro.library.ui.sections.seats.inputs

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.parikshapro.library.types.students.OWSeatRequestRM

/**
 * Created by Niraj Agent on 29-08-2026
 */
class ShiftWithSeatAlertController {
    var showConflictAlert by mutableStateOf(false)
        private set
    
    var conflictCount by mutableIntStateOf(0)
        private set

    var conflictingRequests by mutableStateOf<List<OWSeatRequestRM>>(emptyList())
        private set

    private var pendingSelection: List<Pair<Int, Int>>? = null
    private var onIgnoreCallback: ((List<Pair<Int, Int>>) -> Unit)? = null

    fun checkConflicts(
        selected: List<Pair<Int, Int>>,
        seatRequests: List<OWSeatRequestRM>,
        onNoConflict: (List<Pair<Int, Int>>) -> Unit,
        onIgnore: (List<Pair<Int, Int>>) -> Unit
    ) {
        val selectedSeat = selected.firstOrNull()?.second
        val selectedShifts = selected.map { it.first }.toSet()

        if (selectedSeat != null && seatRequests.isNotEmpty()) {
            val conflicts = seatRequests.filter { req ->
                req.requestedSeatNumber == selectedSeat &&
                        req.requestedShiftId?.split(",")?.mapNotNull { it.toIntOrNull() }?.any { it in selectedShifts } == true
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

    fun onView(callback: (List<OWSeatRequestRM>) -> Unit) {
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
fun rememberShiftWithSeatAlertController(): ShiftWithSeatAlertController {
    return remember { ShiftWithSeatAlertController() }
}
