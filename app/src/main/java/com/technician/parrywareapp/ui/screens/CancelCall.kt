package com.technician.parrywareapp.ui.screens


import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.technician.parrywareapp.ui.components.dialogs.ShowAlertDialog
import com.technician.parrywareapp.R
import com.technician.parrywareapp.data.PostCancelledCallRequest
import com.technician.parrywareapp.data.ReschedulingRequestBody
import com.technician.parrywareapp.readFromCache
import com.technician.parrywareapp.ui.components.dialogs.ShowSuccessDialog
import com.technician.parrywareapp.ui.components.getTodaysDate
import com.technician.parrywareapp.ui.theme.*
import com.technician.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun CancelCall(
  customViewModel: CustomViewModel,
  navController: NavHostController,
  context: Context
) {
  val appState by customViewModel._stateFlow.collectAsState()
  val language = readFromCache(context, "lang.txt")

  val selectedCallDetails = appState.complaintDetails.Complaint.firstOrNull()
  val reasonForReschedule = remember { mutableStateOf("") }
  var travelledKm by remember { mutableStateOf("") }
  val showAlert = remember { mutableStateOf(false) }
  val alertMessage = remember { mutableStateOf("") }
  val showSuccessDialog = remember { mutableStateOf(false) }
  val successMessage = remember { mutableStateOf("") }

  if(showSuccessDialog.value){
    ShowSuccessDialog(message = successMessage.value, context = context, onDismiss = { showSuccessDialog.value = false })
  }
  if(showAlert.value){
    ShowAlertDialog(message = alertMessage.value, context = context, onDismiss = { showAlert.value = false })
  }
  fun onSubmit(){
    if(reasonForReschedule.value.isEmpty()){
      alertMessage.value = "Add reason for rescheduling"
      showAlert.value = true
    }else if(travelledKm.isEmpty()){
      alertMessage.value = "Add Travelled Km"
      showAlert.value = true
    }else{
      navController.navigate("dashboard")
      selectedCallDetails?.let { selectedCall ->
        val cancelRequestBody = PostCancelledCallRequest(
          visitStatus = "Cancelled",
          remarks = reasonForReschedule.value,
          plumberid = appState.profileDetails.PlumberID.toInt(),
          complaintid = selectedCall.ComplaintID.toInt(),
          travelledKm = travelledKm.toInt()
        )
        customViewModel.postCancelledCall(cancelRequestBody){
          if(it){
            successMessage.value ="Complaint cancelled successfully"
            showSuccessDialog.value = true
            customViewModel.getAllocatedAndRevisitCalls(appState.profileDetails.PlumberID.toInt(),language){
              if(it){
                navController.navigate("dashboard")
              }
            }
          }else{
            Toast.makeText(context,context.getString(R.string.request_unsucsessful), Toast.LENGTH_SHORT).show()

          }
        }
      }
    }
  }

  selectedCallDetails?.let { selectedCall ->
    Column(modifier = Modifier
      .fillMaxSize()
      .background(Color.White), horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Spacer(modifier = Modifier.height(20.dp))
      Column(modifier = Modifier
        .fillMaxWidth(0.9f)
        .shadow(elevation = 10.dp, RoundedCornerShape(5.dp))
        .background(Color.White)
        .padding(7.dp, 0.dp),
      ) {
        Spacer(modifier = Modifier.height(10.dp))
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
        ) {
          Text(text = stringResource(R.string.complaint_no).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
          Text(text = ":", Modifier.padding(20.dp, 0.dp), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
          Text(text = selectedCall.ComplaintNo.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91, 166, 224)), fontWeight = FontWeight.W700, fontSize = 12.sp)
        }
        Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
        ) {
          Text(text = stringResource(R.string.nature_of_complaint).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
          Text(text = ":", Modifier.padding(20.dp, 0.dp), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
          Text(text = selectedCall.ComplaintNature.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91, 166, 224)), fontWeight = FontWeight.W700, fontSize = 12.sp)
        }
        Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
        ) {
          Text(text = stringResource(R.string.customer_name).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
          Text(text = ":", Modifier.padding(20.dp, 0.dp), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
          Text(text = selectedCall.CustomerName.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91, 166, 224)), fontWeight = FontWeight.W700, fontSize = 12.sp)
        }
        Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
        Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
        ) {
          Text(text = stringResource(R.string.travelled_km).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
          Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
          Row(modifier = Modifier.height(40.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween
          ) {
            BasicTextField(
              modifier = Modifier
                .clip(RoundedCornerShape(50.dp))
                .border(1.dp, Grey700, RoundedCornerShape(50.dp))
                .padding(10.dp)
                .background(Color.White, MaterialTheme.shapes.small)
                .fillMaxWidth(),
              value = travelledKm, onValueChange = {newValue ->
                if (newValue.matches("^[0-9]+\$".toRegex()) || newValue.isEmpty()) {
                  travelledKm = newValue
                }
              }, singleLine = true, textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 14.sp,),
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            )
          }
        }
        Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
        Spacer(modifier = Modifier.height(10.dp))
        Column {
          Text(text = stringResource(R.string.reason_for_rescheduling).toUpperCase(), Modifier, Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
          Spacer(modifier = Modifier.height(5.dp))
          BasicTextField(modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .fillMaxWidth()
            .height(120.dp)
            .border(1.dp, Grey700, RoundedCornerShape(20.dp))
            .padding(10.dp)
            .background(Color.White, MaterialTheme.shapes.large,)
            .verticalScroll((rememberScrollState())), value = reasonForReschedule.value, maxLines = 10, onValueChange = {reasonForReschedule.value = it}, singleLine = false, cursorBrush = SolidColor(Grey900), textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 13.sp,),)
        }
        Spacer(modifier = Modifier.height(10.dp))
      }
      Spacer(modifier = Modifier.height(20.dp))

      Column(modifier = Modifier
        .fillMaxWidth()
        .background(Color.White)
        .padding(0.dp, 10.dp), horizontalAlignment = Alignment.CenterHorizontally
      ) {
        Button(onClick = {onSubmit()}, modifier = Modifier.fillMaxWidth(0.7f), colors = ButtonDefaults.buttonColors(ButtonColor), shape = RoundedCornerShape(50.dp)
        ) {
          Text(text = stringResource(id = R.string.submit),color = Color.White)
        }
      }
    }
  }
}