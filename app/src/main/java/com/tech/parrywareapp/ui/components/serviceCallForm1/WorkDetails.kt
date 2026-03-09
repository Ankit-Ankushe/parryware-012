package com.tech.parrywareapp.ui.components.serviceCallForm1

import android.annotation.SuppressLint
import android.content.Context
import android.net.Uri
import android.os.Build
import android.util.Log
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.tech.parrywareapp.R
import com.tech.parrywareapp.data.ApiInterfaceFactory
import com.tech.parrywareapp.data.PostCancelledCallRequest
import com.tech.parrywareapp.data.PostRevisitCallRequest
import com.tech.parrywareapp.openPdfViewer
import com.tech.parrywareapp.openVideoPlayer
import com.tech.parrywareapp.readFromCache
import com.tech.parrywareapp.ui.components.*
import com.tech.parrywareapp.ui.components.dialogs.AlertSingleChoiceView
import com.tech.parrywareapp.ui.components.dialogs.ImageDialog
import com.tech.parrywareapp.ui.components.dialogs.ShowAlertDialog
import com.tech.parrywareapp.ui.components.dialogs.ShowSuccessDialog
import com.tech.parrywareapp.ui.theme.*
import com.tech.parrywareapp.ui.viewModel.CustomViewModel
import kotlinx.coroutines.MainScope
import java.text.SimpleDateFormat
import java.util.*

private val retrofit = ApiInterfaceFactory.instance

