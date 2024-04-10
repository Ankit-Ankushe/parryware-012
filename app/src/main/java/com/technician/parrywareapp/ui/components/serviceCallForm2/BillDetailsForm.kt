package com.technician.parrywareapp.ui.components.serviceCallForm2

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.technician.parrywareapp.R
import com.technician.parrywareapp.ui.theme.*
import com.technician.parrywareapp.ui.viewModel.CustomViewModel


@Composable
fun BillDetailsForm(customViewModel: CustomViewModel, submitClicked: MutableState<Boolean>, setBillNos: (List<String>) -> Unit, setAmounts: (List<String>) -> Unit,
) {
  val billTypesArray = listOf("labour","products","spares","cc expenses","others")
  var billNumbers by remember { mutableStateOf(List(5) { "" }) }
  var amounts by remember { mutableStateOf(List(5) { "" }) }
  setBillNos(billNumbers)
  setAmounts(amounts)

  if(submitClicked.value){
    setBillNos(billNumbers)
    setAmounts(amounts)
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
      Text(text = stringResource(R.string.bill_details).toUpperCase(), Modifier.padding(0.dp, 5.dp), Blue700, fontWeight = FontWeight.W700)
    }
    Spacer(modifier = Modifier.height(10.dp))
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
    ) {
      Text(text = stringResource(R.string.bill_type).toUpperCase(), Modifier.weight(0.33f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Spacer(modifier = Modifier.width(10.dp))
      Text(text = stringResource(R.string.bill_no).toUpperCase(), Modifier.weight(0.33f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Spacer(modifier = Modifier.width(10.dp))
      Text(text = stringResource(R.string.amount).toUpperCase(), Modifier.weight(0.33f),Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    billTypesArray.forEachIndexed { index, it ->
      Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(text = it.toUpperCase(),Modifier.weight(0.33f), Blue400, fontWeight = FontWeight.W700, fontSize = 12.sp)
        Spacer(modifier = Modifier.width(10.dp))
        BasicTextField(modifier = Modifier.clip(RoundedCornerShape(5.dp)).weight(0.33f).border(1.dp, Grey700,RoundedCornerShape(5.dp)).padding(10.dp).background(Color.White, MaterialTheme.shapes.small,),
          value = billNumbers[index], onValueChange = {newValue ->
            billNumbers = billNumbers.toMutableList().also {
              it[index] = newValue
            }}, singleLine = true, cursorBrush = SolidColor(Grey900), textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 13.sp,),)
        Spacer(modifier = Modifier.width(10.dp))
        BasicTextField(modifier = Modifier.clip(RoundedCornerShape(5.dp)).weight(0.33f).border(1.dp, Grey700,RoundedCornerShape(5.dp)).padding(10.dp).background(Color.White, MaterialTheme.shapes.small,),
          value = amounts[index], onValueChange = {newValue ->
            amounts = amounts.toMutableList().also {
              it[index] = newValue
            }}, singleLine = true, cursorBrush = SolidColor(Grey900), textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 13.sp,),)
      }
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    }

  }
}