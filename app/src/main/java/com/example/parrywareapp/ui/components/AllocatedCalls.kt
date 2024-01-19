package com.example.parrywareapp.ui.components

import android.graphics.Color.rgb
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement.Absolute.Center
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.ArrowCircleRight
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.parrywareapp.ui.theme.*
import com.example.parrywareapp.ui.viewModel.CustomViewModel
import androidx.compose.foundation.lazy.items
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.graphics.Color
import androidx.loader.content.Loader

@Composable
fun AllocatedCalls(customViewModel: CustomViewModel, navController: NavHostController) {
    val appState by customViewModel._stateFlow.collectAsState()
    var showLoader by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if(appState.showLoader){
            ShowLoader()
        }else{
            if(appState.allocatedCalls.isEmpty()){
                NoData()
            }
            else{
                LazyColumn(modifier = Modifier
                    .fillMaxHeight(0.89f)
                ){
                    items(appState.allocatedCalls){
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(0.dp, 20.dp, 0.dp, 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth(0.9f)
                                    .shadow(
                                        elevation = 10.dp,
                                        RoundedCornerShape(
                                            topStart = 16.dp,
                                            topEnd = 16.dp,
                                            bottomStart = 16.dp,
                                            bottomEnd = 16.dp
                                        )
                                    )
                                    .background(Color.White),
                            ) {
                                Card(
                                    modifier = Modifier
                                        .height(IntrinsicSize.Min)
                                        .fillMaxWidth(),
                                    shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 0.dp, bottomEnd = 0.dp)

                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .background(Color.White)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .weight(0.5f)
                                                .fillMaxHeight()
                                        ) {
                                            Column(Modifier.fillMaxWidth()) {
                                                Column(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(5.dp, 0.dp, 0.dp, 0.dp)
                                                        .drawWithContent {
                                                            drawContent()
                                                            drawLine(
                                                                color = Grey100,
                                                                start = Offset(size.width, 0f),
                                                                end = Offset(size.width, size.height),
                                                                strokeWidth = 1.dp.toPx()
                                                            )
                                                            drawLine(
                                                                color = Grey100,
                                                                start = Offset(0f, size.height),
                                                                end = Offset(size.width, size.height),
                                                                strokeWidth = 1.dp.toPx()
                                                            )
                                                        }
                                                        .padding(10.dp)
                                                ) {
                                                    Text(
                                                        text = "Complaint No",
                                                        color = Grey700,
                                                        modifier = Modifier
                                                            .padding(0.dp,0.dp,0.dp,5.dp),
                                                        fontSize = 15.sp

                                                    )
                                                    Text(
                                                        text = it.ComplaintNo,
                                                        color = Blue500,
                                                        fontSize = 15.sp

                                                    )
                                                }
                                                Column(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .drawWithContent {
                                                            drawContent()
                                                            drawLine(
                                                                color = Grey100,
                                                                start = Offset(size.width, 0f),
                                                                end = Offset(size.width, size.height),
                                                                strokeWidth = 1.dp.toPx()
                                                            )
                                                            drawLine(
                                                                color = Grey100,
                                                                start = Offset(0f, size.height),
                                                                end = Offset(size.width, size.height),
                                                                strokeWidth = 1.dp.toPx()
                                                            )
                                                        }
                                                        .padding(10.dp)
                                                ) {
                                                    Text(
                                                        text = "Brand Type",
                                                        color = Grey700,
                                                        modifier = Modifier
                                                            .padding(0.dp,0.dp,0.dp,5.dp),
                                                        fontSize = 15.sp

                                                    )
                                                    Text(
                                                        text = it.BrandType,
                                                        color = Blue500,
                                                        fontSize = 15.sp

                                                    )
                                                }
                                                Column(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .drawWithContent {
                                                            drawContent()
                                                            drawLine(
                                                                color = Grey100,
                                                                start = Offset(size.width, 0f),
                                                                end = Offset(size.width, size.height),
                                                                strokeWidth = 1.dp.toPx()
                                                            )
                                                            drawLine(
                                                                color = Grey100,
                                                                start = Offset(0f, size.height),
                                                                end = Offset(size.width, size.height),
                                                                strokeWidth = 1.dp.toPx()
                                                            )
                                                        }
                                                        .padding(10.dp)
                                                ) {
                                                    Text(
                                                        text = "Complaint Date",
                                                        color = Grey700,
                                                        modifier = Modifier
                                                            .padding(0.dp,0.dp,0.dp,5.dp),
                                                        fontSize = 15.sp

                                                    )
                                                    Text(
                                                        text = convertToFormattedDate(it.ComplaintDate),
                                                        color = Blue500,
                                                        fontSize = 15.sp

                                                    )
                                                }
                                                Column(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .drawWithContent {
                                                            drawContent()
                                                            drawLine(
                                                                color = Grey100,
                                                                start = Offset(size.width, 0f),
                                                                end = Offset(size.width, size.height),
                                                                strokeWidth = 1.dp.toPx()
                                                            )
                                                            drawLine(
                                                                color = Grey100,
                                                                start = Offset(0f, size.height),
                                                                end = Offset(size.width, size.height),
                                                                strokeWidth = 1.dp.toPx()
                                                            )
                                                        }
                                                        .padding(10.dp)
                                                ) {
                                                    Text(
                                                        text = "Nature of Complaint",
                                                        color = Grey700,
                                                        modifier = Modifier
                                                            .padding(0.dp,0.dp,0.dp,5.dp),
                                                        fontSize = 15.sp
                                                    )
                                                    Text(
                                                        text = it.ComplaintNature,
                                                        color = Blue500,
                                                        fontSize = 15.sp

                                                    )
                                                }
                                            }

                                        }

                                        Box(
                                            modifier = Modifier
                                                .weight(0.5f)
                                                .fillMaxHeight()
                                        ) {
                                            Column(Modifier.fillMaxWidth()) {
                                                Column(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .drawWithContent {
                                                            drawContent()
                                                            drawLine(
                                                                color = Grey100,
                                                                start = Offset(0f, size.height),
                                                                end = Offset(size.width, size.height),
                                                                strokeWidth = 1.dp.toPx()
                                                            )
                                                        }
                                                        .padding(10.dp)
                                                ) {
                                                    Text(
                                                        text = "Customer Name",
                                                        color = Grey700,
                                                        modifier = Modifier
                                                            .padding(0.dp,0.dp,0.dp,5.dp),
                                                        fontSize = 15.sp

                                                    )
                                                    Text(
                                                        text = it.CustomerName,
                                                        color = Blue500,
                                                        fontSize = 15.sp

                                                    )
                                                }
                                                Column(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .drawWithContent {
                                                            drawContent()
                                                            drawLine(
                                                                color = Grey100,
                                                                start = Offset(0f, size.height),
                                                                end = Offset(size.width, size.height),
                                                                strokeWidth = 1.dp.toPx()
                                                            )
                                                        }
                                                        .padding(10.dp)
                                                ) {
                                                    Text(
                                                        text = "Pincode",
                                                        color = Grey700,
                                                        modifier = Modifier
                                                            .padding(0.dp,0.dp,0.dp,5.dp),
                                                        fontSize = 15.sp

                                                    )
                                                    Text(
                                                        text = it.Pincode,
                                                        color = Blue500,
                                                        fontSize = 15.sp

                                                    )
                                                }
                                                Column(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .drawWithContent {
                                                            drawContent()
                                                            drawLine(
                                                                color = Grey100,
                                                                start = Offset(0f, size.height),
                                                                end = Offset(size.width, size.height),
                                                                strokeWidth = 1.dp.toPx()
                                                            )
                                                        }
                                                        .padding(10.dp)
                                                ) {
                                                    Text(
                                                        text = "Area",
                                                        color = Grey700,
                                                        modifier = Modifier
                                                            .padding(0.dp,0.dp,0.dp,5.dp),
                                                        fontSize = 15.sp

                                                    )
                                                    Text(
                                                        text = it.Area,
                                                        color = Blue500,
                                                        fontSize = 15.sp

                                                    )
                                                }
                                                Column(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .drawWithContent {
                                                            drawContent()
                                                            drawLine(
                                                                color = Grey100,
                                                                start = Offset(0f, size.height),
                                                                end = Offset(size.width, size.height),
                                                                strokeWidth = 1.dp.toPx()
                                                            )
                                                        }
                                                        .padding(10.dp)
                                                ) {
                                                    Text(
                                                        text = "Total Amount",
                                                        color = Grey700,
                                                        modifier = Modifier
                                                            .padding(0.dp,0.dp,0.dp,5.dp),
                                                        fontSize = 15.sp

                                                    )
                                                    Text(
                                                        text = it.Total,
                                                        color = Blue500,
                                                        fontSize = 15.sp

                                                    )
                                                }
                                            }
                                        }

                                    }
                                    Box(
                                        modifier = Modifier
                                            .fillMaxHeight(),
                                        contentAlignment = Alignment.CenterEnd
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.ArrowCircleRight,
                                            contentDescription = "arrow right",
                                            modifier = Modifier.size(40.dp),
                                            tint = Blue100

                                        )
                                    }

                                }
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth(),
                                    shape = RoundedCornerShape(topStart = 0.dp, topEnd = 0.dp, bottomStart = 16.dp, bottomEnd = 16.dp)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .background(Grey100)
                                            .fillMaxWidth()
                                            .padding(0.dp, 10.dp),
                                        horizontalArrangement = Arrangement.SpaceAround
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.PermContactCalendar,
                                            contentDescription = "arrow right",
                                            tint = Blue700,
                                            modifier = Modifier
                                                .size(30.dp)
                                        )
                                        Icon(
                                            imageVector = Icons.Default.Call,
                                            contentDescription = "arrow right",
                                            tint = Blue700,
                                            modifier = Modifier
                                                .size(30.dp)
                                        )
                                        Icon(
                                            imageVector = Icons.Default.LocationOn,
                                            contentDescription = "arrow right",
                                            tint = Blue700,
                                            modifier = Modifier
                                                .size(30.dp)
                                        )
                                        Icon(
                                            imageVector = Icons.Default.EventRepeat,
                                            contentDescription = "arrow right",
                                            tint = Blue700,
                                            modifier = Modifier
                                                .size(30.dp)
                                        )
                                        Icon(
                                            imageVector = Icons.Default.History,
                                            contentDescription = "arrow right",
                                            tint = Blue700,
                                            modifier = Modifier
                                                .size(30.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

    }
}

