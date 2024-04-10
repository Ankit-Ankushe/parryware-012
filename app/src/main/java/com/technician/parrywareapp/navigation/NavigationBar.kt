package com.technician.parrywareapp.navigation

import android.annotation.SuppressLint
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color.rgb
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.toSize
import androidx.navigation.NavHostController
import com.technician.parrywareapp.R
import com.technician.parrywareapp.readFromCache
import com.technician.parrywareapp.ui.components.dialogs.ShowLogoutAlertDialog
import com.technician.parrywareapp.ui.theme.Blue100
import com.technician.parrywareapp.ui.theme.Grey900
import com.technician.parrywareapp.writeToCache
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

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
  if (appTitle == "") {
    return
  }
  TopAppBar(
    backgroundColor = Color(rgb(66, 66, 66)), contentColor = Color.White,
    navigationIcon = {
      if (navigationIcon == "Back") {
        IconButton(onClick = { navController.navigateUp() }) {
          Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "BackArrow")
        }
      } else {
        IconButton(onClick = onNavigationIconClick) {
          Icon(imageVector = Icons.Default.Menu, contentDescription = "Toggle Drawer")
        }
      }
    },
    title = {
      Text(
        text =when (appTitle) {
          "Dashboard" -> stringResource(R.string.dashboard)
          "History" -> stringResource(R.string.history)
          "Profile" -> stringResource(R.string.profile)
          "Help" -> stringResource(R.string.help)
          "Notification" -> stringResource(R.string.notification)
          "Service Details" -> stringResource(R.string.service_details)
          "Service Call" -> stringResource(R.string.service_call)
          "Reschedule Appointment" -> stringResource(R.string.reschedule_appointment)
          "Customer Complaint History" -> stringResource(R.string.customer_complaint_history)
          else -> appTitle
        }
      )
    },
  )
}

@Composable
fun DrawerHeader() {
  Box(modifier = Modifier
    .fillMaxWidth()
    .background(color = Grey900),
  ) {
    Row(modifier = Modifier.padding(2.dp)
    ) {
      Row(modifier = Modifier.padding(10.dp)
      ) {
        Image(painter = painterResource(id = R.drawable.man), contentDescription = "Icon", modifier = Modifier
          .size(60.dp)
          .padding(5.dp))
      }
      Column(modifier = Modifier.padding(10.dp)
      ) {
        Row{
          Text(text = "Welcome", color = Color.White)
        }
        Row{
          Text(text = "Test Plumber", color = Blue100, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
      }
    }
  }
}

@SuppressLint("CoroutineCreationDuringComposition")
@Composable
fun DrawerBody(
  items: List<DrawerItem>,
  onItemClick: (DrawerItem) -> Unit,
  context: Context,
  navController: NavHostController,
  scaffoldState: ScaffoldState,
  scope: CoroutineScope
) {
  var showDialog by remember { mutableStateOf(false) }
  var showLogoutAlert by remember { mutableStateOf(false) }

  fun onLogoutClickedYes(){
    scope.launch {
      scaffoldState.drawerState.close()
    }
    writeToCache(context,"mobNo.txt","")
    navController.navigate("login")
  }
  fun onLogoutClickedNo(){
    scope.launch {
      scaffoldState.drawerState.close()
    }
  }
  if(showLogoutAlert){
    ShowLogoutAlertDialog(context = context, onYes = { onLogoutClickedYes() },{showLogoutAlert = false},onNo = {onLogoutClickedNo()})
  }

  LazyColumn(modifier = Modifier.padding(vertical = 10.dp)) {
    items(items) { item ->
      Row(modifier = Modifier
        .fillMaxWidth()
        .clickable { onItemClick(item) }
        .padding(10.dp)
      ) {
        Icon(imageVector = item.icon, contentDescription = item.route)
        Spacer(modifier = Modifier.width(10.dp))
        Text(text = stringResource(id = item.title), modifier = Modifier.weight(1f))
      }
    }
  }
  Row(modifier = Modifier
    .fillMaxWidth()
    .clickable { showLogoutAlert = true }
    .padding(10.dp, 0.dp, 0.dp, 10.dp)
  ) {
    Icon(imageVector = Icons.Default.ExitToApp, contentDescription = "alert")
    Spacer(modifier = Modifier.width(10.dp))
    Text(text = stringResource(R.string.logout), modifier = Modifier.weight(1f))
  }
  Divider()
  Row(modifier = Modifier
    .fillMaxWidth()
    .clickable { showDialog = true }
    .padding(10.dp), verticalAlignment = Alignment.CenterVertically
  ) {
    Icon(imageVector = Icons.Default.Language, contentDescription = "language")
    Spacer(modifier = Modifier.width(10.dp))
    Text(text = stringResource(R.string.language), modifier = Modifier.weight(1f))
    Dropdown(context)
  }
}

data class DrawerItem(
  val id: String,
  val title: Int,
  val icon: ImageVector,
  val route: String
)
@Composable
fun Dropdown(context: Context) {
  var expanded by remember { mutableStateOf(false) }
  val suggestions = listOf("English", "Hindi")
  val lang = readFromCache(context,"lang.txt")
  var selectedText by remember { mutableStateOf(lang) }
  var selectedTextChanged by remember {
    mutableStateOf(false)
  }

  var textfieldSize by remember { mutableStateOf(Size.Zero)}

  val icon = if (expanded)
    Icons.Filled.ArrowDropUp
  else
    Icons.Filled.ArrowDropDown

  if(selectedTextChanged){
    val context = LocalContext.current
    val packageManager: PackageManager = context.packageManager
    val intent: Intent = packageManager.getLaunchIntentForPackage(context.packageName)!!
    val componentName: ComponentName = intent.component!!
    val restartIntent: Intent = Intent.makeRestartActivityTask(componentName)
    context.startActivity(restartIntent)
    Runtime.getRuntime().exit(0)
  }

  Column(Modifier.height(55.dp)){
      OutlinedTextField(
        value = selectedText,
        readOnly = true,
        onValueChange = { selectedText = it },
        modifier = Modifier
          .fillMaxWidth(0.5f)
          .onGloballyPositioned { coordinates ->
            textfieldSize = coordinates.size.toSize()
          },
        trailingIcon = {
          Icon(icon,"contentDescription",
            Modifier.clickable { expanded = !expanded }.fillMaxHeight().size(42.dp).fillMaxWidth(0.4f))
        },
        colors = TextFieldDefaults.outlinedTextFieldColors(
          focusedBorderColor = Color.Black,
          unfocusedBorderColor = Color.Black // Customize the unfocused border color if needed
        )
      )
    DropdownMenu(
      expanded = expanded,
      onDismissRequest = { expanded = false },
      modifier = Modifier
        .width(with(LocalDensity.current){textfieldSize.width.toDp()})
    ) {
      suggestions.forEach { label ->
        DropdownMenuItem(onClick = {
          selectedText = label
          writeToCache(context,"lang.txt",label)
          selectedTextChanged = true
          expanded = false
        }) {
          Text(text = label)
        }
      }
    }
  }
}