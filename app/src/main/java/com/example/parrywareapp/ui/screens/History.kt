package com.example.parrywareapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.parrywareapp.ui.viewModel.CustomViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

data class Complaint(
    val complaintNo: String,
    val customerName: String,
    val phoneNumber: String,
    val area: String,
    val cccName: String,
    val status: String,
    val complaintDate: String,
    val completedDate: String?
)

@Composable
fun History(customViewModel: CustomViewModel, navController: NavHostController) {

    val complaints = listOf(
        Complaint("C001", "John Doe", "123-456-7890", "Area A", "Alice", "Open", "2024-01-16", null),
        Complaint("C002", "Jane Smith", "987-654-3210", "Area B", "Bob", "Closed", "2024-01-17", "2024-01-20"),
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        SearchBar()
    }
}

@Composable
fun SearchBar() {
    val text = remember { mutableStateOf("") }

    Surface(
        modifier = Modifier.fillMaxWidth(),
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
                .padding(5.dp)
        )
    }

}
