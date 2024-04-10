package com.technician.parrywareapp.ui.components.serviceCallForm1

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.unit.dp
import com.technician.parrywareapp.R
import com.technician.parrywareapp.ui.theme.Blue700
import com.technician.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun ReplacementDetails(customViewModel: CustomViewModel) {
  Column(
    modifier = Modifier
      .fillMaxWidth(0.9f)
      .shadow(
        elevation = 10.dp,
        RoundedCornerShape(5.dp)
      )
      .background(Color.White)
      .padding(7.dp,0.dp)
    ,
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
    ) {
      Text(
        text = stringResource(R.string.replacement_details).toUpperCase(),
        Modifier.padding(0.dp, 5.dp),
        Blue700,
        fontWeight = FontWeight.W700
      )
    }
  }
}