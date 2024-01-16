package com.example.parrywareapp.ui.components

import androidx.compose.runtime.Composable

data class TabRowItem(
    val title : String,
    val screen : @Composable () -> Unit
)
val tabRowItems = listOf(
    TabRowItem(
        title = "ALLOCATED CALLS",
        screen = { AllocatedCalls() }
    ) ,
    TabRowItem(
        title = "REVISIT CALLS",
        screen = { RevisitCalls() }
    )
)