@SuppressLint("SuspiciousIndentation")
@RequiresApi(Build.VERSION_CODES.S)
@Composable
fun WorkDetails(
  customViewModel: CustomViewModel,
  context: Context,
  showVisitDetails: MutableState<Boolean>,
  form1Submit: MutableState<Boolean>,
  nextButtonClicked: MutableState<Boolean>,
  navController: NavHostController,
  navigateToForm2: MutableState<Boolean>,
  function: () -> Unit
) {
  val appState by customViewModel._stateFlow.collectAsState()
  val language = readFromCache(context, "lang.txt")

  val selectedCallDetails = appState.complaintDetails.Complaint.firstOrNull()
  LaunchedEffect(Unit){
    customViewModel.getDefectAndRepairCodes()
  }
  val showSingleDialog = remember { mutableStateOf(false) }
  val showBottomSheet = remember { mutableStateOf(false) }
  val dialogTitle = remember { mutableStateOf("") }
  val dialogOptionArray = remember { mutableStateListOf<String>() }
  val (selectedDefectCode, setSelectedDefectCode) = remember { mutableStateOf(appState.serviceCallWorkDetails.defectCode) }
  val (selectedRepairCode, setSelectedRepairCode) = remember { mutableStateOf(appState.serviceCallWorkDetails.repairCode) }
  val (selectedVisitStatus, setSelectedVisitStatus) = remember { mutableStateOf("Closed") }
  var productChange by remember { mutableStateOf(appState.serviceCallWorkDetails.productChange) }
  var remarks by remember { mutableStateOf(appState.serviceCallWorkDetails.remarks) }
  val (selectedPreviewUri,setSelectedPreviewUri) = remember { mutableStateOf<Uri?>(null) }
  val showImageDialog = remember { mutableStateOf(false) }
  val showSuccessDialog = remember { mutableStateOf(false) }
  val successMessage = remember { mutableStateOf("") }
  var travelledKm by remember { mutableStateOf(appState.serviceCallWorkDetails.travelledKm) }
  val alertMessage =  remember { mutableStateOf("") }
  var showAlertMessage = false

  Log.d("travelled km",travelledKm)


  showVisitDetails.value = selectedVisitStatus === "Closed"

  fun onDropDownArrowClicked(title:String, optionArray: List<String> = listOf()){
    showSingleDialog.value =true
    dialogTitle.value = title
    if(title == "DEFECT CODE"){
      val defectNames = appState.defectCodes.map { it.DefectName }
      dialogOptionArray.clear()
      dialogOptionArray.addAll(defectNames)
    }else if(title == "REPAIR CODE"){
      val repairNames = appState.repairCodes.map { it.RepairDesc }
      dialogOptionArray.clear()
      dialogOptionArray.addAll(repairNames)
    }else{
      dialogOptionArray.clear()
      dialogOptionArray.addAll(optionArray)
    }
  }

  if(showSingleDialog.value){
    Column(Modifier.fillMaxHeight(0.5f)) {
      if(dialogTitle.value == "DEFECT CODE"){
        AlertSingleChoiceView(state = showSingleDialog, title = dialogTitle.value, optionArray = dialogOptionArray, setSelectedOption = setSelectedDefectCode, selectedOption = selectedDefectCode)
      }else if(dialogTitle.value == "REPAIR CODE"){
        AlertSingleChoiceView(state = showSingleDialog, title = dialogTitle.value, optionArray = dialogOptionArray, setSelectedOption = setSelectedRepairCode, selectedOption = selectedRepairCode)
      }else if(dialogTitle.value == "VISIT STATUS"){
        AlertSingleChoiceView(state = showSingleDialog, title = dialogTitle.value, optionArray = dialogOptionArray, setSelectedOption = setSelectedVisitStatus, selectedOption = selectedVisitStatus)
      }
    }
  }
  if(showSuccessDialog.value){
    ShowSuccessDialog(message = successMessage.value, context = context, onDismiss = { showSuccessDialog.value = false })
  }
  if(showBottomSheet.value){
    BottomSheet(showBottomSheet, "Product Details", customViewModel, context)
  }
  if(showImageDialog.value){
    ImageDialog(uri = selectedPreviewUri!!, state = showImageDialog)
  }

  fun removeImageFromSelectedImages(uri: Uri) {
    val newArr :  MutableList<Uri> = mutableListOf()
    appState.productDetailsSelectedImageUris.forEach {
      if(it !== uri){ newArr.add(it) }
    }
    customViewModel.onImageSelected("Product Details", newArr)
    Toast.makeText(context,context.getString(R.string.image_removed_success),Toast.LENGTH_SHORT).show()
  }
  fun removeVideoFromSelectedVideos(uri: Uri){
    val newArr :  MutableList<Uri> = mutableListOf()
    appState.productDetailsSelectedVideoUris.forEach {
      if(it !== uri){ newArr.add(it) }
    }
    customViewModel.onVideoSelected( newArr)
    Toast.makeText(context,context.getString(R.string.video_removed_success),Toast.LENGTH_SHORT).show()
  }
  fun showImagePreview(uri: Uri) {
    setSelectedPreviewUri(uri)
    showImageDialog.value = true
  }

  // IF SUBMIT BUTTON CLICKED MEANS VISIT STATUS = REVISIT/CANCELLED
  //  var revisitFormDetails by remember { mutableStateOf<PostRevisitCallRequest?>(null) }
  var defectId : Int = 0
  var repairId : Int = 0
  if(form1Submit.value){
    form1Submit.value = false
    if(travelledKm.isEmpty()){
      alertMessage.value = "Add travelled KM"
      showAlertMessage = true
    }else{
      if(selectedDefectCode.isNotEmpty()){ appState.defectCodes.forEach { if(selectedDefectCode == it.DefectName){ defectId = it.DefectID.toInt() } } }
      if(selectedRepairCode.isNotEmpty()){ appState.repairCodes.forEach { if(selectedRepairCode == it.RepairDesc){ repairId = it.RepairID.toInt() } } }
      if(selectedVisitStatus == "Revisit"){
        selectedCallDetails?.let { selectedCall->
          val revisitFormDetails = PostRevisitCallRequest(
            complaintID = selectedCall.ComplaintID.toInt(), plumberID = appState.profileDetails.PlumberID.toInt(), warrantyStatus = if (selectedCall.WarrantyStatus == "In Warranty") "T" else if(selectedCall.WarrantyStatus =="Out Warranty") "F" else "S", noOfProducts = selectedCall.NoofProducts.toInt(), brandType = selectedCall.BrandType, purchaseDetails = selectedCall.PurchaseDetails, visitDate = convertDateToMMDDYYYY(getTodaysDate()), productChange = productChange, defect = defectId, repair = repairId, imgUrl = "", visitStatus = selectedVisitStatus, promoCode = selectedCall.PromoCode, remarks = remarks, imageNames = arrayOf(""), imageNamesProduct = arrayOf(""),travelledKm = travelledKm.toInt())
          appState.productDetailsSelectedImageUris.forEachIndexed {count,it ->
            val timestamp = SimpleDateFormat("yyyyMMdd_HHmmssSSS", Locale.getDefault()).format(Date())
            customViewModel.uploadFiles(MainScope(), createFileInDataDir(context,"ProDelImg_$timestamp.jpg",it)!!,selectedCall.ComplaintID,appState.profileDetails.PlumberID,"Product",context,"ProDelImg_$timestamp")
          }
          appState.productDetailsSelectedVideoUris.forEachIndexed { count, uri ->
            val timestamp = SimpleDateFormat("yyyyMMdd_HHmmssSSS", Locale.getDefault()).format(Date())
            customViewModel.uploadFiles(MainScope(), createFileInDataDir(context,"ProDelVid_$timestamp.jpg",uri)!!,selectedCall.ComplaintID,appState.profileDetails.PlumberID,"Product",context,"ProDelVid_$timestamp")
          }

          Log.d("revisit before submit data",revisitFormDetails.toString())
          customViewModel.postRevisitCall(revisitFormDetails!!){
            if(it){ customViewModel.getAllocatedAndRevisitCalls(appState.profileDetails.PlumberID.toInt(),language){
              if(it){
                successMessage.value ="Complaint added to revisit successfully"
                showSuccessDialog.value = true
                navController.navigate("dashboard") } }
            }else{
              Toast.makeText(context,context.getString(R.string.request_unsucsessful), Toast.LENGTH_SHORT).show()
            }
          }
        }
      } else{
        selectedCallDetails?.let { selectedCall->
          val cancelledFormDetails = PostCancelledCallRequest(visitStatus = "Cancelled", remarks = remarks, plumberid = appState.profileDetails.PlumberID.toInt(), complaintid = selectedCall.ComplaintID.toInt(), travelledKm = travelledKm.toInt())
          Log.d("Cancelled form details",cancelledFormDetails.toString())

          customViewModel.postCancelledCall(cancelledFormDetails){
            if(it){ customViewModel.getAllocatedAndRevisitCalls(appState.profileDetails.PlumberID.toInt(),language){
              successMessage.value ="Complaint Cancelled successfully"
              showSuccessDialog.value = true
              if(it){ navController.navigate("dashboard") } }
            }else{
              Toast.makeText(context,context.getString(R.string.request_unsucsessful), Toast.LENGTH_SHORT).show()
            }
          }
        }
      }
    }

  }

  //IF NEXT BUTTON CLICKED MEANS VISIT STATUS = CLOSED
  //WE HAVE NOT ADDED IMAGE FILES HERE BECAUSE WE HAVE IT IN OTHER APP STATE
  if(nextButtonClicked.value){
    if(travelledKm.isNotEmpty() && travelledKm.toInt() > 0){
      customViewModel.onServiceCallWorkDetailsEdit(productChange, selectedDefectCode, selectedRepairCode, selectedVisitStatus, remarks, travelledKm)
    }else{
      nextButtonClicked.value =false
      navigateToForm2.value = false
      alertMessage.value = "Add travelled KM and it can't be ZERO"
      showAlertMessage = true
    }
    if(travelledKm.isEmpty() || travelledKm.toInt() <= 0){
      nextButtonClicked.value =false
      navigateToForm2.value = false
      alertMessage.value = "Add travelled KM and it can't be ZERO"
      showAlertMessage = true
    }else{
      navigateToForm2.value = true
    }

  }
  if(showAlertMessage){
    if(alertMessage.value.isNotEmpty()){
      ShowAlertDialog(message = alertMessage.value, context = context, onDismiss = { showAlertMessage = false })
    }
  }
  Column(
    modifier = Modifier
      .fillMaxWidth(0.9f)
      .shadow(elevation = 10.dp, RoundedCornerShape(5.dp))
      .background(Color.White)
      .padding(7.dp, 0.dp),
  ) {
    Column(modifier = Modifier.fillMaxWidth()
    ) {
      Text(text = stringResource(R.string.work_details).toUpperCase(), Modifier.padding(0.dp, 5.dp), Blue700, fontWeight = FontWeight.W700)
    }
    Spacer(modifier = Modifier.height(10.dp))
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.model_change).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Row(modifier = Modifier.height(40.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        BasicTextField(
          modifier = Modifier
            .clip(RoundedCornerShape(50.dp))
            .border(1.dp, Grey700, RoundedCornerShape(50.dp))
            .padding(10.dp)
            .background(Color.White, MaterialTheme.shapes.small)
            .fillMaxWidth(),
          value = productChange,
          onValueChange = { productChange = it },
          singleLine = true,
          cursorBrush = SolidColor(Color.Gray),
          textStyle = LocalTextStyle.current.copy(
            color = Color.Black,
            fontSize = 13.sp,
            background = Color.White
          ),
        )
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    //    Dialog Row
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.defect_code).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Row(modifier = Modifier.clickable { onDropDownArrowClicked("DEFECT CODE") }, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        val text = selectedDefectCode.takeIf { it.isNotEmpty() }?.toUpperCase() ?: "-SELECT-"
        Text(text = text, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
        Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "drop down arrow",tint = Color.Black)
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    //    Dialog Row
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.repair_code).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Row(modifier = Modifier.clickable { onDropDownArrowClicked("REPAIR CODE") }, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        val text = selectedRepairCode.takeIf { it.isNotEmpty() }?.toUpperCase() ?: "-SELECT-"
        Text(text =text, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
        Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "drop down arrow",tint = Color.Black)
      }
    }

    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    //    Dialog Row
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.visit_status).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Row(modifier = Modifier.clickable { onDropDownArrowClicked("VISIT STATUS", listOf("Closed","Revisit","Cancelled")) }, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        val text = selectedVisitStatus.takeIf { it.isNotEmpty() }?.toUpperCase() ?: "-SELECT-"
        Text(text = text, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91,166,224)),fontWeight = FontWeight.W700,fontSize = 12.sp)
        Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "drop down arrow",tint = Color.Black)
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.remarks).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Row(modifier = Modifier.height(40.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        BasicTextField(
          modifier = Modifier
            .clip(RoundedCornerShape(50.dp))
            .border(1.dp, Grey700, RoundedCornerShape(50.dp))
            .padding(10.dp)
            .background(Color.White, MaterialTheme.shapes.small)
            .fillMaxWidth(),
          value = remarks,
          onValueChange = { remarks = it },
          singleLine = true,
          cursorBrush = SolidColor(Grey900),
          textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 13.sp),
        )
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.travelled_km).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp,0.dp), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
      Row(modifier = Modifier.height(40.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        BasicTextField(
          modifier = Modifier
            .clip(RoundedCornerShape(50.dp))
            .border(1.dp, Grey700, RoundedCornerShape(50.dp))
            .padding(10.dp)
            .background(Color.White, MaterialTheme.shapes.small)
            .fillMaxWidth(),
          value = travelledKm, onValueChange = {newValue ->
            if (newValue.matches("^[0-9]+\$".toRegex()) || newValue.isEmpty()) {
              travelledKm = newValue
            }
                                               }, singleLine = true, textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 14.sp,),
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        )
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
    ) {
      Button(onClick = { showBottomSheet.value = true }, colors = ButtonDefaults.buttonColors(Blue700)
      ) {
        Row(verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(imageVector = Icons.Default.PhotoCamera, contentDescription = "Camera", tint = Color.White)
          Spacer(modifier = Modifier.width(20.dp))
          Text(text = stringResource(R.string.upload_product_details).toUpperCase(), color = Color.White)
        }
      }
    }
    if(appState.productDetailsSelectedImageUris.isNotEmpty()||appState.productDetailsSelectedVideoUris.isNotEmpty()){
      Spacer(modifier = Modifier.height(5.dp))
      LazyRow {
        items(appState.productDetailsSelectedImageUris) { uri ->
          // Determine media type based on URI
          val mimeType = context.contentResolver.getType(uri)

          Box(
            modifier = Modifier
              .size(100.dp)
              .clickable {
                when {
                  mimeType?.startsWith("image/") == true -> {
                    showImagePreview(uri) // Show image preview as before
                  }
                  mimeType?.startsWith("video/") == true -> {
                    Uri.parse(uri.toString()).openVideoPlayer(context) // Open video player
                  }
                  mimeType == "application/pdf" -> {
                    Uri.parse(uri.toString()).openPdfViewer(context) // Open PDF viewer
                  }
                }
              }
          ) {
            when {
              mimeType?.startsWith("image/") == true -> {
                // Display image preview
                AsyncImage(
                  model = uri,
                  contentDescription = null,
                  modifier = Modifier.fillMaxSize(),
                  contentScale = ContentScale.Crop
                )
              }
              mimeType?.startsWith("video/") == true -> {
                // Display video icon overlay
                Image(
                  painter = painterResource(id = R.drawable.video_icon),
                  contentDescription = null,
                  modifier = Modifier.fillMaxSize().align(Alignment.Center),
                )
              }
              mimeType == "application/pdf" -> {
                // Display PDF icon overlay
                Image(
                  painter = painterResource(id = R.drawable.pdf_icon),
                  contentDescription = null,
                  modifier = Modifier.fillMaxSize().align(Alignment.Center),
                )
              }
            }
            AsyncImage(model = uri, contentDescription = null, modifier = Modifier.size(100.dp), contentScale = ContentScale.Crop)
            Box(modifier = Modifier
              .padding(75.dp, 0.dp, 0.dp, 0.dp)
              .fillMaxWidth()
              .clickable { removeImageFromSelectedImages(uri) }
            ) {
              Icon(imageVector = Icons.Filled.Cancel, contentDescription = null, tint = Color.White)
            }

            // Cancel icon to remove item
            Box(
              modifier = Modifier
                .padding(75.dp, 0.dp, 0.dp, 0.dp)
                .fillMaxWidth()
                .clickable { removeImageFromSelectedImages(uri) }
            ) {
              Icon(
                imageVector = Icons.Filled.Cancel,
                contentDescription = null,
                tint = Color.Black
              )
            }
          }

          Spacer(modifier = Modifier.width(10.dp))
        }
      }
      if(appState.productDetailsSelectedVideoUris.isNotEmpty()){
        Spacer(modifier = Modifier.height(10.dp))
        LazyRow(){
          items(appState.productDetailsSelectedVideoUris){ uri ->
            val isValidVideoUri = isVideoUriValid(context, uri)
            if (isValidVideoUri) {
              Box(modifier = Modifier
                .clickable { uri.openVideoPlayer(context) }
                .background(Color.Black)
              ) {
                Image(painter = painterResource(id = R.drawable.play_icon), contentDescription = null, modifier = Modifier
                  .size(100.dp)
                  .padding(20.dp), contentScale = ContentScale.Crop)
                Box(modifier = Modifier
                  .padding(75.dp, 0.dp, 0.dp, 0.dp)
                  .fillMaxWidth()
                  .clickable { removeVideoFromSelectedVideos(uri) }
                ) {
                  Icon(imageVector = Icons.Filled.Cancel, contentDescription = null, tint = Color.White)
                }
              }
            }

            Spacer(modifier = Modifier.width(10.dp))
          }
        }
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
  }
}

fun isVideoUriValid(context: Context, videoUri: Uri?): Boolean {
  if (videoUri == null) {
    return false
  }
  val cursor = context.contentResolver.query(videoUri, null, null, null, null)
  val isValid = cursor != null && cursor.moveToFirst()
  cursor?.close()
  return isValid
}