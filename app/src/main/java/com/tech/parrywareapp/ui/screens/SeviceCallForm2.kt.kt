package com.tech.parrywareapp.ui.screens

import android.content.Context
import android.util.Log
import android.widget.Toast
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
import com.tech.parrywareapp.R
import com.tech.parrywareapp.data.PostClosedCallRequestBody
import com.tech.parrywareapp.readFromCache
import com.tech.parrywareapp.ui.components.*
import com.tech.parrywareapp.ui.components.dialogs.ShowSuccessDialog
import com.tech.parrywareapp.ui.components.serviceCallForm2.BillDetailsForm
import com.tech.parrywareapp.ui.components.serviceCallForm2.ComplaintDetails2
import com.tech.parrywareapp.ui.components.serviceCallForm2.ProductCategoryDetailsForm
import com.tech.parrywareapp.ui.theme.ButtonColor
import com.tech.parrywareapp.ui.viewModel.CustomViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.tech.parrywareapp.ui.components.dialogs.ShowAlertDialog
import kotlinx.coroutines.MainScope
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun ServiceCallForm2(
  customViewModel: CustomViewModel,
  navController: NavHostController,
  context: Context,
  fusedLocationClient: FusedLocationProviderClient,
  locationCallback: LocationCallback
) {
  val appState by customViewModel._stateFlow.collectAsState()
  val language = readFromCache(context, "lang.txt")

  val submitClicked = remember {mutableStateOf(false)}
  val replacementProductDetails = remember { mutableStateOf("") }
  val comment = remember { mutableStateOf("") }
  val (billNos, setBillNos) = remember { mutableStateOf<List<String>>(listOf()) }
  val (billAmounts, setBillAmounts) = remember { mutableStateOf<List<String>>(listOf()) }
  val (PCQuantities, setPCQuantities) = remember { mutableStateOf<List<String>>(listOf()) }
  val (PCRemarks, setPCRemarks) = remember { mutableStateOf<List<String>>(listOf()) }
  val selectedCallDetails = appState.complaintDetails.Complaint.firstOrNull()
  val showDialog = remember {mutableStateOf(false)}
  val submitForm2 =remember {mutableStateOf(false)}
  val showSuccessDialog = remember { mutableStateOf(false) }
  val successMessage = remember { mutableStateOf("") }
  val showSpinner = remember { mutableStateOf(false) }

  if(showSuccessDialog.value){
    ShowSuccessDialog(message = successMessage.value, context = context, onDismiss = { showSuccessDialog.value = false })
  }
  if(showDialog.value){
    ShowAlertDialog(message = "Not able to fetch your location", context = context, onDismiss = { showDialog.value = false })
  }
  if(submitClicked.value && submitForm2.value){
    submitClicked.value = false
    showSpinner.value = true
    GetLocation(fusedLocationClient = fusedLocationClient, customViewModel = customViewModel,context,locationCallback,){
      if(it){
        var technicianLongitude = appState.userCurrentLocation?.longitude.toString()
        var technicianLatitude = appState.userCurrentLocation?.latitude.toString()
        val pinCode = getPincodeFromLatLong(technicianLatitude.toDouble(),technicianLongitude.toDouble(),context)
        Log.d("Pin code", "$pinCode $technicianLatitude $technicianLongitude")

//COMMENTED CODE IS FOR LOCATION CHECK (USER UNDER 500M RADIUS) IF REQUIRED UNCOMMENT

//        val distance = selectedCallDetails?.let { selectedCall ->
//            calculateDistance(
//                selectedCall.Customer_Latitude.toDouble(),
//                selectedCall.Customer_Longitude.toDouble(),
//                technicianLatitude.toDouble(),
//                technicianLongitude.toDouble()
//              )
//        }
//        Log.d("Finally The distance is","$distance")

        var defectId : Int = 0
        var repairId : Int = 0
        if(appState.serviceCallWorkDetails.defectCode.isNotEmpty()){
          appState.defectCodes.forEach {
            if(appState.serviceCallWorkDetails.defectCode == it.DefectName){
              defectId = it.DefectID.toInt()
            }
          }
        }
        if(appState.serviceCallWorkDetails.repairCode.isNotEmpty()){
          appState.repairCodes.forEach {
            if(appState.serviceCallWorkDetails.repairCode == it.RepairDesc){
              repairId = it.RepairID.toInt()
            }
          }
        }
          if(technicianLongitude == null || technicianLatitude == null){
            showDialog.value = true
            submitClicked.value = false
          }else{
            selectedCallDetails?.let { selectedCall->
              val closedFormDetails = PostClosedCallRequestBody(
                complaintId = selectedCall.ComplaintID.toInt(),
                plumberId = appState.profileDetails.PlumberID.toInt(),
                warrantyStatus = if (appState.serviceCallVisitDetails.warrantyStatus == "In Warranty") "T" else if(appState.serviceCallVisitDetails.warrantyStatus == "Out Warranty") "F" else "S",
                noOfProducts =appState.serviceCallVisitDetails.noOfProducts.takeIf { it.isNotEmpty() }?.toInt() ?: 0,
                brandType = appState.serviceCallVisitDetails.brandType,
                purchaseDetails = appState.serviceCallVisitDetails.purchaseDetails,
                visitDate = convertDateToMMDDYYYY(getTodaysDate()),
                productChange = appState.serviceCallWorkDetails.productChange,
                defect = defectId,
                repair = repairId,
                imageUrl = "",
                visitStatus = "Closed",
                promoCode = selectedCall.PromoCode,
                remarks = appState.serviceCallWorkDetails.remarks,
                travelledKm = appState.serviceCallWorkDetails.travelledKm.takeIf { it.isNotEmpty() }?.toInt() ?: 0,
                labourBillNo = billNos[0],
                labourAmount = billAmounts[0].takeIf { it.isNotEmpty() }?.toInt() ?: 0,
                productBillNo = billNos[1],
                productAmount = billAmounts[1].takeIf { it.isNotEmpty() }?.toInt() ?: 0,
                spareBillNo = billNos[2],
                spareAmount = billAmounts[2].takeIf { it.isNotEmpty() }?.toInt() ?: 0,
                ccBillNo = billNos[3],
                ccAmount = billAmounts[3].takeIf { it.isNotEmpty() }?.toInt() ?: 0,
                otherBillNo = billNos[4],
                otherAmount = billAmounts[4].takeIf { it.isNotEmpty() }?.toInt() ?: 0,
                qty1 = PCQuantities[0].takeIf { it.isNotEmpty() }?.toInt() ?: 0,
                qty2 = PCQuantities[1].takeIf { it.isNotEmpty() }?.toInt() ?: 0,
                qty3 = PCQuantities[2].takeIf { it.isNotEmpty() }?.toInt() ?: 0,
                qty4 = PCQuantities[3].takeIf { it.isNotEmpty() }?.toInt() ?: 0,
                qty5 = PCQuantities[4].takeIf { it.isNotEmpty() }?.toInt() ?: 0,
                qty6 = PCQuantities[5].takeIf { it.isNotEmpty() }?.toInt() ?: 0,
                qty7 = PCQuantities[6].takeIf { it.isNotEmpty() }?.toInt() ?: 0,
                qty8 = PCQuantities[7].takeIf { it.isNotEmpty() }?.toInt() ?: 0,
                qty9 = PCQuantities[8].takeIf { it.isNotEmpty() }?.toInt() ?: 0,
                qty10 = PCQuantities[9].takeIf { it.isNotEmpty() }?.toInt() ?: 0,
                pcRemarks1 = PCRemarks[0],
                pcRemarks2 = PCRemarks[1],
                pcRemarks3 = PCRemarks[2],
                pcRemarks4 = PCRemarks[3],
                pcRemarks5 = PCRemarks[4],
                pcRemarks6 = PCRemarks[5],
                pcRemarks7 = PCRemarks[6],
                pcRemarks8 = PCRemarks[7],
                pcRemarks9 = PCRemarks[8],
                pcRemarks10 = PCRemarks[9],
                replacementDetails = replacementProductDetails.value,
                otpCode = "",
                closeRemarks = comment.value,
                imageNames = listOf(),
                imageNamesProduct = listOf(),
                close_complaint_latitude = technicianLatitude,
                close_complaint_longitude = technicianLongitude,
                close_pincode = pinCode,
                Standardexemptionremarks = appState.serviceCallVisitDetails.standardExemptionRemark
              )

//              Log.d("list",closedFormDetails.toString())
              appState.productDetailsSelectedImageUris.forEachIndexed {count,it ->
                val timestamp = SimpleDateFormat("yyyyMMdd_HHmmssSSS", Locale.getDefault()).format(
                  Date()
                )
                customViewModel.uploadFiles(MainScope(), createFileInDataDir(context,"ProDelImg_$timestamp.jpg",it)!!,selectedCall.ComplaintID,appState.profileDetails.PlumberID,"Product",context,"ProDelImg_$timestamp")
              }
              appState.productDetailsSelectedVideoUris.forEachIndexed { index, uri ->
                val timestamp = SimpleDateFormat("yyyyMMdd_HHmmssSSS", Locale.getDefault()).format(
                  Date()
                )
                customViewModel.uploadFiles(MainScope(), createFileInDataDir(context,"ProDelVid_$timestamp.mp4",uri)!!,selectedCall.ComplaintID,appState.profileDetails.PlumberID,"Product",context,"ProDelVid_$timestamp")
              }
              appState.purchaseDetailsSelectedImageUris.forEachIndexed { index, uri ->
                val timestamp = SimpleDateFormat("yyyyMMdd_HHmmssSSS", Locale.getDefault()).format(
                  Date()
                )
                customViewModel.uploadFiles(MainScope(), createFileInDataDir(context,"PurDelImg_$timestamp.jpg",uri)!!,selectedCall.ComplaintID,appState.profileDetails.PlumberID,"Bill",context,"PurDelImg_$timestamp")
              }
              customViewModel.postClosedCall(closedFormDetails){
                if(it){
                  customViewModel.getAllocatedAndRevisitCalls(appState.profileDetails.PlumberID.toInt(),language){
                    if(it){
                      showSpinner.value = false
                      successMessage.value ="Complaint closed successfully"
                      showSuccessDialog.value = true
                      navController.navigate("dashboard") } }
                }else{
                  Toast.makeText(context,context.getString(R.string.request_unsucsessful), Toast.LENGTH_SHORT).show()
                }
              }
            }
          }
        }
      }
  }

  GetLocation(fusedLocationClient = fusedLocationClient, customViewModel = customViewModel,context,locationCallback,){
    it
  }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(Color.White)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally
  ) {
    if(showSpinner.value){
      Column(modifier = Modifier.fillMaxHeight(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
      ){
        ShowLoader()
      }
    }else{
      Spacer(modifier = Modifier.height(20.dp))
      ComplaintDetails2(customViewModel)
      Spacer(modifier = Modifier.height(20.dp))
      BillDetailsForm(customViewModel,submitClicked,setBillNos,setBillAmounts)
      Spacer(modifier = Modifier.height(20.dp))
      ProductCategoryDetailsForm(customViewModel,submitClicked,replacementProductDetails,comment,setPCQuantities,setPCRemarks,context,submitForm2)
      Spacer(modifier = Modifier.height(20.dp))

      Column(
        modifier = Modifier
          .fillMaxWidth()
          .background(Color.White)
          .padding(0.dp, 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        Button(onClick = { submitClicked.value = true },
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