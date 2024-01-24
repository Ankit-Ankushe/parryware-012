package com.example.parrywareapp.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.parrywareapp.ui.viewModel.CustomViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.parrywareapp.R
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.rounded.ArrowCircleRight
import com.example.parrywareapp.ui.components.TabbedScreen
import com.example.parrywareapp.ui.components.TabbedScreenHistory
import com.example.parrywareapp.ui.theme.Blue100

data class Complaint(
    val id:Int,
    val complaintNo: String,
    val customerName: String,
    val phoneNumber: String,
    val area: String,
    val cccName: String,
    val status: String,
    val complaintDate: String,
    val completedDate: String
)

@Composable
fun History(customViewModel: CustomViewModel, navController: NavHostController) {

    val complaints = listOf(
        Complaint(1,"C001", "John Doe", "123-456-7890", "Area A", "Alice", "Open - Through App", "14/01/2024", "15/01/2024"),
        Complaint(2,"C002", "Jane Smith", "987-654-3210", "Area B", "Bob", "Closed - Through App", "18/01/2024", "19/01/2024"),
        Complaint(3,"C002", "Jane Smith", "987-654-3210", "Area B", "Bob", "Closed - Through App", "18/01/2024", "19/01/2024"),
        Complaint(4,"C002", "Jane Smith", "987-654-3210", "Area B", "Bob", "Closed - Through App", "18/01/2024", "19/01/2024"),
        Complaint(5,"C002", "Jane Smith", "987-654-3210", "Area B", "Bob", "Closed - Through App", "18/01/2024", "19/01/2024"),
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TabbedScreenHistory(customViewModel, navController)
        }
    }




//    Column(
//        modifier = Modifier.fillMaxHeight(0.89f)
//    ) {
//        Box(
//            modifier = Modifier
//                .fillMaxWidth()
//        ) {
//            Image(
//                painter = painterResource(id = R.drawable.header_bg),
//                contentDescription = null,
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(35.dp),
//                contentScale = ContentScale.Crop
//            )
//            Text(
//                text = "Number of Calls: 128",
//                color = Color.White,
//                textAlign = TextAlign.Center,
//                style = TextStyle(
//                    fontWeight = FontWeight.Bold,
//                    fontSize = 17.sp
//                ),
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(0.dp, 5.dp, 0.dp, 5.dp)
//            )
//        }
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(8.dp)
//        ) {
//            Spacer(modifier = Modifier.height(8.dp))
//            SearchBar()
//            Spacer(modifier = Modifier.height(8.dp))
//            LazyColumn(
//
//            ){
//                items(
//                    complaints
//                ){
//                    ComplaintCard(it,navController)
//                }
//            }
//        }
//    }
}

@Composable
fun SearchBar() {
    val text = remember { mutableStateOf("") }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp),
        color = MaterialTheme.colors.background,
        elevation = 8.dp
    ) {
        TextField(
            value = text.value,
            onValueChange = { text.value = it },
            placeholder = { Text(text = "Search Complaint No")},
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

@Composable
private fun ComplaintCard(complaint: Complaint, navController: NavHostController) {
    var buttonClicked = remember { mutableStateOf(false) }

    ElevatedCard(
        elevation = CardDefaults.elevatedCardElevation(7.dp),
        colors = CardDefaults.cardColors(Color.White),
        shape = RoundedCornerShape(5.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(266.dp)
            .padding(12.dp)
            .clickable {
                navController.navigate("serviceDetails/${complaint.id}")
            }
    ) {
        Box() {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                CardContent("Complaint No",complaint.complaintNo,"Customer Name",complaint.customerName)
                CardContent("Phone No",complaint.phoneNumber,"Area",complaint.area)
                CardContent("CCC Name (Assignee)",complaint.cccName,"Status",complaint.status)
                CardContent("Complaint Date",complaint.complaintDate,"Completed Date",complaint.completedDate)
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
                    modifier = Modifier.size(40.dp),
                    tint = Blue100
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
        fontSize = 15.sp
    )
}
