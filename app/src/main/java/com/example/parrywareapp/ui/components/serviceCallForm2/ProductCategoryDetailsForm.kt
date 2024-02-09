package com.example.parrywareapp.ui.components.serviceCallForm2

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Divider
import androidx.compose.material.LocalTextStyle
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.parrywareapp.ui.components.generateDetails
import com.example.parrywareapp.ui.theme.*
import com.example.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun ProductCategoryDetailsForm(
  customViewModel: CustomViewModel,
  submitClicked: MutableState<Boolean>,
  replacementProductDetails: MutableState<String>,
  comment: MutableState<String>,
  setPCQuantities: (List<String>) -> Unit,
  setPCRemarks: (List<String>) -> Unit,
) {
    val appState by customViewModel._stateFlow.collectAsState()
  var quantities by remember { mutableStateOf(List(10) { "" }) }
  var remarks by remember { mutableStateOf(List(10) { "" }) }
    LaunchedEffect(Unit){
      customViewModel.getProductCategories()
    }
    setPCQuantities(quantities)
    setPCRemarks(remarks)

    if(submitClicked.value){
      setPCQuantities(quantities)
      setPCRemarks(remarks)
    }
    Column(modifier = Modifier
      .fillMaxWidth(0.9f)
      .shadow(elevation = 10.dp, RoundedCornerShape(5.dp))
      .background(Color.White)
      .padding(7.dp, 0.dp),
    ) {
      Column(
        modifier = Modifier.fillMaxWidth()
      ) {
        Text(text = "PRODUCT CATEGORY DETAILS", Modifier.padding(0.dp, 5.dp), Blue700, fontWeight = FontWeight.W700)
      }
      Spacer(modifier = Modifier.height(10.dp))
      Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(text = "PRODUCT CATEGORY", Modifier.weight(0.4f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
        Spacer(modifier = Modifier.width(10.dp))
        Text(text = "QTY", Modifier.weight(0.2f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
        Spacer(modifier = Modifier.width(10.dp))
        Text(text = "REMARK", Modifier.weight(0.4f),
          Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      if(appState.productCategories.isNotEmpty()){
        appState.productCategories.forEachIndexed { index ,it ->
          Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(text = it.ProductCategoryName.toUpperCase(),Modifier.weight(0.4f), Blue400, fontWeight = FontWeight.W700, fontSize = 12.sp)
            Spacer(modifier = Modifier.width(10.dp))
            BasicTextField(modifier = Modifier
              .clip(RoundedCornerShape(5.dp))
              .weight(0.2f)
              .border(1.dp, Grey700, RoundedCornerShape(5.dp))
              .padding(10.dp)
              .background(Color.White, MaterialTheme.shapes.small,),
              value = quantities[index], onValueChange = { newValue ->
                quantities = quantities.toMutableList().also {
                  it[index] = newValue
                }}, singleLine = true, cursorBrush = SolidColor(Grey900), textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 13.sp,),
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
              )
            Spacer(modifier = Modifier.width(10.dp))
            BasicTextField(modifier = Modifier
              .clip(RoundedCornerShape(5.dp))
              .weight(0.4f)
              .border(1.dp, Grey700, RoundedCornerShape(5.dp))
              .padding(10.dp)
              .background(Color.White, MaterialTheme.shapes.small,),
              value = remarks[index], onValueChange = {newValue ->
                remarks = remarks.toMutableList().also {
                  it[index] = newValue
                }}, singleLine = true, cursorBrush = SolidColor(Grey900), textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 13.sp,),)
          }
          Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
        }
      }
      Spacer(modifier = Modifier.height(10.dp))
      Column {
        Text(text = "REPLACEMENT PRODUCT DETAILS", Modifier, Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
        Spacer(modifier = Modifier.height(5.dp))
        BasicTextField(modifier = Modifier
          .clip(RoundedCornerShape(20.dp))
          .fillMaxWidth()
          .height(50.dp)
          .border(1.dp, Grey700, RoundedCornerShape(20.dp))
          .padding(10.dp)
          .background(Color.White, MaterialTheme.shapes.large,),
          value = replacementProductDetails.value, onValueChange = {replacementProductDetails.value = it}, singleLine = true, cursorBrush = SolidColor(Grey900), textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 13.sp,),)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Spacer(modifier = Modifier.height(10.dp))
      Column {
        Text(text = "WRITE YOUR COMMENT", Modifier, Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
        Spacer(modifier = Modifier.height(5.dp))
        BasicTextField(modifier = Modifier
          .clip(RoundedCornerShape(20.dp))
          .fillMaxWidth()
          .height(120.dp)
          .border(1.dp, Grey700, RoundedCornerShape(20.dp))
          .padding(10.dp)
          .background(Color.White, MaterialTheme.shapes.large,)
          .verticalScroll((rememberScrollState())),
          value = comment.value, maxLines = 10, onValueChange = {comment.value = it}, singleLine = false, cursorBrush = SolidColor(Grey900), textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 13.sp,),)
      }
      Spacer(modifier = Modifier.height(10.dp))
    }
}