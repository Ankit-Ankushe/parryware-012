package com.technician.parrywareapp.ui.components

import android.content.Context
import android.net.Uri
import android.util.Log
import java.io.BufferedWriter
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStreamWriter

fun createFileInDataDir(context: Context,fileName:String,content:Uri): String? {
  val file = File(context.dataDir,fileName)
  try {
    val inputStream = context.contentResolver.openInputStream(content)
    inputStream?.use { input ->
      val outputStream = FileOutputStream(file)
      outputStream.use { output ->
        val writer = BufferedWriter(OutputStreamWriter(output))
        val buffer = ByteArray(4 * 1024) // 4K buffer size
        var bytesRead: Int
        while (input.read(buffer).also { bytesRead = it } != -1) {
          output.write(buffer, 0, bytesRead)
        }
        writer.flush()
      }
    }
    return file.path
  } catch (e: Exception) {
    e.printStackTrace()
    return null
  }
}

fun deleteFileFromDataDir(context: Context, fileName: String): Boolean {
  val file = File(context.dataDir, fileName)
  return if (file.exists()) {
    file.delete()
  } else {
    false
  }
}