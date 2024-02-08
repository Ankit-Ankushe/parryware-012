package com.example.parrywareapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.parrywareapp.R
import com.example.parrywareapp.ui.theme.Grey200
import com.example.parrywareapp.ui.theme.Purple700
import com.example.parrywareapp.ui.theme.Teal200
import com.example.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun Try(customViewModel: CustomViewModel, navController: NavHostController) {
    val appState by customViewModel._stateFlow.collectAsState()
    LaunchedEffect(Unit){
        customViewModel.getProductCategories()
    }
    LazyColumn(modifier = Modifier.fillMaxHeight(0.92f)) {
        items(appState.productCategories) { productCategory ->
            ElevatedCard(modifier = Modifier.fillMaxWidth().padding(16.dp, 8.dp).background(color = Color(250, 242, 241), RoundedCornerShape(20.dp)), shape = RoundedCornerShape(20.dp), elevation = CardDefaults.elevatedCardElevation(5.dp)) {
                Column(Modifier.background(Color.White)) {
                    Column(modifier = Modifier.fillMaxSize().background(Teal200).padding(8.dp)) {
                        androidx.compose.material3.Icon(
                            painter = painterResource(id = R.drawable.myprofile),
                            contentDescription = "Icon",
                            modifier = Modifier
                                .size(50.dp)
//                                .background(Color.White,CircleShape)
                                .padding(5.dp),
                        )
                        Row(modifier = Modifier.padding(3.dp).fillMaxWidth(0.8f)) {
                            Spacer(modifier = Modifier.width(20.dp))
                            Text(modifier = Modifier.fillMaxWidth(), text = productCategory.ProductCategoryName, fontSize = 24.sp, color = Purple700, fontWeight = FontWeight.Bold)
                        }
                    }

                    Divider(modifier = Modifier.fillMaxWidth(0.9f).align(Alignment.CenterHorizontally), color = Color.Black, thickness = 1.dp)
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(text = productCategory.ProductCategoryName, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Teal200)
                    }
                }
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