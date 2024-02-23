package com.example.parrywareapp.ui.screens

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.parrywareapp.ui.components.HistoryComplaintDetails
import com.example.parrywareapp.ui.components.serviceCallForm1.*
import com.example.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun ServiceDetails(
    customViewModel: CustomViewModel,
    navHostController: NavHostController,
    context: Context
){
    val appState by customViewModel._stateFlow.collectAsState()
    
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(15.dp))
        HistoryComplaintDetails(customViewModel)
        Spacer(modifier = Modifier.height(20.dp))
        ReplacementDetails(customViewModel)
        Spacer(modifier = Modifier.height(20.dp))
        ProductCategoryDetails()
        Spacer(modifier = Modifier.height(20.dp))
        OldBillsDetails(customViewModel, context)
        Spacer(modifier = Modifier.height(20.dp))
        visitDetailsHistory(customViewModel)
        Spacer(modifier = Modifier.height(20.dp))

    }
}