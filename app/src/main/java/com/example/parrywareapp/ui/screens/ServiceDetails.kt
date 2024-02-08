package com.example.parrywareapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.parrywareapp.ui.components.serviceCallForm1.*
import com.example.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun ServiceDetails(customViewModel: CustomViewModel, navHostController: NavHostController){
    val appState by customViewModel._stateFlow.collectAsState()
    
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(3.dp))
        ComplaintDetails(history = true)
        Spacer(modifier = Modifier.height(8.dp))
        ReplacementDetails()
        Spacer(modifier = Modifier.height(8.dp))
        ProductCategoryDetails()
        Spacer(modifier = Modifier.height(8.dp))
        OldBillsDetails()
        Spacer(modifier = Modifier.height(8.dp))
        visitDetailsHistory()
    }
}