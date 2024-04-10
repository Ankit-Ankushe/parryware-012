package com.technician.parrywareapp.ui.components


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.material.Divider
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
import com.technician.parrywareapp.ui.components.convertToFormattedDate
import com.technician.parrywareapp.ui.theme.Blue700
import com.technician.parrywareapp.ui.theme.DividerColor
import com.technician.parrywareapp.ui.theme.Grey900
import com.technician.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun HistoryComplaintDetails(customViewModel: CustomViewModel) {
  val appState by customViewModel._stateFlow.collectAsState()
  val selectedCallDetails = appState.selectedHistoryCallDetails.Complaint.firstOrNull()
  val address = selectedCallDetails?.let { "${it.HouseNo}, ${it.StreetName}, ${it.Area}" } ?: ""

  selectedCallDetails?.let { selectedCall ->
    Column(
      modifier = Modifier.fillMaxWidth(0.9f).shadow(elevation = 10.dp, RoundedCornerShape(5.dp)).background(Color.White).padding(7.dp,0.dp),
    ) {
      Column(modifier = Modifier.fillMaxWidth()
      ) {
        Text(text = stringResource(R.string.complaint_details).toUpperCase(), Modifier.padding(0.dp,5.dp), Blue700, fontWeight = FontWeight.W700)
      }
      Spacer(modifier = Modifier.height(10.dp))
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.complaint_no).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = selectedCall.ComplaintNo.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.nature_of_complaint).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = selectedCall.ComplaintNature.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.customer_name).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = selectedCall.CustomerName.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.address).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = address.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.landmark).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = selectedCall.LandMark.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.travelled_km).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = selectedCall.TravelledKM.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.mobile_number).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = selectedCall.TelephoneNo.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.alternate_number).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = selectedCall.Mobile.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.complaint_date).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = convertToFormattedDate(selectedCall.ComplaintDate!!), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.ccc_name).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = selectedCall.MemberName.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.crm_status).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text =selectedCall.Status.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.promo_code).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = selectedCall.PromoCode.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.purchase_details).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = selectedCall.PurchaseDetails.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.purchase_date).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = convertToFormattedDate(selectedCall.PurchaseDate), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
        Row(Modifier.fillMaxWidth()
        ) {
          Text(text = stringResource(R.string.brand_type).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
          Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
          Text(text = selectedCall.BrandType.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
        }
        Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
        Row(Modifier.fillMaxWidth()
        ) {
          Text(text = stringResource(R.string.warranty_status).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
          Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
          Text(text = selectedCall.WarrantyStatus.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
        }
        if(selectedCall.WarrantyStatus.toUpperCase() == "STANDARD EXEMPTION"){
          Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
          Row(Modifier.fillMaxWidth()
          ) {
            Text(text = "${stringResource(R.string.standard_exemption).toUpperCase()} ${stringResource(R.string.remark).toUpperCase()}", Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
            Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
            Text(text = selectedCall.StandardExemption.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
          }
        }
        Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
        Row(Modifier.fillMaxWidth()
        ) {
          Text(text = stringResource(R.string.no_of_products).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
          Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
          Text(text = selectedCall.NoofProducts.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
        }
        Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    }
  }
}