package com.technician.parrywareapp.ui.components.serviceCallForm2

import android.annotation.SuppressLint
import android.content.Context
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.technician.parrywareapp.R
import com.technician.parrywareapp.ui.components.dialogs.ShowAlertDialog
import com.technician.parrywareapp.ui.theme.*
import com.technician.parrywareapp.ui.viewModel.CustomViewModel

@SuppressLint("SuspiciousIndentation")
@Composable
fun ProductCategoryDetailsForm(
  customViewModel: CustomViewModel,
  submitClicked: MutableState<Boolean>,
  replacementProductDetails: MutableState<String>,
  comment: MutableState<String>,
  setPCQuantities: (List<String>) -> Unit,
  setPCRemarks: (List<String>) -> Unit,
  context: Context,
  submitForm2: MutableState<Boolean>,
) {
    val appState by customViewModel._stateFlow.collectAsState()
  var quantities by remember { mutableStateOf(List(10) { "" }) }
  var remarks by remember { mutableStateOf(List(10) { "" }) }
  val alertMessage =  remember { mutableStateOf("") }
  var showAlertMessage = false
    LaunchedEffect(Unit){
      customViewModel.getProductCategories()
    }
    setPCQuantities(quantities)
    setPCRemarks(remarks)

    if(submitClicked.value){
      val isEmpty = isPCEmpty(quantities)
      if(isEmpty){
        submitForm2.value = false
        submitClicked.value = false
        showAlertMessage = true
        alertMessage.value = "Add At Least 1 Product Category"
      }else{
        submitForm2.value = true
        setPCQuantities(quantities)
        setPCRemarks(remarks)
      }
    }
  if(showAlertMessage){
    if(alertMessage.value.isNotEmpty()){
      ShowAlertDialog(message = alertMessage.value, context = context, onDismiss = { showAlertMessage = false })
    }
  }
    Column(modifier = Modifier.fillMaxWidth(0.9f).shadow(elevation = 10.dp, RoundedCornerShape(5.dp)).background(Color.White).padding(7.dp, 0.dp),
    ) {
      Column(modifier = Modifier.fillMaxWidth()
      ) {
        Text(text = stringResource(R.string.product_category_details).toUpperCase(), Modifier.padding(0.dp, 5.dp), Blue700, fontWeight = FontWeight.W700)
      }
      Spacer(modifier = Modifier.height(10.dp))
      Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(text = stringResource(R.string.product_category).toUpperCase(), Modifier.weight(0.4f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
        Spacer(modifier = Modifier.width(10.dp))
        Text(text = stringResource(R.string.qty).toUpperCase(), Modifier.weight(0.2f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
        Spacer(modifier = Modifier.width(10.dp))
        Text(text = stringResource(R.string.remark).toUpperCase(), Modifier.weight(0.4f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      if(appState.productCategories.isNotEmpty()){
        appState.productCategories.forEachIndexed { index ,it ->
          Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(text = it.ProductCategoryName.toUpperCase(),Modifier.weight(0.4f), Blue400, fontWeight = FontWeight.W700, fontSize = 12.sp)
            Spacer(modifier = Modifier.width(10.dp))
            BasicTextField(modifier = Modifier.clip(RoundedCornerShape(5.dp)).weight(0.2f).border(1.dp, Grey700, RoundedCornerShape(5.dp)).padding(10.dp).background(Color.White, MaterialTheme.shapes.small,),
              value = quantities[index], onValueChange = {newValue ->
                if (newValue.matches("^[0-9]*$".toRegex())) {
                  quantities = quantities.toMutableList().also {
                    it[index] = newValue
                  }
                }}, singleLine = true, cursorBrush = SolidColor(Grey900), textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 13.sp,),
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            Spacer(modifier = Modifier.width(10.dp))
            BasicTextField(modifier = Modifier.clip(RoundedCornerShape(5.dp)).weight(0.4f).border(1.dp, Grey700, RoundedCornerShape(5.dp)).padding(10.dp).background(Color.White, MaterialTheme.shapes.small,),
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
        Text(text =stringResource(R.string.replacement_product_details).toUpperCase(), Modifier, Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
        Spacer(modifier = Modifier.height(5.dp))
        BasicTextField(modifier = Modifier.clip(RoundedCornerShape(20.dp)).fillMaxWidth().height(50.dp).border(1.dp, Grey700, RoundedCornerShape(20.dp)).padding(10.dp).background(Color.White, MaterialTheme.shapes.large,),
          value = replacementProductDetails.value, onValueChange = {replacementProductDetails.value = it}, singleLine = true, cursorBrush = SolidColor(Grey900), textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 13.sp,),)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Spacer(modifier = Modifier.height(10.dp))
      Column {
        Text(text = stringResource(R.string.write_your_comment).toUpperCase(), Modifier, Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
        Spacer(modifier = Modifier.height(5.dp))
        BasicTextField(modifier = Modifier.clip(RoundedCornerShape(20.dp)).fillMaxWidth().height(120.dp).border(1.dp, Grey700, RoundedCornerShape(20.dp)).padding(10.dp).background(Color.White, MaterialTheme.shapes.large,).verticalScroll((rememberScrollState())),
          value = comment.value, maxLines = 10, onValueChange = {comment.value = it}, singleLine = false, cursorBrush = SolidColor(Grey900), textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 13.sp,),)
      }
      Spacer(modifier = Modifier.height(10.dp))
    }
}

fun isPCEmpty(array: List<String>): Boolean {
  array.forEach {
    if(it.isNotEmpty()){
      return false
    }
  }
  return true
}
