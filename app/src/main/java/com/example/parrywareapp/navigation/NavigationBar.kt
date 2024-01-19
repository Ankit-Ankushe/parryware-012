package com.example.parrywareapp.navigation

import android.graphics.Color.rgb
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.parrywareapp.R
import com.example.parrywareapp.ui.theme.Blue100
import com.example.parrywareapp.ui.theme.Grey900

@Composable
fun AppBar(
    navController: NavHostController,
    navigationIcon: String,
    onNavigationIconClick: () -> Unit,
    appTitle: String,
) {
    if (appTitle == "Login") {
        return
    }
    if(appTitle == ""){
        return
    }
    TopAppBar(
        backgroundColor = Color(rgb(66, 66, 66)),
        contentColor = Color.White,
        navigationIcon = {
            if (navigationIcon == "BackArrow") {
                IconButton(onClick = { navController.navigateUp() }) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "BackArrow"
                    )
                }
            } else {
                IconButton(onClick = onNavigationIconClick) {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "Toggle Drawer"
                    )
                }
            }
        },
        title = {
            Text(text = appTitle)
        },
    )
}

@Composable
fun DrawerHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Grey900),
    ) {
        Row(
            modifier = Modifier
                .padding(2.dp)
        ) {
            Row(
                modifier = Modifier
                    .padding(10.dp)
            ) {
                androidx.compose.material3.Icon(
                    painter = painterResource(id = R.drawable.myprofile),
                    contentDescription = "Icon",
                    modifier = Modifier
                        .size(50.dp)
                        .background(Color.White, CircleShape)
                        .padding(5.dp),
                )
            }
            Column(
                modifier = Modifier
                    .padding(10.dp)
            ) {
                Row() {
                    Text(text = "Welcome", color = Color.White)
                }
                Row() {

                    Text(
                        text = "Test Plumber",
                        color = Blue100,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun DrawerBody(
    items: List<DrawerItem>,
    onItemClick: (DrawerItem) -> Unit
) {
    LazyColumn(modifier = Modifier.padding(vertical = 10.dp)) {
        items(items) { item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        onItemClick(item)
                    }
                    .padding(10.dp)

            ) {
                Icon(
                    imageVector = item.icon,
                    contentDescription = item.route

                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = item.title,
                    modifier = Modifier.weight(1f)
                )
            }

        }
    }
}

data class DrawerItem(
    val id: String,
    val title: String,
    val icon: ImageVector,
    val route: String
)