package com.example.parrywareapp.ui.components

import android.content.Context
import android.database.Cursor
import android.net.Uri
import android.provider.MediaStore

fun getFileLocationFromUri(context: Context, uri: Uri): String? {
  var filePath: String? = null
  val projection = arrayOf(MediaStore.Images.Media.DATA)
  val cursor: Cursor? = context.contentResolver.query(uri, projection, null, null, null)
  cursor?.use {
    if (it.moveToFirst()) {
      val columnIndex: Int = it.getColumnIndexOrThrow(MediaStore.Images.Media.DATA)
      filePath = it.getString(columnIndex)
    }
  }
  return filePath
}