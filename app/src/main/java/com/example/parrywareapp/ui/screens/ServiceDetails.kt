package com.example.parrywareapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.parrywareapp.ui.components.serviceCallForm1.ComplaintDetails
import com.example.parrywareapp.ui.components.serviceCallForm1.ProductCategoryDetails
import com.example.parrywareapp.ui.components.serviceCallForm1.ReplacementDetails
import com.example.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun ServiceDetails(customViewModel: CustomViewModel, navHostController: NavHostController){
    val appState by customViewModel._stateFlow.collectAsState()
    
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        ComplaintDetails(customViewModel, true)
        Spacer(modifier = Modifier.height(20.dp))
        ReplacementDetails(customViewModel)
        Spacer(modifier = Modifier.height(20.dp))
        ProductCategoryDetails()
    }
}