package com.example.parrywareapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.ArrowCircleRight
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.parrywareapp.R
import com.example.parrywareapp.models.Call
import com.example.parrywareapp.ui.viewModel.CustomViewModel
import com.example.parrywareapp.ui.theme.*


@Composable
fun RevisitCalls(customViewModel: CustomViewModel, navController: NavHostController){
    val appState by customViewModel._stateFlow.collectAsState()

    fun onArrowClicked(call: Call) {
        customViewModel.getComplaintDetails(call.ComplaintID.toLong()){
            if(it){
                navController.navigate("serviceCallForm1")
            }
        }
    }
    Column(verticalArrangement = Arrangement.Center,horizontalAlignment = Alignment.CenterHorizontally) {
        if (appState.showLoader) {
            ShowLoader()
        } else {
            if (appState.revisitCalls.isEmpty()) {
                NoData()
            } else {
                LazyColumn(modifier = Modifier.fillMaxHeight(0.89f)
                ) {
                    items(appState.revisitCalls) {
                        Column(modifier = Modifier.fillMaxWidth().padding(0.dp, 20.dp, 0.dp, 10.dp),horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth(0.9f).shadow( elevation = 10.dp,RoundedCornerShape(topStart = 16.dp,topEnd = 16.dp,bottomStart = 16.dp,bottomEnd = 16.dp)).background(Color.White),
                            ) {
                                Card(modifier = Modifier.height(IntrinsicSize.Min).fillMaxWidth(), shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 0.dp, bottomEnd = 0.dp)
                                ) {
                                    Row(modifier = Modifier.fillMaxSize().background(Color.White)
                                    ) {
                                        Box(modifier = Modifier.weight(0.5f).fillMaxHeight()
                                        ) {
                                            Column(Modifier.fillMaxWidth()) {
                                                Column(modifier = Modifier.fillMaxWidth().padding(5.dp, 0.dp, 0.dp, 0.dp)
                                                    .drawWithContent {
                                                        drawContent()
                                                        drawLine(color = Grey100, start = Offset(size.width, 0f), end = Offset(size.width,size.height), strokeWidth = 1.dp.toPx())
                                                        drawLine(color = Grey100, start = Offset(0f, size.height), end = Offset(size.width,size.height), strokeWidth = 1.dp.toPx())
                                                    }.padding(10.dp)
                                                ) {
                                                    Text(text =  stringResource(R.string.complaint_no), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                                                    Text(text = it.ComplaintNo, color = Blue500, fontSize = 15.sp)
                                                }
                                                Column(modifier = Modifier.fillMaxWidth()
                                                    .drawWithContent {
                                                        drawContent()
                                                        drawLine(color = Grey100,start = Offset(size.width, 0f), end = Offset(size.width,size.height), strokeWidth = 1.dp.toPx())
                                                        drawLine(color = Grey100, start = Offset(0f, size.height), end = Offset(size.width,size.height), strokeWidth = 1.dp.toPx())
                                                    }.padding(10.dp)
                                                ) {
                                                    Text(text = stringResource(R.string.brand_type), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                                                    Text(text = it.BrandType, color = Blue500, fontSize = 15.sp)
                                                }
                                                Column(modifier = Modifier.fillMaxWidth()
                                                    .drawWithContent {
                                                        drawContent()
                                                        drawLine(color = Grey100, start = Offset(size.width, 0f), end = Offset(size.width,size.height), strokeWidth = 1.dp.toPx())
                                                        drawLine(color = Grey100, start = Offset(0f, size.height), end = Offset(size.width,size.height), strokeWidth = 1.dp.toPx())
                                                    }.padding(10.dp)
                                                ) {
                                                    Text(text = stringResource(R.string.complaint_date), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                                                    Text(text = convertToFormattedDate(it.ComplaintDate), color = Blue500, fontSize = 15.sp)
                                                }
                                                Column(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .drawWithContent {
                                                            drawContent()
                                                            drawLine(color = Grey100, start = Offset(size.width, 0f), end = Offset(size.width,size.height), strokeWidth = 1.dp.toPx())
                                                            drawLine(color = Grey100, start = Offset(0f, size.height), end = Offset(size.width,size.height), strokeWidth = 1.dp.toPx())
                                                        }.padding(10.dp)
                                                ) {
                                                    Text(text = stringResource(R.string.nature_of_complaint), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                                                    Text(text = it.ComplaintNature, color = Blue500, fontSize = 15.sp)
                                                }
                                            }

                                        }

                                        Box(modifier = Modifier.weight(0.5f).fillMaxHeight()
                                        ) {
                                            Column(Modifier.fillMaxWidth()) {
                                                Column(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .drawWithContent {
                                                            drawContent()
                                                            drawLine(color = Grey100, start = Offset(0f, size.height), end = Offset( size.width,size.height), strokeWidth = 1.dp.toPx())
                                                        }.padding(10.dp)
                                                ) {
                                                    Text(text = stringResource(R.string.customer_name), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                                                    Text(text = it.CustomerName, color = Blue500, fontSize = 15.sp)
                                                }
                                                Column(
                                                    modifier = Modifier.fillMaxWidth()
                                                        .drawWithContent {
                                                            drawContent()
                                                            drawLine(color = Grey100, start = Offset(0f, size.height), end = Offset(size.width,size.height), strokeWidth = 1.dp.toPx())
                                                        }.padding(10.dp)
                                                ) {
                                                    Text(text = stringResource(R.string.pincode), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                                                    Text(text = it.Pincode, color = Blue500, fontSize = 15.sp)
                                                }
                                                Column(
                                                    modifier = Modifier.fillMaxWidth()
                                                        .drawWithContent {
                                                            drawContent()
                                                            drawLine(color = Grey100, start = Offset(0f, size.height), end = Offset(size.width,size.height), strokeWidth = 1.dp.toPx())
                                                        }.padding(10.dp)
                                                ) {
                                                    Text(text = stringResource(R.string.area), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                                                    Text(text = it.Area, color = Blue500, fontSize = 15.sp)
                                                }
                                                Column(
                                                    modifier = Modifier.fillMaxWidth()
                                                        .drawWithContent {
                                                            drawContent()
                                                            drawLine(color = Grey100, start = Offset(0f, size.height), end = Offset(size.width,size.height), strokeWidth = 1.dp.toPx())
                                                        }.padding(10.dp)
                                                ) {
                                                    Text(text = stringResource(R.string.total_amount), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                                                    Text(text = it.Total, color = Blue500, fontSize = 15.sp)
                                                }
                                            }
                                        }
                                    }
                                    Box(modifier = Modifier.fillMaxHeight(), contentAlignment = Alignment.CenterEnd
                                    ) {
                                        Icon(imageVector = Icons.Rounded.ArrowCircleRight, contentDescription = "arrow right", modifier = Modifier.size(40.dp).clickable { onArrowClicked(it) }, tint = Blue100)
                                    }
                                }
                                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(topStart = 0.dp, topEnd = 0.dp, bottomStart = 16.dp, bottomEnd = 16.dp)
                                ) {
                                    Row(modifier = Modifier.background(Grey100).fillMaxWidth().padding(0.dp, 10.dp), horizontalArrangement = Arrangement.SpaceAround
                                    ) {
                                        Icon(imageVector = Icons.Default.PermContactCalendar, contentDescription = "arrow right", tint = Blue700, modifier = Modifier.size(30.dp))
                                        Icon(imageVector = Icons.Default.Call, contentDescription = "arrow right", tint = Blue700, modifier = Modifier.size(30.dp))
                                        Icon(imageVector = Icons.Default.LocationOn, contentDescription = "arrow right", tint = Blue700, modifier = Modifier.size(30.dp))
                                        Icon(imageVector = Icons.Default.EventRepeat, contentDescription = "arrow right", tint = Blue700, modifier = Modifier.size(30.dp))
                                        Icon(imageVector = Icons.Default.History, contentDescription = "arrow right", tint = Blue700, modifier = Modifier.size(30.dp))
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