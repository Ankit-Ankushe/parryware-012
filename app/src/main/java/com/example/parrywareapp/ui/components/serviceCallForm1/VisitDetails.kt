package com.example.parrywareapp.ui.components.serviceCallForm1

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Camera
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.Divider
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.parrywareapp.R
import com.example.parrywareapp.ui.theme.Blue700
import com.example.parrywareapp.ui.theme.DividerColor
import com.example.parrywareapp.ui.theme.Grey700
import com.example.parrywareapp.ui.theme.Grey900

@Composable
fun VisitDetails() {
  var text by remember { mutableStateOf("") }
  Column(modifier = Modifier.fillMaxWidth(0.9f).shadow(elevation = 10.dp, RoundedCornerShape(5.dp)).background(Color.White).padding(7.dp, 0.dp),
  ) {
    Spacer(modifier = Modifier.height(10.dp))
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.visit_date).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp, 0.dp), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Text(text = "30/01/2024", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91, 166, 224)), fontWeight = FontWeight.W700, fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.brand_type).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp, 0.dp), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Row(modifier = Modifier,
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Text(text = "PARRYWARE", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91, 166, 224)), fontWeight = FontWeight.W700, fontSize = 12.sp)
        Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "drop down arrow",tint = Color.Black)
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.warranty_status).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp, 0.dp), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Row(modifier = Modifier, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Text(text = "IN WARRANTY", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91, 166, 224)), fontWeight = FontWeight.W700, fontSize = 12.sp)
        Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "drop down arrow", tint = Color.Black)
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.no_of_products).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp, 0.dp), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Row(modifier = Modifier, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Text(text = "1", Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91, 166, 224)), fontWeight = FontWeight.W700, fontSize = 12.sp)
        Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "drop down arrow",tint = Color.Black)
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
      Text(text = stringResource(R.string.purchase_details).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp, 0.dp), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Row(modifier = Modifier.height(40.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        BasicTextField(modifier = Modifier.clip(RoundedCornerShape(50.dp)).border(1.dp, Grey700, RoundedCornerShape(50.dp)).padding(10.dp).background(Color.White, MaterialTheme.shapes.small,).fillMaxWidth(),
          value = text,
          onValueChange = { text = it },
          singleLine = true,
          cursorBrush = SolidColor(Grey900),
          textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 13.sp,),
        )
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)

    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
    ) {
      Button(onClick = { /*TODO*/ }, colors = ButtonDefaults.buttonColors(Blue700)
      ) {
        Row(verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(imageVector = Icons.Default.PhotoCamera, contentDescription = "Camera", tint = Color.White)
          Spacer(modifier = Modifier.width(20.dp))
          Text(text = "UPLOAD PURCHASE DETAILS",color = Color.White)
        }
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
  }
}
