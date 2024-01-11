package com.example.parrywareapp.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.material3.Divider
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.parrywareapp.R
import com.example.parrywareapp.ui.theme.Blue100
import com.example.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun Otp(customViewModel: CustomViewModel, navController: NavHostController) {
    val appState by customViewModel._stateFlow.collectAsState()
    val (inputMobileNumber, setInputMobileNumber) = remember { mutableStateOf("") }
    Image(
        painter = painterResource(id = R.drawable.login_bg),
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
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.padding(0.dp, 50.dp, 0.dp, 0.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "PARRYWARE",
                    color = Color.White,
                    fontSize = 16.sp,
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "FIELD",
                    color = Color.White,
                    fontSize = 20.sp,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "SERVICE TECHNICIAN",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
            Column(
                modifier = Modifier.padding(0.dp, 50.dp, 0.dp, 0.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TextField(
                    value = inputMobileNumber,
                    onValueChange = { setInputMobileNumber(it) },
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .clip(RoundedCornerShape(25.dp))
                        .background(Color(android.graphics.Color.rgb(14, 75, 127)))
                        .border(3.dp, Color(android.graphics.Color.rgb(132, 172, 199)), RoundedCornerShape(25.dp)),
                    keyboardOptions = KeyboardOptions.Default.copy(
                        keyboardType = KeyboardType.Number
                    ),
                    textStyle = TextStyle(color = Color.White, fontSize = 20.sp),
                    leadingIcon = {
                        Row(
                            modifier = Modifier,
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                color = Color.White, fontSize = 20.sp, text = "Enter Code",
                                modifier = Modifier.padding(30.dp, 0.dp),
                            )
                            Divider(
                                modifier = Modifier
                                    .padding(0.dp, 0.dp, 10.dp, 0.dp)
                                    .width(1.dp)
                                    .height(40.dp)
                                    .background(Color.White)
                            )
                        }
                    },
                )
                Button(
                    modifier = Modifier
                        .padding(0.dp, 30.dp, 0.dp, 0.dp)
                        .width(140.dp)
                        .height(50.dp)
                        .clip(RoundedCornerShape(50.dp))
                        .background(color = Blue100),
                    colors = ButtonDefaults.buttonColors(backgroundColor = Blue100),
                    onClick = { navController.navigate("dashboard") },
                ) {
                    Text(text = "CONFIRM", color = Color.White, fontSize = 16.sp)
                }
                OutlinedButton(
                    modifier = Modifier
                        .padding(0.dp, 20.dp, 0.dp, 0.dp)
                        .width(140.dp)
                        .height(50.dp)
                        .clip(RoundedCornerShape(50.dp))
                        .border(1.dp, Color.White,RoundedCornerShape(50.dp))
                        .background(color = Color.Transparent),
                    colors = ButtonDefaults.buttonColors(backgroundColor = Color.Transparent),

                    onClick = { navController.navigate("login") },
                ) {
                    Text(text = "RESEND CODE", color = Color.White, fontSize = 16.sp,modifier = Modifier.align(CenterVertically))
                }

            }

            Column(
                modifier = Modifier.padding(0.dp, 50.dp, 0.dp, 0.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = null,
                    modifier = Modifier.width(200.dp),
                    contentScale = ContentScale.Crop
                )
            }

        }

    }
}
