package com.example.parrywareapp.ui.components.serviceCallForm1
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Forward
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.*
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.parrywareapp.R
import com.example.parrywareapp.ui.components.convertToFormattedDate
import com.example.parrywareapp.ui.theme.Blue700
import com.example.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun visitDetailsHistory(customViewModel: CustomViewModel){

  Column(
    modifier = Modifier
      .fillMaxWidth(0.9f)
      .shadow(
        elevation = 10.dp,
        RoundedCornerShape(5.dp)
      )
      .background(Color.White)
      .padding(7.dp)
    ,
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
    ) {
      Text(
        stringResource(R.string.visit_details),
        Modifier.padding(0.dp, 5.dp),
        Blue700,
        fontWeight = FontWeight.W700)
      CollapsibleContainer(customViewModel)
    }
  }
}

@Composable
fun CollapsibleContainer(customViewModel: CustomViewModel){
  val appState by customViewModel._stateFlow.collectAsState()
  var expanded by remember { mutableStateOf(false) }
  val selectedCallDetails = appState.selectedHistoryCallDetails.OldCallHistory.firstOrNull()

  Surface(
    modifier = Modifier
      .fillMaxWidth(),
    color = Color.White,
    contentColor = Color.Black
  ) {
    Column(
      modifier = Modifier
        .clickable { expanded = !expanded }
    ) {
      Row(
        modifier = Modifier
          .background(Color.LightGray)
          .padding(5.dp)
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(stringResource(R.string.visit_date)+" ${""}")
        }
        ExpandCollapseIcon(expanded = expanded)
      }

      if (expanded) {
        Text("Visit Remarks: ${""}", overflow = TextOverflow.Ellipsis)
        Text("Purchase Details: ${""}", overflow = TextOverflow.Ellipsis)
        Text("Replacement: ${""}", overflow = TextOverflow.Ellipsis)
        Text("End Date: ${""}")
        Text("Revisit Date: ${""}")
        Text("Labour Bill No: ${""}")
        Text("Labour Bill Amount: ${""}")
        Text("Products Bill No: ${""}")
        Text("Products Bill Amount: ${""}")
        Text("Spares Bill No: ${""}")
        Text("Spares Bill Amount: ${""}")
        Text("CC Expenses Bill No: ${""}")
        Text("CC Expenses Amount: ${""}")
        Text("Others Bill No: ${""}")
        Text("Others Bill Amount: ${""}")
        Text("Defect Name: ${""}")
        Text("Repair Name: ${""}")
      }

    }
    Spacer(modifier = Modifier.height(20.dp))
    Column(modifier = Modifier
    ) {
      Row(modifier = Modifier
        .background(Color.LightGray)
        .padding(5.dp)
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text("Visit Date: ${""}", color = Color.Black)
        }
      }
      Column {
        selectedCallDetails?.let { selectedCall ->
          Row() {
            Text("Visit Status: ${""}", overflow = TextOverflow.Ellipsis)
            Text(selectedCall.VisitStatus, overflow = TextOverflow.Ellipsis)
          }
          Row() {
            Text("Visit Remarks: ${""}", overflow = TextOverflow.Ellipsis)
            Text(selectedCall.Observation, overflow = TextOverflow.Ellipsis)
          }
          Row() {
            Text("Allocated Date: ${""}", overflow = TextOverflow.Ellipsis)
            Text(convertToFormattedDate(selectedCall.AllocatedDate), overflow = TextOverflow.Ellipsis)
          }
        }
      }
    }

  }
}

@Composable
fun ExpandCollapseIcon(expanded: Boolean) {
  val icon: ImageVector = if (expanded) Icons.Filled.Forward else Icons.Filled.Forward
  Icon(
    imageVector = icon,
    contentDescription = if (expanded) "Collapse" else "Expand",
    modifier = Modifier.padding(horizontal = 8.dp)
  )
}