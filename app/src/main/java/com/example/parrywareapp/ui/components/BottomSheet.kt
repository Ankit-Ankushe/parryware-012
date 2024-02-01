package com.example.parrywareapp.ui.components

import android.Manifest
import android.content.ContentValues.TAG
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.parrywareapp.ui.theme.Grey700
import com.example.parrywareapp.ui.viewModel.CustomViewModel
import com.holix.android.bottomsheetdialog.compose.BottomSheetDialog
import com.holix.android.bottomsheetdialog.compose.BottomSheetDialogProperties

@Composable
fun BottomSheet(
  showBottomSheet: MutableState<Boolean>,
  string: String,
  customViewModel: CustomViewModel,
  context: Context
) {
  var show by remember {
    mutableStateOf(true)
  }
  if (show) {
    Column(Modifier.background(Color.White)) {
      BottomSheetDialog(
        onDismissRequest = {
          showBottomSheet.value = false
        },
        properties = BottomSheetDialogProperties(),
        content = { Content(showBottomSheet, string, customViewModel, context) }
      )
    }
  }
}

@Composable
fun Content(
  showBottomSheet: MutableState<Boolean>,
  string: String,
  customViewModel: CustomViewModel,
  context: Context
) {
  var selectedImageUris by remember {
    mutableStateOf<List<Uri>>(emptyList())
  }
  LaunchedEffect(selectedImageUris) {
    customViewModel.onImageSelected(selectedImageUris)
  }
  fun onImagePicked() {
    showBottomSheet.value = false
  }

  val externalStoragePermissionLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.RequestPermission(),
    onResult = { isGranted -> Log.d("permission Granted", isGranted.toString()) }
  )
  val multiplePhotoPickerLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.PickMultipleVisualMedia(),
    onResult = {uris -> selectedImageUris = uris}
  )

  Column(Modifier.background(Color.White).padding(0.dp, 10.dp)
  ) {

    Text(text = "Select Image Source", color = Grey700, modifier = Modifier.padding(18.dp, 0.dp))

    OutlinedButton(
      modifier = Modifier.fillMaxWidth().background(Color.Transparent).align(Alignment.Start),
      onClick = {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
          multiplePhotoPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
        } else {
          externalStoragePermissionLauncher.launch(Manifest.permission.READ_EXTERNAL_STORAGE)
        }
      },

      colors = ButtonDefaults.buttonColors(backgroundColor = Color.White, contentColor = Color.Black),
      border = BorderStroke(0.dp, Color.Transparent)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start
      ) {
        Icon(imageVector = Icons.Default.Photo, contentDescription = null, tint = Color.Black)
        Spacer(modifier = Modifier.width(10.dp))
        Text(text = "Photo Gallery", fontSize = 18.sp)
      }
    }
    OutlinedButton(
      modifier = Modifier.fillMaxWidth().background(Color.Transparent).align(Alignment.Start),
      onClick = {
//        multiplePhotoPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
      },
      colors = ButtonDefaults.buttonColors(backgroundColor = Color.White, contentColor = Color.Black),
      border = BorderStroke(0.dp, Color.Transparent)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start
      ) {
        Icon(imageVector = Icons.Default.PhotoCamera, contentDescription = null, tint = Color.Black)
        Spacer(modifier = Modifier.width(10.dp))
        Text(text = "Camera", fontSize = 18.sp)
      }
    }
    if (string == "Product Details") {
      OutlinedButton(
        modifier = Modifier.fillMaxWidth().background(Color.Transparent).align(Alignment.Start),
        onClick = {
//          multiplePhotoPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
        },
        colors = ButtonDefaults.buttonColors(backgroundColor = Color.White, contentColor = Color.Black)
        ,border = BorderStroke(0.dp, Color.Transparent)

      ) {
        Row(
          modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start
        ) {
          Icon(imageVector = Icons.Default.Videocam, contentDescription = null, tint = Color.Black)
          Spacer(modifier = Modifier.width(10.dp))
          Text(text = "Video Camera", fontSize = 18.sp)
        }
      }
    }
    OutlinedButton(
      modifier = Modifier.fillMaxWidth().background(Color.Transparent).align(Alignment.Start),
      onClick = { showBottomSheet.value = false },
      colors = ButtonDefaults.buttonColors(backgroundColor = Color.White, contentColor = Color.Black),
      border = BorderStroke(0.dp, Color.Transparent)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start
      ) {
        Icon(imageVector = Icons.Default.Close, contentDescription = null, tint = Color.Black)
        Spacer(modifier = Modifier.width(10.dp))
        Text(text = "Close", fontSize = 18.sp)
      }
    }
  }

}
