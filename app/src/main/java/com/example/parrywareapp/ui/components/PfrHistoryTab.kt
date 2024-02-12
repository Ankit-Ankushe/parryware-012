package com.example.parrywareapp.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowCircleRight
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.parrywareapp.ui.theme.Blue100
import com.example.parrywareapp.ui.viewModel.CustomViewModel
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.ui.res.stringResource
import com.example.parrywareapp.R
import com.example.parrywareapp.models.apiResponse.HistoryCall


@Composable
fun PfrHistoryTab(customViewModel: CustomViewModel,navController: NavHostController) {
    val appState by customViewModel._stateFlow.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxHeight(0.89f)
            .fillMaxWidth()
            .padding(5.dp, 0.dp, 5.dp, 5.dp)
    ) {
            Spacer(modifier = Modifier.height(5.dp))
            LazyColumn(){
                items(
                    appState.pfrComplaint
                ){
                    ComplaintCard(complaint = it, navController = navController,customViewModel)
                }
            }
        }
}


@Composable
private fun ComplaintCard(complaint: HistoryCall, navController: NavHostController,customViewModel: CustomViewModel) {
    var buttonClicked = remember { mutableStateOf(false) }
    fun onArrowClicked(call: HistoryCall) {
        customViewModel.getClosedCallDetails(call.ComplaintID.toLong()){
            if(it){ navController.navigate("serviceDetails") } }
    }
    ElevatedCard(
        elevation = CardDefaults.elevatedCardElevation(7.dp),
        colors = CardDefaults.cardColors(Color.White),
        shape = RoundedCornerShape(5.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
            .padding(12.dp)
    ) {
        Box() {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                CardContent(stringResource(R.string.complaint_no),complaint.ComplaintNo,stringResource(R.string.customer_name),complaint.CustomerName)
                CardContent(stringResource(R.string.phone_number),complaint.TelephoneNo,stringResource(R.string.area),complaint.Area)
                CardContent(stringResource(R.string.ccc_name),complaint.MemberName,stringResource(R.string.status),complaint.Status)
                CardContent(stringResource(R.string.complaint_date),complaint.ComplaintDate,stringResource(R.string.completed_date),complaint.CompletedDate)
            }
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(),
                contentAlignment = Alignment.CenterEnd
            ) {
                Icon(
                    imageVector = Icons.Rounded.ArrowCircleRight,
                    contentDescription = "arrow right",
                    modifier = Modifier
                        .size(40.dp)
                        .clickable {
                            onArrowClicked(complaint)
                        },
                    tint = Blue100,

                )
            }
        }
    }

}

@Composable
private fun CardContent(label1:String,value1: String,label2:String,value2:String){
    Row(
        horizontalArrangement= Arrangement.spacedBy(0.dp),
//        verticalAlignment = Alignment.Top,
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(0.5f)
                .drawWithContent {
                    drawContent()
                    drawLine(
                        color = Color.Black,
                        start = Offset(size.width, 0f),
                        end = Offset(size.width, size.height),
                        strokeWidth = 0.1.dp.toPx()
                    )
                    drawLine(
                        color = Color.Black,
                        start = Offset(0f, size.height),
                        end = Offset(size.width, size.height),
                        strokeWidth = 0.1.dp.toPx()
                    )
                }
                .padding(12.dp)
        ) {
            Text(
                text = label1,
                fontSize = 12.sp,
                color = Color.Gray
            )
            TextWithHashColor(hexColor = "#6790B2", text = value1)
        }
        Column(
            modifier = Modifier
                .fillMaxWidth(0.99f)
                .drawWithContent {
                    drawContent()
                    drawLine(
                        color = Color.Black,
                        start = Offset(0f, size.height),
                        end = Offset(size.width, size.height),
                        strokeWidth = 0.1.dp.toPx()
                    )
                }
                .padding(12.dp)
        ) {
            Text(
                text = label2,
                fontSize = 12.sp,
                color = Color.Gray
            )
            TextWithHashColor(hexColor = "#6790B2", text = value2)
        }
    }
}

@Composable
fun TextWithHashColor(hexColor: String, text: String) {
    val color = Color(android.graphics.Color.parseColor(hexColor))

    Text(
        text = text,
        color = color,
        fontSize = 15.sp,
    )
}