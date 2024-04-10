package com.technician.parrywareapp.ui.components.historyServiceDetails

import android.content.Context
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.technician.parrywareapp.R
import com.technician.parrywareapp.models.apiResponse.CallImage
import com.technician.parrywareapp.openImageViewer
import com.technician.parrywareapp.openPdfViewer
import com.technician.parrywareapp.openVideoPlayer
import com.technician.parrywareapp.ui.components.dialogs.UrlImageDialog
import com.technician.parrywareapp.ui.components.getFileTypeFromUrl
import com.technician.parrywareapp.ui.theme.Blue700
import com.technician.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun UploadProductDetails(customViewModel: CustomViewModel, context: Context, oldBills: List<CallImage>){
  val appState by customViewModel._stateFlow.collectAsState()

  val (selectedPreviewUri,setSelectedPreviewUri) = remember { mutableStateOf<String?>(null) }
  val showImageDialog = remember { mutableStateOf(false) }

  fun showImagePreview(uri: String) {
    setSelectedPreviewUri(uri)
    showImageDialog.value = true
  }
  if(showImageDialog.value){
    UrlImageDialog(uri = selectedPreviewUri!!, state = showImageDialog)
  }
  Column(modifier = Modifier
    .fillMaxWidth(0.9f)
    .shadow(elevation = 10.dp, RoundedCornerShape(5.dp))
    .background(Color.White)
    .padding(7.dp, 0.dp, 7.dp, 7.dp),
  ) {
    Column(modifier = Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.upload_product_details).toUpperCase() + " (${stringResource(R.string.app).toUpperCase()}) - ${oldBills.size}" , Modifier.padding(0.dp, 5.dp), Blue700, fontWeight = FontWeight.W700)
    }
    if (oldBills.isNotEmpty()) {
      Spacer(modifier = Modifier.height(5.dp))
      LazyRow() {
        items(oldBills) { uri ->
          val fileType = getFileTypeFromUrl(uri.ImageURL)
          Box(modifier = Modifier
            .clickable {   if(fileType == "mp4"){
              Uri.parse(uri.ImageURL).openVideoPlayer( context)
            }else if(fileType == "pdf"){
              Uri.parse(uri.ImageURL).openPdfViewer(context)
            }else{
              Uri.parse(uri.ImageURL).openImageViewer(context)
            }}
          ) {
            Image(
              painter =if(fileType == "jpg"||fileType == "jpeg"||fileType == "png"){
                painterResource(id = R.drawable.image_icon)
              }
              else if(fileType == "pdf"){
                painterResource(id = R.drawable.pdf_icon)
              }
              else{
                painterResource(id = R.drawable.video_icon)
              },
              contentDescription = "",
              Modifier.size(40.dp)
            )
          }
        }
      }
    }
  }
}