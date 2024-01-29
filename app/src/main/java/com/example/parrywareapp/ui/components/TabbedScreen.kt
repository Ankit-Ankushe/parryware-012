package com.example.parrywareapp.ui.components

import android.graphics.Color.rgb
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.parrywareapp.R
import com.example.parrywareapp.ui.viewModel.CustomViewModel


@Composable
fun TabbedScreen(customViewModel: CustomViewModel, navController: NavHostController) {
    val appState by customViewModel._stateFlow.collectAsState()
    val tabRowItems = listOf(
        TabRowItem(
            title = (if (stringResource(R.string.allocated_calls ) == "Allocated Calls" ) "ALLOCATED CALLS" else stringResource(R.string.allocated_calls )),
            screen = { AllocatedCalls(customViewModel, navController) }
        ) ,
        TabRowItem(
            title = (if (stringResource(R.string.revisit_calls ) == "Revisit Calls" ) "REVISIT CALLS" else stringResource(R.string.revisit_calls )),
            screen = { RevisitCalls(customViewModel,navController) }
        )
    )
    var selectedTabIndex by remember { mutableStateOf(0) }

    val tabs = tabRowItems

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.header_tab_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth()
                .height(70.dp),
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            // Tabs
            TabRow(selectedTabIndex = selectedTabIndex,
                contentColor = Color.White,
                backgroundColor = Color.Transparent,
                indicator = { tabPositions ->
                    TabRowDefaults.Indicator(
                        Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex])
                    )
                }) {
                tabs.forEachIndexed { index, (title, icon) ->
                    Tab(text = {
                        Row(
                            modifier = Modifier,
                        ) {
                            Text(
                                title,
                                color = if (selectedTabIndex == index) Color.Black else Color.White
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Badge(
//                                modifier = Modifier.width(20.dp),
                                backgroundColor = Color(rgb(186,27,27))
                            ) {
                                Text(text = if (index == 0) appState.allocatedCalls.size.toString() else appState.revisitCalls.size.toString(), fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            }
                        }
                    }, selected = selectedTabIndex == index, onClick = {
                        selectedTabIndex = index
                    }, modifier = Modifier
                        .padding(0.dp, 22.dp, 0.dp, 0.dp)
                        .background(
                            if (selectedTabIndex == index) Color.White else Color.Transparent,
                            RoundedCornerShape(20.dp, 20.dp, 0.dp, 0.dp)
                        )
                    )
                }

            }

            // Content based on selected tab
            when (selectedTabIndex) {
                0 -> AllocatedCalls(customViewModel,navController)
                1 -> RevisitCalls(customViewModel,navController)
            }
        }
    }
}