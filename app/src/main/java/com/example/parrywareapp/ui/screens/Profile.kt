package com.example.parrywareapp.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.parrywareapp.ui.viewModel.CustomViewModel

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.parrywareapp.R
import com.example.parrywareapp.models.Plumber

@Composable
fun Profile(customViewModel: CustomViewModel, navHostController: NavHostController) {
    val appState by customViewModel._stateFlow.collectAsState()

    LaunchedEffect(Unit) {
        customViewModel.getProfileDetails(appState.mobileNo)
    }
    ProfileDetailsCard(appState.profileDetails)
}

@Composable
private fun ProfileDetailsCard(profileDetails: Plumber) {
    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxHeight(0.91f)
            .fillMaxWidth(1f)
            .background(color = Color.White)
            .padding(14.dp)
            .verticalScroll(scrollState)

    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
        ) {
            ProfileHeader(profileDetails.PlumberName)
            Spacer(modifier = Modifier.height(15.dp))
            Divider(modifier = Modifier.fillMaxWidth().height(1.dp),
                    color = Color.Gray.copy(alpha = 0.5f))
            Spacer(modifier = Modifier.height(10.dp))
            ProfileContent(stringResource(R.string.contact_number), profileDetails.ContactNumber)
            Spacer(modifier = Modifier.height(8.dp))
            ProfileContent(stringResource(R.string.address),profileDetails.Address)
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box( modifier = Modifier.weight(.5f)){
                    ProfileContent(
                        stringResource(R.string.city),
                        profileDetails.City,
                        )
                }
                Box( modifier = Modifier.weight(.5f)){
                    ProfileContent(
                        stringResource(R.string.pincode),
                        profileDetails.Pincode,
                    )
                }

            }

            Spacer(modifier = Modifier.height(8.dp))
            ProfileContent(stringResource(R.string.landmark), "NA")
            Spacer(modifier = Modifier.height(8.dp))
            ProfileContent(stringResource(R.string.alt_mobile_number), "NA")


           }
    }
}

@Composable
private fun ProfileHeader (name:String) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
    ){
        Column() {
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Image(
                    painter = painterResource(id = R.drawable.man),
                    contentDescription = null,
                    modifier = Modifier
                        .size(70.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary)
                )
            }
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    text = name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 25.sp,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.headlineLarge,
                )
            }
        }
    }
}

@Composable
private fun ProfileContent(label: String, value: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
            .border(
                width = 1.dp,
                color = Color.Gray.copy(alpha = 0.5f),
                shape = RoundedCornerShape(10.dp)
            )
            .padding(8.dp)
    ) {
        Text(
            text = label,
            color = Color.Gray,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            color = Color.DarkGray,
            fontSize = 16.sp
        )
    }
}

