package com.technician.parrywareapp.ui.components.historyServiceDetails
import android.util.Log
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowRight
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.*
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.technician.parrywareapp.R
import com.technician.parrywareapp.models.apiResponse.CallHistory
import com.technician.parrywareapp.ui.components.convertToFormattedDate
import com.technician.parrywareapp.ui.theme.Blue700
import com.technician.parrywareapp.ui.theme.DividerColor
import com.technician.parrywareapp.ui.theme.Grey700
import com.technician.parrywareapp.ui.theme.Grey900
import com.technician.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun VisitDetailsHistory(
  customViewModel: CustomViewModel,
){
  val appState by customViewModel._stateFlow.collectAsState()
  val visitDetails = if( appState.selectedHistoryCallDetails.CallHistory[0].VisitDate.isNullOrEmpty()){
    emptyList()
  }else{
    appState.selectedHistoryCallDetails.CallHistory
  }

  Log.d("visit details",visitDetails.toString())

  var expandedBox by remember { mutableStateOf<CallHistory?>(null) }
  var expandedVisitDate by remember { mutableStateOf("") }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(Color.White),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    //VISIT DETAILS
    Column(
      modifier = Modifier
        .fillMaxWidth(0.9f)
        .shadow(elevation = 10.dp, RoundedCornerShape(5.dp))
        .background(Color.White)
        .padding(7.dp, 0.dp),
    ){
      Text(text = stringResource(R.string.visit_details).toUpperCase(), Modifier.padding(0.dp,5.dp), Blue700, fontWeight = FontWeight.W700)
      Spacer(modifier = Modifier.height(10.dp))
      if(visitDetails.isNotEmpty()){
        visitDetails.forEach{visit ->
          Row(
            Modifier
              .fillMaxWidth()
              .border(1.dp, Grey700)
              .background(Color(android.graphics.Color.rgb(241, 241, 241)))
              .padding(12.dp)
              .clickable {
                if(expandedVisitDate ==  visit.VisitDate){
                  expandedVisitDate = ""
                }else{
                  expandedVisitDate = visit.VisitDate
                }
                expandedBox = if (expandedBox == visit) null else visit
              },
            verticalAlignment = Alignment.CenterVertically
          ){
            Text(text = stringResource(R.string.visit_date).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
            Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
            Text(text = convertToFormattedDate(visit.VisitDate), Modifier.fillMaxWidth(0.8f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
            if(visit.VisitDate == expandedVisitDate){
              Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = null, tint = Color.Black,modifier = Modifier.size(30.dp))
            }else{
              Icon(imageVector = Icons.Default.ArrowRight, contentDescription = null, tint = Color.Black,modifier = Modifier.size(30.dp))
            }
          }
          if(visit.VisitDate == expandedVisitDate){
            Spacer(modifier = Modifier.height(5.dp))
            VisitExpandedContent(visit)
            Spacer(modifier = Modifier.height(10.dp))
          }
          Spacer(modifier = Modifier.height(10.dp))
        }      }
    }
    Spacer(modifier = Modifier.height(10.dp))
  }

}

@Composable
fun VisitExpandedContent(visit: CallHistory) {
  Column (modifier = Modifier.padding(12.dp,0.dp)){
    Spacer(modifier = Modifier.height(10.dp))
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.visit_status).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = visit.visitstatus, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.remarks).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = visit.visitremarks, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.revisit_date).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = convertToFormattedDate(visit.revisitdate), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    // DATE FORMAT HERE IS "02 FEB 2022" LIKE THIS
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.end_date).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = convertToFormattedDate(visit.enddate), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.defect_name).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = visit.defectname, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.repair_description).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = visit.repairname, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.purchase_details).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = visit.PurchaseDetails, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.labour_bill_no).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = visit.LabourBillNo, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.labour_bill_amt).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = visit.LabourBillAmt, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.product_bill_no).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = visit.ProductsBillNo, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.product_bill_amt).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = visit.ProductsBillAmt, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.spares_bill_no).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = visit.SparesBillNo, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.spares_bill_amt).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = visit.SparesBillAmt, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.ccc_expenses_bill_no).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = visit.CCExpensesBillNo, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.ccc_expenses_bill_amt).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = visit.CCExpensesAmt, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.others_bill_no).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = visit.OthersBillNo, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.others_bill_amt).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = visit.OthersBillAmt, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
  }
}