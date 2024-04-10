package com.technician.parrywareapp.ui.screens

import android.content.Context
import android.graphics.Color.rgb
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowRight
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.technician.parrywareapp.R
import com.technician.parrywareapp.models.apiResponse.ComplaintDetail
import com.technician.parrywareapp.ui.theme.*
import com.technician.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun CustomerComplaintHistory(
  customViewModel: CustomViewModel,
  navController: NavHostController,
  context: Context
){
  val appState by customViewModel._stateFlow.collectAsState()
  val customerDetails = appState.customerCallHistory.CustomerDetails[0]
  val complaintDetails = appState.customerCallHistory.ComplaintDetails

  var expandedBox by remember { mutableStateOf<ComplaintDetail?>(null) }
  var expandedComplaintId by remember { mutableStateOf("") }


  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(Color.White)
      .verticalScroll(rememberScrollState()),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    //CUSTOMER DETAILS
    Spacer(modifier = Modifier.height(20.dp))
    Column(
      modifier = Modifier
        .fillMaxWidth(0.9f)
        .shadow(elevation = 10.dp, RoundedCornerShape(5.dp))
        .background(Color.White)
        .padding(7.dp, 0.dp),
    ) {
      Text(text = stringResource(R.string.customer_details).toUpperCase(), Modifier.padding(0.dp,5.dp), Blue700, fontWeight = FontWeight.W700)
      Spacer(modifier = Modifier.height(10.dp))
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.customer_name).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = customerDetails.CustomerName.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Spacer(modifier = Modifier.height(10.dp))
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.area).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = customerDetails.Area.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Spacer(modifier = Modifier.height(10.dp))
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.mobile_number).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = customerDetails.TelephoneNo.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Spacer(modifier = Modifier.height(10.dp))
    }
    Spacer(modifier = Modifier.height(20.dp))

    //COMPLAINT DETAILS
    Column(
      modifier = Modifier
        .fillMaxWidth(0.9f)
        .shadow(elevation = 10.dp, RoundedCornerShape(5.dp))
        .background(Color.White)
        .padding(7.dp, 0.dp),
    ){
      Text(text = stringResource(R.string.complaint_details).toUpperCase(), Modifier.padding(0.dp,5.dp), Blue700, fontWeight = FontWeight.W700)
      Spacer(modifier = Modifier.height(10.dp))
      complaintDetails.forEach{complaint ->
        Row(
          Modifier
            .fillMaxWidth()
            .border(1.dp, Grey700)
            .background(Color(rgb(241,241,241)))
            .padding(12.dp)
            .clickable {
              if(expandedComplaintId ==  complaint.ComplaintID){
                expandedComplaintId = ""
              }else{
                expandedComplaintId = complaint.ComplaintID
              }
              expandedBox = if (expandedBox == complaint) null else complaint
            }    ,
          verticalAlignment = Alignment.CenterVertically
        ){
          Text(text = stringResource(R.string.complaint_no).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
          Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
          Text(text = complaint.ComplaintNo.toUpperCase(), Modifier.fillMaxWidth(0.8f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
          if(complaint.ComplaintID == expandedComplaintId){
            Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = null, tint = Color.Black,modifier = Modifier.size(30.dp))
          }else{
            Icon(imageVector = Icons.Default.ArrowRight, contentDescription = null, tint = Color.Black,modifier = Modifier.size(30.dp))
          }
        }
        if(complaint.ComplaintID == expandedComplaintId){
          Spacer(modifier = Modifier.height(5.dp))
          ExpandedContent(complaint)
          Spacer(modifier = Modifier.height(10.dp))
        }
        Spacer(modifier = Modifier.height(10.dp))
      }
    }
    Spacer(modifier = Modifier.height(10.dp))
  }
}
@Composable
fun ExpandedContent(complaint: ComplaintDetail) {
  Column (modifier = Modifier.padding(12.dp,0.dp)){
    Spacer(modifier = Modifier.height(10.dp))
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.complaint_date).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = complaint.ComplaintDate, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.visit_date).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = complaint.VisitDate, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.completed_date).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = complaint.CompletedDate, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    // DATE FORMAT HERE IS "02 FEB 2022" LIKE THIS
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.visit_status).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = complaint.Status, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.remarks).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = complaint.VisitRemarks, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.plumber_name).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = complaint.PlumberName, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
  }
}