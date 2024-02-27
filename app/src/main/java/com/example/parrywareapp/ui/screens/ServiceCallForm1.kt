package com.example.parrywareapp.ui.screens

import android.annotation.SuppressLint
import android.content.Context
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.parrywareapp.R
import com.example.parrywareapp.ui.components.GetLocation
import com.example.parrywareapp.ui.components.ShowAlertDialog
import com.example.parrywareapp.ui.components.getFileLocationFromUri
import com.example.parrywareapp.ui.components.serviceCallForm1.*
import com.example.parrywareapp.ui.theme.ButtonColor
import com.example.parrywareapp.ui.viewModel.CustomViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback

@SuppressLint("SuspiciousIndentation")
@RequiresApi(Build.VERSION_CODES.S)
@Composable
fun ServiceCallForm1(
  customViewModel: CustomViewModel,
  navController: NavHostController,
  context: Context,
  fusedLocationClient: FusedLocationProviderClient,
  locationCallback: LocationCallback
) {
  val appState by customViewModel._stateFlow.collectAsState()
  val form1Submit = remember { mutableStateOf(false) }
  val nextButtonClicked = remember { mutableStateOf(false) }
  val showVisitDetails = remember { mutableStateOf(true) }
  val navigateToForm2VisitDetails = remember { mutableStateOf(false) }
  val navigateToForm2ByWorkDetails = remember { mutableStateOf(false) }
  val showAlert = remember { mutableStateOf(false) }
  val alertMessage = remember {mutableStateOf("") }

  var navigateForm2ByVisitDetails = false
  var navigateForm2ByWorkDetails = false
  fun onNextButtonClicked(){
    val fileLocations = appState.productDetailsSelectedImageUris.forEach {
      val filePath = getFileLocationFromUri(context,it)
      Log.d("Locations",filePath.toString())
    }
    nextButtonClicked.value = true
  }
  LaunchedEffect(nextButtonClicked.value) {
    if (nextButtonClicked.value) {
      if (navigateToForm2ByWorkDetails.value && navigateToForm2VisitDetails.value) {
        navController.navigate("serviceCallForm2")
      }
      // Reset the state
      nextButtonClicked.value = false
    }
  }
  if(showAlert.value){
    ShowAlertDialog(message = alertMessage.value, context = context, onDismiss = { showAlert.value = false })
  }

  val selectedCallDetails = appState.complaintDetails

  //BILL DETAILS CRM FILES
  val oldBillsCrm = if(selectedCallDetails.CallImagesCrm[0].Message.isNullOrEmpty()){selectedCallDetails.CallImagesCrm}else{
    emptyList()
  } +if(selectedCallDetails.CallImagesCrmBill[0].Message.isNullOrEmpty()){selectedCallDetails.CallImagesCrmBill}else{
    emptyList()}  + if(selectedCallDetails.CallImagesCrmVideos[0].Message.isNullOrEmpty()){
    selectedCallDetails.CallImagesCrmVideos
  }else{
    emptyList()
  }
  //CALL IMAGE CRM OLD BILLS
  val oldBills = if(selectedCallDetails.CallImagesCrmOldBill[0].Message.isNullOrEmpty()){
    selectedCallDetails.CallImagesCrmOldBill
  }else{
    emptyList()
  }
  //WARRANTY PORTAL FILES
  val warrantyPortalBills = if(selectedCallDetails.CallImagesWP[0].Message.isNullOrEmpty()){
    selectedCallDetails.CallImagesWP
  }else{
    emptyList()
  }


  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(Color.White)
      .verticalScroll(rememberScrollState()),
//    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally
  ) {
    Spacer(modifier = Modifier.height(20.dp))
    ComplaintDetails(customViewModel)
    Spacer(modifier = Modifier.height(20.dp))
    BillDetails(customViewModel,context,oldBillsCrm)
    Spacer(modifier = Modifier.height(20.dp))
    OldBillsDetails(customViewModel,context,oldBills)
    Spacer(modifier = Modifier.height(20.dp))
    WarrantyPortal(customViewModel,context,warrantyPortalBills)
    Spacer(modifier = Modifier.height(20.dp))
    if(showVisitDetails.value){
      VisitDetails(customViewModel,context,nextButtonClicked,navigateToForm2VisitDetails) {
        navigateForm2ByVisitDetails = true
      }
      Spacer(modifier = Modifier.height(20.dp))
    }
    WorkDetails(customViewModel,context,showVisitDetails,form1Submit,nextButtonClicked,navController,navigateToForm2ByWorkDetails) {
      navigateForm2ByWorkDetails = true
    }
    Spacer(modifier = Modifier.height(20.dp))

   if(showVisitDetails.value){
     Column(
       modifier = Modifier
         .fillMaxWidth()
         .background(Color.White)
         .padding(0.dp, 10.dp),
       horizontalAlignment = Alignment.CenterHorizontally
     ) {
       Button(onClick = { onNextButtonClicked()
                        },
         modifier = Modifier
           .fillMaxWidth(0.7f),
         colors = ButtonDefaults.buttonColors(ButtonColor),
         shape = RoundedCornerShape(50.dp)
       ) {
         Text(text = stringResource(R.string.next).toUpperCase(),color = Color.White)
       }
     }
   }else{
     Column(
       modifier = Modifier
         .fillMaxWidth()
         .background(Color.White)
         .padding(0.dp, 10.dp),
       horizontalAlignment = Alignment.CenterHorizontally
     ) {
       Button(onClick = {
         form1Submit.value = true
         GetLocation(
           fusedLocationClient = fusedLocationClient,
           customViewModel = customViewModel,
           context,
           locationCallback,
         ) {
           if (it) {
             val longitude = appState.userCurrentLocation?.longitude.toString()
             val latitude = appState.userCurrentLocation?.latitude.toString()
             Log.d("Finally here2", "${latitude}-${longitude}")
           }
         }
       },
         modifier = Modifier
           .fillMaxWidth(0.7f),
         colors = ButtonDefaults.buttonColors(ButtonColor),
         shape = RoundedCornerShape(50.dp)
       ) {
         Text(text = stringResource(R.string.submit).toUpperCase(),color = Color.White)
       }
     }
   }

  }

}