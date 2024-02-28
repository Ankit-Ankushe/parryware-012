package com.example.parrywareapp.ui.screens

import TabViewModel
import android.os.Build
import android.util.Log
import android.util.Range
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.parrywareapp.ui.viewModel.CustomViewModel
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.parrywareapp.ui.components.TabbedScreenHistory
import com.example.parrywareapp.ui.components.calendarDateToApiDateFormat
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun History(customViewModel: CustomViewModel, navController: NavHostController) {
    val appState by customViewModel._stateFlow.collectAsState()
    val tabViewModel = viewModel<TabViewModel>()
    var selectedRange = remember {
        mutableStateOf<Range<LocalDate>?>(null) // Initialize with null
    }
    LaunchedEffect(Unit){
        customViewModel.getPlumberId(appState.mobileNo) { plumberId ->
            if (plumberId != 0) {
                if(selectedRange.value == null){
                    customViewModel.getHistoryCalls(plumberId,null,null)
                }else{
                    customViewModel.getHistoryCalls(plumberId,calendarDateToApiDateFormat(selectedRange.value!!.lower.toString()),
                        calendarDateToApiDateFormat(selectedRange.value!!.upper.toString())
                    )
                }
            }
        }
    }
    LaunchedEffect(selectedRange.value){
        Log.d("inside api call","inside")
        if(selectedRange.value == null){
            customViewModel.getHistoryCalls(appState.profileDetails.PlumberID.toInt(),null,null)
        }else{
            customViewModel.getHistoryCalls(appState.profileDetails.PlumberID.toInt(),calendarDateToApiDateFormat(selectedRange.value!!.lower.toString()),
                calendarDateToApiDateFormat(selectedRange.value!!.upper.toString())
            )
        }
    }

    Column(modifier = Modifier.background(Color.White)) {
        Log.d("history", "History: ${appState.pfrComplaint.size} ")
        TabbedScreenHistory(customViewModel, navController,tabViewModel,selectedRange)
    }
}