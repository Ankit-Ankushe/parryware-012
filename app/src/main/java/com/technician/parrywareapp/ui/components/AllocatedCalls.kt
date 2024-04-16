package com.technician.parrywareapp.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.ArrowCircleRight
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.technician.parrywareapp.ui.theme.*
import com.technician.parrywareapp.ui.viewModel.CustomViewModel
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.technician.parrywareapp.R
import com.technician.parrywareapp.models.Call
import com.technician.parrywareapp.readFromCache
import com.technician.parrywareapp.ui.components.dialogs.ShowAlertDialog

@Composable
fun AllocatedCalls(
  customViewModel: CustomViewModel,
  navController: NavHostController,
  context: Context,
) {
  val appState by customViewModel._stateFlow.collectAsState()
  val language = readFromCache(context, "lang.txt")

  var showLoader by remember { mutableStateOf(false) }
  var showAlertDialog by remember { mutableStateOf(false) }
  var showDistanceAlert by remember { mutableStateOf(false) }
  var showCommonAlert by remember { mutableStateOf(false) }
  var alertMessage by remember {mutableStateOf("")}

  fun onMapIconClicked(call: Call) {
    if(call.Customer_Location_Flag == "False"){
      alertMessage = "Don't have location for this complaint"
      showCommonAlert = true
    }else{
      val location = "${call.Customer_Latitude},${call.Customer_Longitude}"
      val url = "https://www.google.com/maps/search/?api=1&query=$location"
      val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
      context.startActivity(intent)
    }
  }
  fun onIcon1Clicked(call: Call){
    customViewModel.getCustomerComplaintHistory(call.ComplaintID.toLong(),language){ it ->
      if(it){
        navController.navigate("complaintHistory")
      }else{
        showAlertDialog = true
      }

    }
  }
  fun onRescheduleClicked(call: Call){
    customViewModel.getComplaintDetails(call.ComplaintID.toLong(),language){
      if(it){ navController.navigate("rescheduleCall") }else{
         Toast.makeText(context,"Error Occurred",Toast.LENGTH_SHORT).show()
      }
    }
  }
  fun onCancelClicked(call:Call){
    customViewModel.getComplaintDetails(call.ComplaintID.toLong(),language){
      if(it){navController.navigate("cancelCall")}else{
        Toast.makeText(context,"Error Occurred",Toast.LENGTH_SHORT).show()
      } }
  }

  fun onArrowClicked(call: Call) {

//    TO CHECK LOCATION GIVE PERMISSION TO USER TO GO INTO THE COMPLAINT IF HE IS UNDER 500 METER RADIUS
      val customerLat = call.Customer_Latitude
      val customerLong = call.Customer_Longitude
      if(call.Customer_Location_Flag == "True"){
        val longitude = appState.userCurrentLocation?.longitude.toString()
        val latitude = appState.userCurrentLocation?.latitude.toString()
        val distance =  calculateDistance(
          customerLat.toDouble(),
          customerLong.toDouble(),
          latitude.toDouble(),
          longitude.toDouble()
        )
        Log.d("Distance in allocated ",distance.toString())
        if(distance > 500){
          showDistanceAlert = true
        }else{
          customViewModel.getComplaintDetails(call.ComplaintID.toLong(),language){
            if(it){ navController.navigate("serviceCallForm1") }else{
              Toast.makeText(context,"Error Occurred",Toast.LENGTH_SHORT).show()
            } }
        }
      }else{
        customViewModel.getComplaintDetails(call.ComplaintID.toLong(),language){
          if(it){ navController.navigate("serviceCallForm1") }else{
            Toast.makeText(context,"Error Occurred",Toast.LENGTH_SHORT).show()
          } }
      }
//    ---------------------------------------------------------------------------------------
//    THIS IS TO DIRECTLY GIVE ACCESS TO USER WITHOUT CHECKING LOCATION
//    customViewModel.getComplaintDetails(call.ComplaintID.toLong(),language){
//            if(it){ navController.navigate("serviceCallForm1") } }
//    -----------------------------------------------------------------------------------------
  }

  if(showCommonAlert) { ShowAlertDialog(message = alertMessage, context = context, onDismiss = { showCommonAlert = false }) }
  if(showAlertDialog){ ShowAlertDialog(message = "Customer doesn't have call history", context = context,onDismiss = { showAlertDialog = false },title ="INFO") }
  if(showDistanceAlert){
    ShowAlertDialog(message = "You are not under 500meter from the customer location", context = context, onDismiss = { showDistanceAlert = false })
    ShowAlertDialog(message = "You are not under 500meter from the customer location", context = context, onDismiss = { showDistanceAlert = false })
  }
  Column(modifier = Modifier.padding(bottom = 20.dp) ,verticalArrangement = Arrangement.Center,horizontalAlignment = Alignment.CenterHorizontally) {
    if (appState.showLoader) { ShowLoader() } else { if (appState.allocatedCalls.isEmpty()) { NoData()
      } else {
        LazyColumn(modifier = Modifier.fillMaxHeight(0.91f)
        ) {
          items(appState.allocatedCalls) {
            Column(modifier = Modifier
              .fillMaxWidth()
              .padding(0.dp, 20.dp, 0.dp, 10.dp),horizontalAlignment = Alignment.CenterHorizontally
            ) {
              Column(modifier = Modifier
                .fillMaxWidth(0.9f)
                .shadow(
                  elevation = 10.dp,
                  RoundedCornerShape(
                    topStart = 16.dp,
                    topEnd = 16.dp,
                    bottomStart = 16.dp,
                    bottomEnd = 16.dp
                  )
                )
                .background(Color.White),
              ) {
                Card(modifier = Modifier
                  .height(IntrinsicSize.Min)
                  .fillMaxWidth(), shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 0.dp, bottomEnd = 0.dp)
                ) {
                  Row(modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
                  ) {
                    Box(modifier = Modifier
                      .weight(0.5f)
                      .fillMaxHeight()
                    ) {
                      Column(Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier
                          .fillMaxWidth()
                          .padding(5.dp, 0.dp, 0.dp, 0.dp)
                          .drawWithContent {
                            drawContent()
                            drawLine(
                              color = Grey100,
                              start = Offset(size.width, 0f),
                              end = Offset(size.width, size.height),
                              strokeWidth = 1.dp.toPx()
                            )
                            drawLine(
                              color = Grey100,
                              start = Offset(0f, size.height),
                              end = Offset(size.width, size.height),
                              strokeWidth = 1.dp.toPx()
                            )
                          }
                          .padding(10.dp)
                        ) {
                          Text(text =  stringResource(R.string.complaint_no), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                          Text(text = it.ComplaintNo, color = Blue500, fontSize = 15.sp)
                        }
                        Column(modifier = Modifier
                          .fillMaxWidth()
                          .drawWithContent {
                            drawContent()
                            drawLine(
                              color = Grey100,
                              start = Offset(size.width, 0f),
                              end = Offset(size.width, size.height),
                              strokeWidth = 1.dp.toPx()
                            )
                            drawLine(
                              color = Grey100,
                              start = Offset(0f, size.height),
                              end = Offset(size.width, size.height),
                              strokeWidth = 1.dp.toPx()
                            )
                          }
                          .padding(10.dp)
                        ) {
                          Text(text = stringResource(R.string.brand_type), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                          Text(text = it.BrandType, color = Blue500, fontSize = 15.sp)
                        }
                        Column(modifier = Modifier
                          .fillMaxWidth()
                          .drawWithContent {
                            drawContent()
                            drawLine(
                              color = Grey100,
                              start = Offset(size.width, 0f),
                              end = Offset(size.width, size.height),
                              strokeWidth = 1.dp.toPx()
                            )
                            drawLine(
                              color = Grey100,
                              start = Offset(0f, size.height),
                              end = Offset(size.width, size.height),
                              strokeWidth = 1.dp.toPx()
                            )
                          }
                          .padding(10.dp)
                        ) {
                          Text(text = stringResource(R.string.complaint_date), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                          Text(text = convertToFormattedDate(it.ComplaintDate), color = Blue500, fontSize = 15.sp)
                        }
                        Column(modifier = Modifier
                          .fillMaxWidth()
                          .drawWithContent {
                            drawContent()
                            drawLine(
                              color = Grey100,
                              start = Offset(size.width, 0f),
                              end = Offset(size.width, size.height),
                              strokeWidth = 1.dp.toPx()
                            )
                            drawLine(
                              color = Grey100,
                              start = Offset(0f, size.height),
                              end = Offset(size.width, size.height),
                              strokeWidth = 1.dp.toPx()
                            )
                          }
                          .padding(10.dp)
                        ) {
                          Text(text = stringResource(R.string.nature_of_complaint), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                          Text(text = it.ComplaintNature, color = Blue500, fontSize = 15.sp)
                        }
                      }
                    }
                    Box(modifier = Modifier
                      .weight(0.5f)
                      .fillMaxHeight()
                    ) {
                      Column(Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier
                          .fillMaxWidth()
                          .drawWithContent {
                            drawContent()
                            drawLine(
                              color = Grey100,
                              start = Offset(0f, size.height),
                              end = Offset(size.width, size.height),
                              strokeWidth = 1.dp.toPx()
                            )
                          }
                          .padding(10.dp)
                        ) {
                          Text(text = stringResource(R.string.customer_name), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                          Text(text = it.CustomerName, color = Blue500, fontSize = 15.sp)
                        }
                        Column(modifier = Modifier
                          .fillMaxWidth()
                          .drawWithContent {
                            drawContent()
                            drawLine(
                              color = Grey100,
                              start = Offset(0f, size.height),
                              end = Offset(size.width, size.height),
                              strokeWidth = 1.dp.toPx()
                            )
                          }
                          .padding(10.dp)
                        ) {
                          Text(text = stringResource(R.string.pincode), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                          Text(text = it.Pincode, color = Blue500, fontSize = 15.sp)
                        }
                        Column(modifier = Modifier
                          .fillMaxWidth()
                          .drawWithContent {
                            drawContent()
                            drawLine(
                              color = Grey100,
                              start = Offset(0f, size.height),
                              end = Offset(size.width, size.height),
                              strokeWidth = 1.dp.toPx()
                            )
                          }
                          .padding(10.dp)
                        ) {
                          Text(text = stringResource(R.string.mobile_number), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                          Text(text = it.TelephoneNo, color = Blue500, fontSize = 15.sp)
                        }
                        Column(modifier = Modifier
                          .fillMaxWidth()
                          .drawWithContent {
                            drawContent()
                            drawLine(
                              color = Grey100,
                              start = Offset(0f, size.height),
                              end = Offset(size.width, size.height),
                              strokeWidth = 1.dp.toPx()
                            )
                          }
                          .padding(10.dp)
                        ) {
                          Text(text = stringResource(R.string.total_amount), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                          Text(text = it.Total, color = Blue500, fontSize = 15.sp)
                        }
                      }
                    }
                  }
                  Box(modifier = Modifier.fillMaxHeight(), contentAlignment = Alignment.CenterEnd
                  ) {
                    Icon(imageVector = Icons.Rounded.ArrowCircleRight, contentDescription = "arrow right", modifier = Modifier
                      .size(40.dp)
                      .clickable { onArrowClicked(it) }, tint = Blue100)
                  }
                }

//----------------------------------------------------------//
                Column(modifier = Modifier
                  .fillMaxWidth()
                  .align(Alignment.CenterHorizontally), horizontalAlignment = Alignment.CenterHorizontally
                ) {
                  Column(modifier = Modifier
                    .fillMaxWidth()
                    .drawWithContent {
                      drawContent()
                      drawLine(
                        color = Grey100,
                        start = Offset(0f, size.height),
                        end = Offset(size.width, size.height),
                        strokeWidth = 1.dp.toPx()
                      )
                    }
                    .padding(10.dp)
                  )  {
                    Text(text = stringResource(R.string.address), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                    Text(text = it.Address, color = Blue500, fontSize = 15.sp)
                  }
                }
                if(it.pwplus == "True"){
                  Column(modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.CenterHorizontally), horizontalAlignment = Alignment.CenterHorizontally
                  ) {
                    Column(modifier = Modifier
                      .fillMaxWidth()
                      .drawWithContent {
                        drawContent()
                        drawLine(
                          color = Grey100,
                          start = Offset(0f, size.height),
                          end = Offset(size.width, size.height),
                          strokeWidth = 1.dp.toPx()
                        )
                      }
                      .padding(10.dp)
                    )  {
                      Text(text = stringResource(R.string.appointment_date_slot), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(20.dp)){
                        Text(text = it.appointmentdate, color = Blue500, fontSize = 15.sp)
                        Text(text = it.appointmentslot, color = Blue500, fontSize = 15.sp)
                      }
                    }
                  }
                  Column(modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.CenterHorizontally), horizontalAlignment = Alignment.CenterHorizontally
                  ) {
                    Column(modifier = Modifier
                      .fillMaxWidth()
                      .drawWithContent {
                        drawContent()
                        drawLine(
                          color = Grey100,
                          start = Offset(0f, size.height),
                          end = Offset(size.width, size.height),
                          strokeWidth = 1.dp.toPx()
                        )
                      }
                      .padding(10.dp)
                    )  {
                      Text(text = stringResource(R.string.products), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                      it.Products.forEach { product ->
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                          Text(text = product.pdtname,modifier = Modifier.fillMaxWidth(0.6f), color = Blue500, fontSize = 15.sp)
                          Text(text = product.price, color = Blue500, fontSize = 15.sp)
                          Text(text = product.quantity, color = Blue500, fontSize = 15.sp)
                        }
                      }
                    }
                  }
                }
//-----------------------------------------------------------------//

                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(topStart = 0.dp, topEnd = 0.dp, bottomStart = 16.dp, bottomEnd = 16.dp)
                ) {
                  Row(modifier = Modifier
                    .background(Grey100)
                    .fillMaxWidth()
                    .padding(0.dp, 10.dp), horizontalArrangement = Arrangement.SpaceAround
                  ) {
                    Icon(imageVector = Icons.Default.PermContactCalendar, contentDescription = "arrow right", tint = Blue700, modifier = Modifier
                      .size(30.dp)
                      .clickable { onIcon1Clicked(it) })
                    Icon(imageVector = Icons.Default.Call, contentDescription = "arrow right", tint = Blue700, modifier = Modifier
                      .size(30.dp)
                      .clickable {
                        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${it.TelephoneNo}"))
                        context.startActivity(intent)
                      })
                    Icon(imageVector = Icons.Default.LocationOn, contentDescription = "arrow right", tint = Blue700, modifier = Modifier
                      .size(30.dp)
                      .clickable { onMapIconClicked(it) })
                    Icon(imageVector = Icons.Default.EventRepeat, contentDescription = "arrow right", tint = Blue700, modifier = Modifier
                      .size(30.dp)
                      .clickable { onRescheduleClicked(it) })
                    Icon(imageVector = Icons.Default.History, contentDescription = "arrow right", tint = Blue700, modifier = Modifier
                      .size(30.dp)
                      .clickable { showAlertDialog = true })
                    Icon(imageVector = Icons.Outlined.Cancel, contentDescription = "arrow right", tint = Blue700, modifier = Modifier
                      .size(30.dp)
                      .clickable { onCancelClicked(it) })
                  }
                }
              }
            }
          }
        }
      }
    }
  }
}