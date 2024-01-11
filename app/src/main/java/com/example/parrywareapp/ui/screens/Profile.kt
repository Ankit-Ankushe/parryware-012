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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun Profile(customViewModel: CustomViewModel, navHostController: NavHostController) {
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
                        .padding(0.dp,0.dp,0.dp,45.dp)
                )
                ProfileContent("name","SAKHTIVEL.C (9841295021)")
                ProfileContent("Contact Number","9841295021")
                ProfileContent("Address","ANNAI INDRA GANDHI NAGAR")
                ProfileContent("City","36")
                ProfileContent("Landmark","Temple")
                ProfileContent("Alt. Mobile Number","9841295021")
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
                    .padding(0.dp,0.dp,0.dp,8.dp)
            )
            Text(
                text = value,
                color = Color.DarkGray
            )
        }
    }
}



//fun Profile(customViewModel: CustomViewModel, navController: NavHostController) {
//    Column(
//        modifier = Modifier.fillMaxSize(),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Column(
//            modifier = Modifier.fillMaxSize(),
//            verticalArrangement = Arrangement.Center,
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//
//
//        }
//    }
//}