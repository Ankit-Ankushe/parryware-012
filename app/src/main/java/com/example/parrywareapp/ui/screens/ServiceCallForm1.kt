package com.example.parrywareapp.ui.screens

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.parrywareapp.ui.components.serviceCallForm1.*
import com.example.parrywareapp.ui.theme.Blue100
import com.example.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun ServiceCallForm1(
  customViewModel: CustomViewModel,
  navController: NavHostController,
  context: Context
) {
  val appState by customViewModel._stateFlow.collectAsState()
  val singleDialog = remember { mutableStateOf(false) }


  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(Color.White)
      .verticalScroll(rememberScrollState()),
//    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally
  ) {
    Spacer(modifier = Modifier.height(20.dp))
    ComplaintDetails(appState.selectedCall, true)
    Spacer(modifier = Modifier.height(20.dp))
    ReplacementDetails()
    Spacer(modifier = Modifier.height(20.dp))
    OldBillsDetails()
    Spacer(modifier = Modifier.height(20.dp))
    VisitDetails(customViewModel,context)
    Spacer(modifier = Modifier.height(20.dp))
    WorkDetails(customViewModel,context)
    Spacer(modifier = Modifier.height(20.dp))

    Column(
      modifier = Modifier
        .fillMaxWidth()
        .background(Color.White)
        .padding(0.dp, 10.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Button(onClick = {singleDialog.value = true  },
        modifier = Modifier
          .fillMaxWidth(0.5f),
        colors = ButtonDefaults.buttonColors(Blue100),
        shape = RoundedCornerShape(50.dp)
      ) {
        Text(text = "SUBMIT",color = Color.White)
      }
    }

  }
//  if(singleDialog.value){
//    Column(Modifier.fillMaxHeight(0.5f)) {
//      AlertSingleChoiceView(state = singleDialog, title = "dialogTitle", optionArray = listOf("in","out"))
//    }
//  }
}