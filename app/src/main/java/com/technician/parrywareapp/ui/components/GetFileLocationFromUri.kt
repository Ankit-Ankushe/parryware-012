package com.technician.parrywareapp.ui.components

import android.content.Context
import android.database.Cursor
import android.net.Uri
import android.provider.MediaStore
import android.util.Log

fun getFileLocationFromUri(context: Context, uri: Uri): String {
  var filePath: String = ""
  val projection = arrayOf(MediaStore.Images.Media.DATA)
  val cursor: Cursor? = context.contentResolver.query(uri, projection, null, null, null)
  cursor?.use {
    if (it.moveToFirst()) {
      val columnIndex: Int = it.getColumnIndex(MediaStore.Images.Media.DATA)
      if (columnIndex != -1) { // Check if column index is valid
        filePath = it.getString(columnIndex) ?: ""
      } else {
        // Handle case where column index is invalid
        // Log or throw an exception, or provide a default value
      }
    }
  }
  Log.d("file path", filePath)

  return filePath
}
