package com.technician.parrywareapp.ui.components

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import android.os.Environment
import java.io.File
import java.io.FileOutputStream

fun convertBitmapToUri(context : Context, imageBitmap:Bitmap): Uri {
   var fileUri :Uri = Uri.EMPTY
//  val filesUri = mutableStateListOf<Uri>()
    val directory = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)
    // Create a new file to save the bitmap
    val file = File(directory, "${System.currentTimeMillis()}.jpg")


    // Compress the Bitmap and save it to the file
    val outputStream = FileOutputStream(file)
    imageBitmap.compress(Bitmap.CompressFormat.JPEG, 90, outputStream)
    outputStream.close()
    outputStream.close()

    // Return the Uri of the saved file
    fileUri = (Uri.fromFile(file))
  return fileUri
}