package com.technician.parrywareapp.ui.components.dialogs

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun CommonDialog(
    title: String?,
    state: MutableState<Boolean>,
    content: @Composable (() -> Unit)? = null
) {
    if (content != null) {
        Dialog(
            onDismissRequest = {
                state.value = false
            },
            properties = DialogProperties(usePlatformDefaultWidth = false) ,
            content = content,
        )
    }
}
