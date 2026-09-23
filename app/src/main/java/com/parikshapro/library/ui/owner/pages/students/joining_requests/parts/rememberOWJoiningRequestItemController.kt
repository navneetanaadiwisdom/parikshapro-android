package com.parikshapro.library.ui.owner.pages.students.joining_requests.parts

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import com.parikshapro.library.types.branch.owner.OWJoinLibraryRequestRM
import kotlinx.coroutines.launch

/**
 * Created by Niraj Agent on 26-08-2026
 */

data class OWJoiningRequestItemController(
    val tryReject: () -> Unit = {},
    val confirmReject: () -> Unit = {},
    val cancel: () -> Unit = {},
    val forRejectDialog: State<Boolean>
)

@Composable
fun rememberOWJoiningRequestItemController(
    request: OWJoinLibraryRequestRM,
    onReject: (OWJoinLibraryRequestRM) -> Unit
): OWJoiningRequestItemController {
    val scope = rememberCoroutineScope()
    val forRejectDialog = remember { mutableStateOf(false) }

    fun tryReject() {
        forRejectDialog.value = true
    }

    fun confirmReject() {
        scope.launch {
            forRejectDialog.value = false
            onReject(request)
        }
    }

    fun cancel() {
        forRejectDialog.value = false
    }

    return remember(request.id) {
        OWJoiningRequestItemController(
            tryReject = ::tryReject,
            confirmReject = ::confirmReject,
            cancel = ::cancel,
            forRejectDialog = forRejectDialog
        )
    }
}
