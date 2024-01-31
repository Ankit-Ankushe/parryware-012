package com.example.parrywareapp.ui.components.serviceCallForm1

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.material.Divider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.capitalize
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.parrywareapp.R
import com.example.parrywareapp.ui.theme.Blue100
import com.example.parrywareapp.ui.theme.Blue700
import com.example.parrywareapp.ui.theme.DividerColor
import com.example.parrywareapp.ui.theme.Grey900
import java.util.*

@Composable
fun ComplaintDetails(history:Boolean){
  Column(
    modifier = Modifier.fillMaxWidth(0.98f).shadow(elevation = 10.dp, RoundedCornerShape(5.dp)).background(Color.White).padding(7.dp,0.dp),
  ) {
    Column(modifier = Modifier.fillMaxWidth()
    ) {
      Text(text = "COMPLAINT DETAILS", Modifier.padding(0.dp,5.dp), Blue700, fontWeight = FontWeight.W700)
    }
    Spacer(modifier = Modifier.height(10.dp))
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.complaint_no).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = "CCJAI/090124/02", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.nature_of_complaint).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = "LEAKAGE", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.customer_name).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = "JAYA KUMARAN", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.address).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = "69,SOUTH PONNAGARAM, RAHAPALAVI,MADURAI - 626108", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.landmark).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = "NEAR RETTAI PILLAYAR KOVIL", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.mobile_number).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = "9841437062", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.alternate_number).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = "", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.complaint_date).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = "09/01/2024", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.ccc_name).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = "TEST CCC", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.crm_status).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = "WORK IN PROGRESS", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.promo_code).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = "", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.purchase_details).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = "", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.purchase_date).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = "", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    if(history == true){
      Row(Modifier.fillMaxWidth()
      ) {
        Text(text = stringResource(R.string.brand_type).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = "PERRYWARE", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth()
      ) {
        Text(text = stringResource(R.string.warranty_status).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = "IN WARRANTY", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth()
      ) {
        Text(text = stringResource(R.string.no_of_products).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
        Text(text = "1", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    }
  }
}