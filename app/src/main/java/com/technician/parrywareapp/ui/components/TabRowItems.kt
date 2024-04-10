package com.technician.parrywareapp.ui.components

import androidx.compose.runtime.Composable

data class TabRowItem(
    val title : String,
    val screen : @Composable () -> Unit
)
