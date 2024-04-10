package com.technician.parrywareapp.ui.components

import android.net.Uri
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.exoplayer2.MediaItem
import com.google.android.exoplayer2.SimpleExoPlayer
import com.google.android.exoplayer2.ui.PlayerView

@Composable
fun VideoPlayer(videoUri: Uri) {
  val context = LocalContext.current
  val exoPlayer = remember {
    SimpleExoPlayer.Builder(context).build().apply {
      setMediaItem(MediaItem.fromUri(videoUri))
      prepare()
    }
  }
  val isPlaying = exoPlayer.isPlaying

  AndroidView(
    factory = { context ->
      PlayerView(context).apply {
        player = exoPlayer
      }
    },
    modifier = Modifier.fillMaxSize()
  )

  IconButton(
    onClick = {
      if (isPlaying) {
        exoPlayer.pause()
      } else {
        exoPlayer.play()
      }
    },
    modifier = Modifier.run {
      padding(16.dp)
    }
  ) {
    Icon(
      imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
      contentDescription = if (isPlaying) "Pause" else "Play",
      tint = Color.White,
      modifier = Modifier.size(48.dp)
    )
  }
}