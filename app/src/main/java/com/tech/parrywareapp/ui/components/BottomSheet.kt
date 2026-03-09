package com.tech.parrywareapp.ui.components

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.tech.parrywareapp.R
import com.tech.parrywareapp.createVideoFile
import com.tech.parrywareapp.getUri
import com.tech.parrywareapp.ui.theme.Grey700
import com.tech.parrywareapp.ui.viewModel.CustomViewModel
import com.holix.android.bottomsheetdialog.compose.BottomSheetDialog
import com.holix.android.bottomsheetdialog.compose.BottomSheetDialogProperties
import java.io.File

@RequiresApi(Build.VERSION_CODES.S)
@Composable
fun BottomSheet(
  showBottomSheet: MutableState<Boolean>,
  sourceButton: String,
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
        content = { Content(showBottomSheet, sourceButton, customViewModel, context) }
      )
    }
  }
}

@RequiresApi(Build.VERSION_CODES.S)
@Composable
fun Content(
  showBottomSheet: MutableState<Boolean>,
  sourceButton: String,
  customViewModel: CustomViewModel,
  context: Context
) {
  val appState by customViewModel._stateFlow.collectAsState()

  var selectedImageUris by remember {
    mutableStateOf<List<Uri>>(emptyList())
  }
  var selectedVideoUris by remember {
    mutableStateOf<List<Uri>>(emptyList())
  }
  var imageDone by remember {
    mutableStateOf<Boolean>(false)
  }
  LaunchedEffect(selectedImageUris) {
    if (selectedImageUris.isNotEmpty()) {
      customViewModel.onImageSelected(sourceButton, selectedImageUris)
    }
  }
  // TO STOP BOTTOM SHEET
  if (imageDone) {
    showBottomSheet.value = false
  }

  val context = LocalContext.current


//  // PHOTO GALLERY
//  val externalStoragePermissionLauncher = rememberLauncherForActivityResult(
//    contract = ActivityResultContracts.RequestMultiplePermissions(),
//    onResult = { isGranted -> Log.d("permission Granted", isGranted.toString()) }
//  )
//  val multiplePhotoPickerLauncher = rememberLauncherForActivityResult(
//    contract = ActivityResultContracts.PickMultipleVisualMedia()
//  ) { uris ->
//    selectedImageUris = if (sourceButton == "Purchase Details") {
//      appState.purchaseDetailsSelectedImageUris + uris
//    } else {
//      appState.productDetailsSelectedImageUris + uris
//    }
//    imageDone = true
//    if(uris.isNotEmpty()){
//      Toast.makeText(context, context.getString(R.string.image_added_success), Toast.LENGTH_SHORT)
//        .show()
//    }
//}


  // External storage permission launcher for images, videos, and documents
  val externalStoragePermissionLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.RequestMultiplePermissions(),
    onResult = { isGranted -> Log.d("Permission Granted", isGranted.toString()) }
  )

