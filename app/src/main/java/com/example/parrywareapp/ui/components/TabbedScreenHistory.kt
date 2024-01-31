package com.example.parrywareapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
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
import com.example.parrywareapp.ui.theme.Grey100
import com.example.parrywareapp.ui.theme.Grey200
import com.example.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun TabbedScreenHistory(customViewModel: CustomViewModel,navController: NavHostController) {
    val appState by customViewModel._stateFlow.collectAsState()

    val tabbedRowItems = listOf(
        TabRowItem(
            title = "PFR",
            screen = { PfrHistoryTab(customViewModel, navController) }
        ),

        TabRowItem(
            title = "WC/CN",
            screen = { WcCnHistoryTab(customViewModel, navController) }
        ),

        TabRowItem(
            title = "CLOSED",
            screen = { ClosedHistoryTab(customViewModel, navController) }
        )
    )

    var selectedTabIndex by remember { mutableStateOf(0) }

    var tabs = tabbedRowItems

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
                                backgroundColor = Color(android.graphics.Color.rgb(186, 27, 27))
                            ) {
                                Text(
                                    text = when (index) {
                                        0 -> appState.pfrComplaint.size.toString()
                                        1 -> appState.wcCnComplaint.size.toString()
                                        2 -> appState.closedComplaint.size.toString()
                                        else -> ""
                                    },
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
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
            Spacer(modifier = Modifier.height(5.dp))
            SearchBar()
            when (selectedTabIndex) {
                0 -> PfrHistoryTab(customViewModel,navController)
                1 -> WcCnHistoryTab(customViewModel,navController)
                2 -> ClosedHistoryTab(customViewModel, navController)
            }
        }
    }
}


@Composable
fun SearchBar() {
    val text = remember { mutableStateOf("") }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .padding(5.dp),
        color = Color.White,
        elevation = 8.dp
    ) {
        TextField(
            value = text.value,
            onValueChange = { text.value = it },
            placeholder = { Text(text = stringResource(R.string.search_complaint_no),color = Grey200) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = Color.Gray
                )
            },
            colors = TextFieldDefaults.textFieldColors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                backgroundColor = Color.White,
                textColor = Color.Black
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .padding(5.dp)
        )
    }
}