package com.example.parrywareapp.ui.screens

import android.graphics.Color.rgb
import android.media.Image
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ContentAlpha
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.parrywareapp.ui.viewModel.CustomViewModel


@Composable
fun Login(customViewModel: CustomViewModel, navController: NavHostController) {
    val appState by customViewModel._stateFlow.collectAsState()
    val (inputMobileNumber,setInputMobileNumber) = remember { mutableStateOf("") }
   androidx.compose.foundation.Image(painter = painterResource(id = com.example.parrywareapp.R.drawable.login_bg),
       contentDescription = null,
       modifier = Modifier.fillMaxSize(),
       contentScale = ContentScale.Crop
   )
    Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
//                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(
                    modifier = Modifier.padding(0.dp,40.dp,0.dp,0.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "PARRYWARE", color = Color.White,fontSize = 18.sp,fontFamily = FontFamily.SansSerif)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(text = "FIELD", color = Color.White, fontSize = 20.sp,fontFamily = FontFamily.Monospace)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "SERVICE TECHNICIAN", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                }
                Column(
                    modifier = Modifier.padding(0.dp,40.dp,0.dp,0.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    TextField(
                        value = inputMobileNumber,
                        onValueChange ={setInputMobileNumber(it)},
                        modifier = Modifier
                            .fillMaxWidth(0.9f)
                            .clip(RoundedCornerShape(50.dp))
                            .background(Color(rgb(14, 75, 127)))
                            .border(5.dp, Color(rgb(132, 172, 199)), RoundedCornerShape(50.dp)),
                        leadingIcon = {
                                    Text(
                                        text = "Mobile No",
                                        modifier = Modifier
                                            .padding(30.dp,0.dp)
                                    )
                                      },
                    )
                }

            }
        }
}


