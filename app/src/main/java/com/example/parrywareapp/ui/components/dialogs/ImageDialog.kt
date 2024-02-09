package com.example.parrywareapp.ui.components.dialogs

import android.graphics.Color.rgb
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun ImageDialog(
  uri:Uri,
  state: MutableState<Boolean>,
){
  Dialog(
    onDismissRequest = {
      state.value = false
    },
    properties = DialogProperties(usePlatformDefaultWidth = false) ,
    content = { ImageContent(uri,state) },
  )
}

@Composable
fun ImageContent(uri: Uri, state: MutableState<Boolean>){
  Box(
    modifier =Modifier.padding(10.dp)
      .background(Color(rgb(23,23,23))),
    contentAlignment = Alignment.Center,
  ) {
    AsyncImage(
      model = uri,
      contentDescription = null,
      modifier = Modifier.fillMaxSize(),
      contentScale = ContentScale.Fit
    )
    Box(modifier = Modifier
      .fillMaxWidth()
      .align(Alignment.TopEnd),
    ) {
      Icon(imageVector = Icons.Outlined.Cancel, contentDescription = null, tint = Color.White, modifier = Modifier.align(
        Alignment.TopEnd).clickable { state.value =false }.size(40.dp))
    }
  }
}