package com.technician.parrywareapp

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Environment
import android.widget.Toast
import androidx.core.content.FileProvider
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

fun Context.createVideoFile(): File {
  val timeStamp = SimpleDateFormat("yyyyMMdd HHmmss", Locale.getDefault()).format(Date())
  val dir = this.getExternalFilesDir(Environment.DIRECTORY_MOVIES)

  // Generate a unique file name to avoid overwriting existing files
  var file: File
  var count = 0
  do {
    val fileName = "VIDEO_${timeStamp}_${count++}.mp4"
    file = File(dir, fileName)
  } while (file.exists())

  return file
}

fun File.getUri(context: Context): Uri?{
  return FileProvider.getUriForFile(
    context,
    context.applicationContext.packageName+".fileprovider",
    this
  )
}
fun Uri.openVideoPlayer(context: Context){
  val intent = Intent(Intent.ACTION_VIEW)
  intent.setDataAndType(this,"video/*")
  intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)

  try {
    context.startActivity(intent)
  }catch (e:Exception){
    Toast.makeText(context,"No video player found",Toast.LENGTH_SHORT).show()
  }
}
fun Context.deleteFile(filePath: String): Boolean {
  val file = File(filePath)
  return file.delete()
}
fun Uri.openPdfViewer(context: Context) {
  val intent = Intent(Intent.ACTION_VIEW)
  intent.setDataAndType(this, "application/pdf")
  intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)

  try {
    context.startActivity(intent)
  } catch (e: Exception) {
    Toast.makeText(context, "No PDF viewer found", Toast.LENGTH_SHORT).show()
  }
}
fun Uri.openImageViewer(context: Context) {
  val intent = Intent(Intent.ACTION_VIEW)
  intent.setDataAndType(this, "image/*")
  intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)

  try {
    context.startActivity(intent)
  } catch (e: Exception) {
    Toast.makeText(context, "No image viewer found", Toast.LENGTH_SHORT).show()
  }
}