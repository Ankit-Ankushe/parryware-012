package com.technician.parrywareapp.ui.components.dialogs

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import coil.compose.rememberImagePainter
import com.technician.parrywareapp.openVideoPlayer
import com.technician.parrywareapp.ui.components.VideoPlayer
import com.technician.parrywareapp.ui.components.getFileTypeFromUrl
import me.rerere.zoomableimage.ZoomableImage

//import net.engawapg.lib.zoomable.rememberZoomState
//import net.engawapg.lib.zoomable.zoomable

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun UrlImageDialog(
  uri: String,
  state: MutableState<Boolean>
){
  Dialog(
    onDismissRequest = {
      state.value = false
    },
    properties = DialogProperties(usePlatformDefaultWidth = false) ,
    content = { UrlImageContent(uri,state) },
  )
}
@Composable
fun UrlImageContent(uri: String, state: MutableState<Boolean>){
  Box(modifier = Modifier
    .padding(10.dp)
    .background(Color(android.graphics.Color.rgb(23, 23, 23))), contentAlignment = Alignment.Center,
  ) {
      ZoomableImage(painter = rememberImagePainter(uri),modifier = Modifier
        .fillMaxSize())
//    AsyncImage(model = uri, contentDescription = null, modifier = Modifier
//      .fillMaxSize(), contentScale = ContentScale.Fit)
    Box(modifier = Modifier
      .fillMaxWidth()
      .align(Alignment.TopEnd),
    ) {
      Icon(imageVector = Icons.Outlined.Cancel, contentDescription = null, tint = androidx.compose.ui.graphics.Color.White, modifier = Modifier
        .align(
          Alignment.TopEnd
        )
        .clickable { state.value = false }
        .size(40.dp))
    }
  }
}