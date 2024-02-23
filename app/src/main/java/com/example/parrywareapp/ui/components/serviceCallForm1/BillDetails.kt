package com.example.parrywareapp.ui.components.serviceCallForm1


import android.content.Context
import android.net.Uri
import android.util.Log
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
import com.example.parrywareapp.R
import com.example.parrywareapp.openImageViewer
import com.example.parrywareapp.openPdfViewer
import com.example.parrywareapp.openVideoPlayer
import com.example.parrywareapp.ui.components.dialogs.UrlImageDialog
import com.example.parrywareapp.ui.components.getFileTypeFromUrl
import com.example.parrywareapp.ui.theme.Blue700
import com.example.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun BillDetails(customViewModel: CustomViewModel, context: Context) {
  val appState by customViewModel._stateFlow.collectAsState()
  val selectedCallDetails = appState.complaintDetails
  val oldBills = if(selectedCallDetails.CallImagesCrm[0].Message.isNullOrEmpty()){selectedCallDetails.CallImagesCrm}else{
    emptyList()
  } +if(selectedCallDetails.CallImagesCrmBill[0].Message.isNullOrEmpty()){selectedCallDetails.CallImagesCrmBill}else{
    emptyList()}  + if(selectedCallDetails.CallImagesCrmVideos[0].Message.isNullOrEmpty()){
    selectedCallDetails.CallImagesCrmVideos
  }else{
    emptyList()
  }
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
      Text(text = stringResource(R.string.bill_details).toUpperCase() + " (${stringResource(R.string.crm).toUpperCase()}) - ${oldBills.size}" , Modifier.padding(0.dp, 5.dp), Blue700, fontWeight = FontWeight.W700)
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
              painter =if(fileType == "jpg"||fileType == "jpeg"){painterResource(id = R.drawable.image_icon)}
              else if(fileType == "pdf"){painterResource(id = R.drawable.pdf_icon)}
              else{painterResource(id = R.drawable.video_icon)},
              contentDescription = "",
              Modifier.size(40.dp)
            )
          }
        }
      }
    }
  }
}