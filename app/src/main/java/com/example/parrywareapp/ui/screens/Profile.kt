package com.example.parrywareapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.parrywareapp.ui.viewModel.CustomViewModel

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun Profile(customViewModel: CustomViewModel, navHostController: NavHostController) {
    val appState by customViewModel._stateFlow.collectAsState()
    LaunchedEffect(Unit) {
        customViewModel.getProfileDetails(appState.mobileNo)
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Gray)
            .padding(12.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight(0.91f)
                .fillMaxWidth(1f)
                .background(color = Color.White)
                .padding(15.dp)
        ) {
            Column() {
                Image(
                    painter = painterResource(id = com.example.parrywareapp.R.drawable.man),
                    contentDescription = null,
                    modifier = Modifier
                )
                Spacer(modifier = Modifier.height(35.dp))
                ProfileContent("Name",appState.profileDetails.PlumberName)
                ProfileContent("Contact Number",appState.profileDetails.ContactNumber)
                ProfileContent("Address",appState.profileDetails.Address)
                ProfileContent("City",appState.profileDetails.City)
                ProfileContent("Pincode",appState.profileDetails.Pincode)
                ProfileContent("Landmark","NA")
                ProfileContent("Alt. Mobile Number","NA")
            }
        }
    }
}

@Composable
private fun ProfileContent(label:String,value:String) {
    Card(
        colors = CardDefaults.cardColors(Color.White),
        modifier = Modifier.padding(0.dp,0.dp,0.dp,20.dp)
    ) {
        Column() {
            Text(
                text = label,
                color = Color.Gray,
                modifier = Modifier
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value,
                color = Color.DarkGray
            )
        }
    }
}