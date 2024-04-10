package com.technician.parrywareapp.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import com.technician.parrywareapp.ui.theme.Blue100


@Composable
fun ShowLoader() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.89f),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CircularProgressIndicator(
                modifier = Modifier.align(CenterHorizontally),
                color = Blue100
            )

        }
    }
}