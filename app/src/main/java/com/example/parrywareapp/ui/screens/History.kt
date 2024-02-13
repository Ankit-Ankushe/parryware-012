package com.example.parrywareapp.ui.screens

import TabViewModel
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.parrywareapp.ui.viewModel.CustomViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.parrywareapp.R
import com.example.parrywareapp.ui.components.TabbedScreenHistory

@Composable
fun History(customViewModel: CustomViewModel, navController: NavHostController) {
    val appState by customViewModel._stateFlow.collectAsState()
    val tabViewModel = viewModel<TabViewModel>()

    LaunchedEffect(Unit){
        customViewModel.getPlumberId(appState.mobileNo) { plumberId ->
            if (plumberId != 0) {
                customViewModel.getHistoryCalls(plumberId)
            }
        }
    }

    Column(modifier = Modifier.background(Color.White)) {
        Log.d("history", "History: ${appState.pfrComplaint.size} ")
        TabbedScreenHistory(customViewModel, navController,tabViewModel)
    }
}