package com.example.parrywareapp.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import com.example.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun ServiceDetails(
    customViewModel: CustomViewModel,
    navHostController: NavHostController,
    itemId: String?
){
    val appState by customViewModel._stateFlow.collectAsState()
    
    Box() {
        Text(text = "Service Details for ${itemId}")
    }
}