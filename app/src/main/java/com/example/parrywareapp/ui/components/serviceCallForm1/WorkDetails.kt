package com.example.parrywareapp.ui.components.serviceCallForm1

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.Divider
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.parrywareapp.R
import com.example.parrywareapp.ui.theme.*

@Composable
fun WorkDetails() {
  var modelChange by remember { mutableStateOf("") }
  var remarks by remember { mutableStateOf("") }
  Column(modifier = Modifier.fillMaxWidth(0.9f).shadow(elevation = 10.dp, RoundedCornerShape(5.dp)).background(Color.White).padding(7.dp, 0.dp),
  ) {
    Column(modifier = Modifier.fillMaxWidth()
    ) {
      Text(text = "WORK DETAILS", Modifier.padding(0.dp, 5.dp), Blue700, fontWeight = FontWeight.W700)
    }
    Spacer(modifier = Modifier.height(10.dp))
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.model_change).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Row(modifier = Modifier.height(40.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        BasicTextField(
          modifier = Modifier.clip(RoundedCornerShape(50.dp)).border(1.dp, Grey700, RoundedCornerShape(50.dp)).padding(10.dp).background(Color.White, MaterialTheme.shapes.small,).fillMaxWidth(),
          value = modelChange,
          onValueChange = { modelChange = it },
          singleLine = true,
          cursorBrush = SolidColor(Color.Gray),
          textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 13.sp, background = Color.White,),
        )
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.defect_code).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Row(modifier = Modifier, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Text(text = "-SELECT-", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
        Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "drop down arrow",tint = Color.Black)
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.repair_code).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Row(modifier = Modifier, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Text(text = "-SELECT-", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
        Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "drop down arrow",tint = Color.Black)
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth()
    ) {
      Button(onClick = { /*TODO*/ }, colors = ButtonDefaults.buttonColors(Blue700)
      ) {
        Row(verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(imageVector = Icons.Default.PhotoCamera, contentDescription = "Camera", tint = Color.White)
          Spacer(modifier = Modifier.width(20.dp))
          Text(text = "UPLOAD PRODUCT DETAILS", color = Color.White)
        }
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.visit_status).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Row(modifier = Modifier, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Text(text = "CLOSED", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
        Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "drop down arrow",tint = Color.Black)
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.remarks).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Row(modifier = Modifier.height(40.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        BasicTextField(
          modifier = Modifier.clip(RoundedCornerShape(50.dp)).border(1.dp, Grey700, RoundedCornerShape(50.dp)).padding(10.dp).background(Color.White, MaterialTheme.shapes.small,).fillMaxWidth(),
          value = remarks,
          onValueChange = { remarks = it },
          singleLine = true,
          cursorBrush = SolidColor(Grey900),
          textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 13.sp),
        )
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
  }
}