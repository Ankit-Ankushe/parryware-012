package com.technician.parrywareapp.ui.components.serviceCallForm2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.technician.parrywareapp.R
import com.technician.parrywareapp.ui.theme.Blue700
import com.technician.parrywareapp.ui.theme.DividerColor
import com.technician.parrywareapp.ui.theme.Grey900
import com.technician.parrywareapp.ui.viewModel.CustomViewModel


@Composable
fun ComplaintDetails2(customViewModel: CustomViewModel) {
  val appState by customViewModel._stateFlow.collectAsState()
  val selectedCallDetails = appState.complaintDetails.Complaint.firstOrNull()

  selectedCallDetails?.let { selectedCall ->
    Column(modifier = Modifier.fillMaxWidth(0.9f).shadow(elevation = 10.dp, RoundedCornerShape(5.dp)).background(Color.White).padding(7.dp,0.dp),
    ) {
      Column(modifier = Modifier.fillMaxWidth()
      ) {
        Text(text = stringResource(R.string.complaint_details).toUpperCase(), Modifier.padding(0.dp,5.dp), Blue700, fontWeight = FontWeight.W700)
      }
      Spacer(modifier = Modifier.height(10.dp))
      Row(
        Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.complaint_no).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = selectedCall.ComplaintNo.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(
        Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.nature_of_complaint).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = selectedCall.ComplaintNature.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(
        Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.customer_name).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = selectedCall.CustomerName.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    }
  }
}