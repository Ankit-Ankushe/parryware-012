package com.example.parrywareapp.ui.components

import java.net.URL
import java.net.URLDecoder

fun getFileTypeFromUrl(url: String): String {
  val isUrlTrue = isImageUrl(url)
  if(isUrlTrue){
    val decodedUrl = URLDecoder.decode(url, "UTF-8")
    val lastDotIndex = decodedUrl.lastIndexOf('.')
    if (lastDotIndex != -1 && lastDotIndex < decodedUrl.length - 1) {
      return decodedUrl.substring(lastDotIndex + 1).lowercase() // Get the substring after the last dot and convert it to lowercase
    }
  }
  return ""
}

fun isImageUrl(url: String): Boolean {
  val lowerCaseUrl = url.lowercase()
  return lowerCaseUrl.endsWith(".jpg") || lowerCaseUrl.endsWith(".jpeg") ||
          lowerCaseUrl.endsWith(".png") || lowerCaseUrl.endsWith(".gif") ||
          lowerCaseUrl.endsWith(".pdf") || lowerCaseUrl.endsWith(".mp4")
}
