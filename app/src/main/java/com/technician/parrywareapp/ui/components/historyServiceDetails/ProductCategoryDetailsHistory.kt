package com.technician.parrywareapp.ui.components.historyServiceDetails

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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.technician.parrywareapp.R
import com.technician.parrywareapp.ui.theme.Blue700
import com.technician.parrywareapp.ui.theme.DividerColor
import com.technician.parrywareapp.ui.theme.Grey900
import com.technician.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun ProductCategoryDetailsHistory(customViewModel: CustomViewModel){
  val appState by customViewModel._stateFlow.collectAsState()
  val selectedCallDetails = appState.selectedHistoryCallDetails
  //PRODUCT CATEGORY DETAILS FILES
  val productCategoryDetails = if(selectedCallDetails.ProductCategoryDetails[0].Message.isNullOrBlank()){
    selectedCallDetails.ProductCategoryDetails
  }else{
    emptyList()
  }
  Column(
    modifier = Modifier
      .fillMaxWidth(0.9f)
      .shadow(elevation = 10.dp, RoundedCornerShape(5.dp))
      .background(
        Color.White
      )
      .padding(7.dp, 0.dp),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth()
    ) {
      Text(
        text = stringResource(R.string.product_category_details).toUpperCase(),
        Modifier.padding(0.dp, 5.dp),
        Blue700,
        fontWeight = FontWeight.W700
      )
    }
    Spacer(modifier = Modifier.height(10.dp))
    productCategoryDetails.forEach {
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.product_category).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = it.ProductCategoryName.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.qty).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = it.Qty.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = stringResource(R.string.remarks).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = it.Remarks.toUpperCase(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 10.dp), Color.Black, thickness = 2.dp)
      Spacer(modifier = Modifier.height(10.dp))
    }
  }
}