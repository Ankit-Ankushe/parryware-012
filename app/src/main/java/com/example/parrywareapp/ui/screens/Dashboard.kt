package com.example.parrywareapp.ui.screens

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import com.example.parrywareapp.ui.components.TabbedScreen
import com.example.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun Dashboard(customViewModel: CustomViewModel, navController: NavHostController) {
    val appState by customViewModel._stateFlow.collectAsState()
    LaunchedEffect(Unit){
        customViewModel.getAllocatedAndRevisitCalls(1830)
    }
    Log.d("allocated Calls",appState.allocatedCalls.toString())
    Log.d("revisit calls",appState.revisitCalls.toString())
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TabbedScreen(customViewModel,navController)
        }
    }
}