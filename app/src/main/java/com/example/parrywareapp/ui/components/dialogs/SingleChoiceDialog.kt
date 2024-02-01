package com.example.parrywareapp.ui.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.parrywareapp.ui.theme.*

@Composable
fun AlertSingleChoiceView(
  state: MutableState<Boolean>,
  optionArray: List<String>,
  title: String,
  setSelectedOption: (String) -> Unit,
  selectedOption : String,
) {
  Log.d("option array", optionArray.joinToString() + title)
  CommonDialog(title = title, state = state) {
    SingleChoiceView(state,optionArray,title,setSelectedOption,selectedOption)
  }
}

@Composable
fun SingleChoiceView(
  state: MutableState<Boolean>,
  optionArray: List<String>,
  title: String,
  setSelectedOption: (String) -> Unit,
  selectedOption : String,
) {
//  val optionArray =
//    listOf<String>("open", "closed", "on hold", "closed", "on hold")
//  val (selectedOption, onOptionSelected) = remember { mutableStateOf("") }

  fun getLengthOfOptionArray(): Boolean {
    return optionArray.size > 5
  }
  Column(Modifier.fillMaxWidth(0.8f).clip(RoundedCornerShape(10.dp)).background(Color.White, RoundedCornerShape(10.dp))
  ) {
    Column(modifier = Modifier.fillMaxWidth()) {
      Column(modifier = Modifier.padding(20.dp, 7.dp)) {
        Text(text = title, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black) }
        Divider(color = Grey200)
      }
    Column(modifier =
      if(getLengthOfOptionArray()) {
        Modifier.fillMaxHeight(0.4f).verticalScroll(rememberScrollState())
      } else { Modifier.height(IntrinsicSize.Min) }
        .fillMaxWidth()
    ) {
      optionArray.forEach { text ->
        Row(Modifier.fillMaxWidth()
            .selectable(
              selected = (text == selectedOption),
              onClick = {
                setSelectedOption(text)
              }), verticalAlignment = Alignment.CenterVertically
        ) {
          RadioButton(
            selected = (text == selectedOption),
            onClick = { setSelectedOption(text) },
            colors = RadioButtonDefaults.colors(Blue700, Grey700)
          )
          Text(
            text = text,
            modifier = Modifier.padding(start = 5.dp),
            color = Color.Black
          )
        }
      }
    }
    Column(modifier = Modifier.fillMaxWidth()) {
      Divider(color = Grey200)
      Row(modifier = Modifier.padding(20.dp, 4.dp).fillMaxWidth(), horizontalArrangement = Arrangement.End
      ) {
        Button(
          onClick = { state.value = false },
          colors = ButtonDefaults.buttonColors(Blue700),
          shape = CircleShape
        ) {
          Text(text = "Cancel", color = Color.White)
        }
        Spacer(modifier = Modifier.width(10.dp))
        Button(
          onClick = { state.value = false },
          colors = ButtonDefaults.buttonColors(Blue700, disabledBackgroundColor = Grey200),
          shape = CircleShape,
          enabled = selectedOption != ""
        ) {
          Text(text = "Ok", color = Color.White)
        }
      }
    }
  }
}