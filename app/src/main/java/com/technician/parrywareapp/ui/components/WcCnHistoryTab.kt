package com.technician.parrywareapp.ui.components

import android.os.Build
import android.util.Range
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material.icons.rounded.ArrowCircleRight
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.technician.parrywareapp.R
import com.technician.parrywareapp.models.apiResponse.HistoryCall
import com.technician.parrywareapp.readFromCache
import com.technician.parrywareapp.ui.theme.*
import com.technician.parrywareapp.ui.viewModel.CustomViewModel
import com.maxkeppeker.sheets.core.models.base.rememberSheetState
import com.maxkeppeler.sheets.calendar.CalendarDialog
import com.maxkeppeler.sheets.calendar.models.CalendarConfig
import com.maxkeppeler.sheets.calendar.models.CalendarSelection
import com.maxkeppeler.sheets.calendar.models.CalendarStyle
import com.maxkeppeler.sheets.calendar.models.CalendarTimeline
import java.time.LocalDate
import java.time.temporal.ChronoUnit

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WcCnHistoryTab(
  customViewModel: CustomViewModel,
  navController: NavHostController,
  selectedRange: MutableState<Range<LocalDate>?>
){
  val appState by customViewModel._stateFlow.collectAsState()
  val context = LocalContext.current
  val language = readFromCache(context, "lang.txt")

  fun onArrowClicked(call: HistoryCall) {
    customViewModel.getClosedCallDetails(call.ComplaintID.toLong(),language){
      if(it){ navController.navigate("serviceDetails") } }
  }
  //CALENDAR DIALOG
  val calendarState = rememberSheetState()
  CalendarDialog(
    state = calendarState,
    config = CalendarConfig(
      yearSelection = true,
      monthSelection = true,
      style = CalendarStyle.MONTH,
      disabledTimeline = CalendarTimeline.FUTURE
    ),
    selection = CalendarSelection.Period(selectedRange = selectedRange.value) { startDate, endDate ->
      val differenceInDays = ChronoUnit.DAYS.between(startDate, endDate)
      val endDateAdjusted = if(differenceInDays > 30){
        startDate.plusDays(30)}
      else{endDate} // Adjust end date to be 30 days after start date
      val today = LocalDate.now()
      val adjustedEndDate = if (endDateAdjusted > today) today else endDateAdjusted
      selectedRange.value = Range(startDate, adjustedEndDate)
    }
  )

  Column(verticalArrangement = Arrangement.Center,horizontalAlignment = Alignment.CenterHorizontally) {
    Spacer(modifier = Modifier.height(10.dp))
    Row(modifier = Modifier.fillMaxWidth(0.9f), horizontalArrangement = Arrangement.End
    ) {
      OutlinedButton(onClick = { calendarState.show()}, shape = RoundedCornerShape(20.dp), colors = ButtonDefaults.buttonColors(backgroundColor = Color.White), border = BorderStroke(1.dp,
        Grey200)
      ) {
        Row(verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(imageVector = Icons.Default.DateRange, contentDescription = "calender", tint = Blue700)
          Spacer(modifier = Modifier.width(10.dp))
          Text(text = if(selectedRange.value == null){
            stringResource(id = R.string.select_date_range).toUpperCase()}else{"${calendarDateFormatter(selectedRange.value!!.lower.toString())} - ${calendarDateFormatter(selectedRange.value!!.upper.toString())}"}, color = Blue700)
          if(selectedRange.value !== null){
            Spacer(modifier = Modifier.width(10.dp))
            Icon(imageVector = Icons.Outlined.Cancel, contentDescription = "Cancel",tint = Blue900, modifier = Modifier.clickable { selectedRange.value = null })
          }
        }
      }
    }
    if (appState.showLoader) { ShowLoader()
    } else { if (appState.wcCnComplaint.isEmpty()) { NoData()
    } else {
      LazyColumn(modifier = Modifier.fillMaxHeight(0.89f)
      ) {
        items(appState.wcCnComplaint) {
          Column(modifier = Modifier
            .fillMaxWidth()
            .padding(0.dp, 20.dp, 0.dp, 10.dp),horizontalAlignment = Alignment.CenterHorizontally
          ) {
            Column(modifier = Modifier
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
              Card(modifier = Modifier
                .height(IntrinsicSize.Min)
                .fillMaxWidth(), shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 0.dp, bottomEnd = 0.dp)
              ) {
                Row(modifier = Modifier
                  .fillMaxSize()
                  .background(Color.White)
                ) {
                  Box(modifier = Modifier
                    .weight(0.5f)
                    .fillMaxHeight()
                  ) {
                    Column(Modifier.fillMaxWidth()) {
                      Column(modifier = Modifier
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
                        Text(text =  stringResource(R.string.complaint_no), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                        Text(text = it.ComplaintNo, color = Blue500, fontSize = 15.sp)
                      }
                      Column(modifier = Modifier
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
                        Text(text = stringResource(R.string.phone_number), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                        Text(text = it.TelephoneNo, color = Blue500, fontSize = 15.sp)
                      }
                      Column(modifier = Modifier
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
                        Text(text = stringResource(R.string.ccc_name), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                        Text(text = it.MemberName, color = Blue500, fontSize = 15.sp)
                      }
                      Column(modifier = Modifier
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
                        Text(text = stringResource(R.string.complaint_date), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                        Text(text = convertToFormattedDate(it.ComplaintDate), color = Blue500, fontSize = 15.sp)
                      }
                    }
                  }
                  Box(modifier = Modifier
                    .weight(0.5f)
                    .fillMaxHeight()
                  ) {
                    Column(Modifier.fillMaxWidth()) {
                      Column(modifier = Modifier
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
                        Text(text = stringResource(R.string.customer_name), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                        Text(text = it.CustomerName, color = Blue500, fontSize = 15.sp)
                      }
                      Column(modifier = Modifier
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
                        Text(text = stringResource(R.string.area), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                        Text(text = it.Area, color = Blue500, fontSize = 15.sp)
                      }
                      Column(modifier = Modifier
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
                        Text(text = stringResource(R.string.status), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                        Text(text = it.Status, color = Blue500, fontSize = 15.sp)
                      }
                      Column(modifier = Modifier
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
                        Text(text = stringResource(R.string.completed_date), color = Grey700, modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 5.dp), fontSize = 15.sp)
                        Text(text = convertToFormattedDate(it.CompletedDate), color = Blue500, fontSize = 15.sp)
                      }
                    }
                  }
                }
                Box(modifier = Modifier.fillMaxHeight(), contentAlignment = Alignment.CenterEnd
                ) {
                  Icon(imageVector = Icons.Rounded.ArrowCircleRight, contentDescription = "arrow right", modifier = Modifier
                    .size(40.dp)
                    .clickable { onArrowClicked(it) }, tint = Blue100) }
              }
            }
          }
        }
      }
    }
    }
  }
}