// Custom launcher for selecting images, videos, and documents
  val multipleMediaPickerLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.StartActivityForResult()
  ) { result ->
    val uris = mutableListOf<Uri>()
    result.data?.clipData?.let { clipData ->
      for (i in 0 until clipData.itemCount) {
        clipData.getItemAt(i).uri?.let { uris.add(it) }
      }
    } ?: result.data?.data?.let { uris.add(it) }

    // Handle selected URIs based on sourceButton condition
    selectedImageUris = if (sourceButton == "Purchase Details") {
      appState.purchaseDetailsSelectedImageUris + uris
    } else {
      appState.productDetailsSelectedImageUris + uris
    }
    imageDone = true
    if (uris.isNotEmpty()) {
      Toast.makeText(context, context.getString(R.string.image_added_success), Toast.LENGTH_SHORT).show()
    }
  }


  // CAMERA IMAGE CAPTURE
  var capturedImageBitmap by remember { mutableStateOf<Bitmap?>(null) }

  val cameraPermissionLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.RequestPermission(),
    onResult = { isGranted -> Log.d("permission Granted", isGranted.toString()) }
  )
  val cameraLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.TakePicturePreview()
  ) { bitmap ->
    if (bitmap != null) {
      capturedImageBitmap = bitmap
      val uri = convertBitmapToUri(context, capturedImageBitmap!!)
      selectedImageUris = if (sourceButton == "Purchase Details") {
        appState.purchaseDetailsSelectedImageUris + uri
      } else {
        appState.productDetailsSelectedImageUris + uri
      }
      imageDone = true
      Toast.makeText(context, context.getString(R.string.image_added_success), Toast.LENGTH_SHORT).show()
    }
  }

  // CAMERA Video CAPTURE
  val videoCaptured = remember { mutableStateOf<File?>(null) }
  var videoFile by remember {
    mutableStateOf<File?>(null)
  }
  var videoUri by remember {
    mutableStateOf<Uri?>(null)
  }

  val captureVideoLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.CaptureVideo()) { captured ->
    if (captured) {
      println("Video captured . Uri = $videoCaptured")
      imageDone = true
      Toast.makeText(context,context.getString(R.string.video_added_success), Toast.LENGTH_SHORT).show()
    } else {
      //REMOVE THE CREATED FILE IF VIDEO IS NOT TAKEN
      val file = File(videoFile!!.path)
      file.delete()
      val updatedList = appState.productDetailsSelectedVideoUris.subList(0,appState.productDetailsSelectedVideoUris.size-1)
      selectedVideoUris = updatedList
      customViewModel.onVideoSelected(selectedVideoUris)
      videoCaptured.value?.delete()
      videoCaptured.value = null
    }
  }


  Column(
    Modifier
      .background(Color.White)
      .padding(0.dp, 10.dp)
  ) {

    Text(text = "Select Image Source", color = Grey700, modifier = Modifier.padding(18.dp, 0.dp))

    OutlinedButton(
      modifier = Modifier
        .fillMaxWidth()
        .background(Color.Transparent)
        .align(Alignment.Start),
      onClick = {
        // Check for required permissions
        if ((ContextCompat.checkSelfPermission(context, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) ||
          ContextCompat.checkSelfPermission(context, Manifest.permission.READ_MEDIA_IMAGES) == PackageManager.PERMISSION_GRANTED
        ) {
          // Launch the custom intent for picking multiple media types
          val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            type = "*/*"
            putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("image/*", "video/*", "application/pdf"))
            addCategory(Intent.CATEGORY_OPENABLE)
            putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true)
          }
          multipleMediaPickerLauncher.launch(intent)
        } else {
          // Request permissions
          externalStoragePermissionLauncher.launch(
            arrayOf(
              Manifest.permission.READ_MEDIA_IMAGES,
              Manifest.permission.READ_EXTERNAL_STORAGE
            )
          )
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
      modifier = Modifier
        .fillMaxWidth()
        .background(Color.Transparent)
        .align(Alignment.Start),
      onClick = {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
          cameraLauncher.launch()
        } else {
          cameraPermissionLauncher.launch( Manifest.permission.CAMERA)
        }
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
    if (sourceButton == "Product Details") {
      OutlinedButton(
        modifier = Modifier
          .fillMaxWidth()
          .background(Color.Transparent)
          .align(Alignment.Start),
        onClick = {
          // Check if videoFile is null or if the file does not exist
          videoFile = context.createVideoFile()
          Log.d("Video File", videoFile!!.absolutePath)
          videoUri = videoFile?.getUri(context = context)
          Log.d("Video Uri", videoUri.toString())
          selectedVideoUris = appState.productDetailsSelectedVideoUris + videoUri!!
          customViewModel.onVideoSelected(selectedVideoUris)
          captureVideoLauncher.launch(videoUri)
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
      modifier = Modifier
        .fillMaxWidth()
        .background(Color.Transparent)
        .align(Alignment.Start),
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
