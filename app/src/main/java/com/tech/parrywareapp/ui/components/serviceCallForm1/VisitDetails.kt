package com.tech.parrywareapp.ui.components.serviceCallForm1

import android.annotation.SuppressLint
import android.content.Context
import android.net.Uri
import android.os.Build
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
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.tech.parrywareapp.R
import com.tech.parrywareapp.openPdfViewer
import com.tech.parrywareapp.openVideoPlayer
import com.tech.parrywareapp.ui.components.dialogs.AlertSingleChoiceView
import com.tech.parrywareapp.ui.components.BottomSheet
import com.tech.parrywareapp.ui.components.dialogs.ImageDialog
import com.tech.parrywareapp.ui.components.dialogs.ShowAlertDialog
import com.tech.parrywareapp.ui.components.getTodaysDate
import com.tech.parrywareapp.ui.theme.Blue700
import com.tech.parrywareapp.ui.theme.DividerColor
import com.tech.parrywareapp.ui.theme.Grey700
import com.tech.parrywareapp.ui.theme.Grey900
import com.tech.parrywareapp.ui.viewModel.CustomViewModel

@RequiresApi(Build.VERSION_CODES.S)
@SuppressLint("UnrememberedMutableState")
@Composable
fun VisitDetails(
  customViewModel: CustomViewModel,
  context: Context,
  nextButtonClicked: MutableState<Boolean>,
  navigateToForm2: MutableState<Boolean>,
  function: () -> Unit,
) {
  val appState by customViewModel._stateFlow.collectAsState()
  val selectedCall = appState.complaintDetails.Complaint.firstOrNull()
  val alertMessage =  remember { mutableStateOf("") }
  var showAlertMessage = false

  var purchaseDetails by remember { mutableStateOf(appState.serviceCallVisitDetails.purchaseDetails) }
  val showSingleDialog = remember { mutableStateOf(false) }
  val showBottomSheet = remember { mutableStateOf(false) }
  val dialogTitle = remember { mutableStateOf("") }
  val dialogOptionArray = remember { mutableStateListOf<String>() }
  val (selectedBrandType, setSelectedBrandType) = remember { mutableStateOf(if (appState.serviceCallVisitDetails.brandType.isEmpty()) selectedCall?.BrandType ?: "" else appState.serviceCallVisitDetails.brandType) }
  val (selectedWarranty,setSelectedWarranty) = remember { mutableStateOf(if (appState.serviceCallVisitDetails.warrantyStatus.isEmpty()) selectedCall?.WarrantyStatus ?: "" else appState.serviceCallVisitDetails.warrantyStatus)}
  val (selectedNoOfProducts,setSelectedNoOfProducts) = remember { mutableStateOf(if (appState.serviceCallVisitDetails.noOfProducts.isEmpty()) selectedCall?.NoofProducts ?: "" else appState.serviceCallVisitDetails.noOfProducts) }
  val (selectedPreviewUri,setSelectedPreviewUri) = remember { mutableStateOf<Uri?>(null) }
  val showImageDialog = remember { mutableStateOf(false) }
  var standardExemptionremark by remember { mutableStateOf("") }

  fun onDropDownArrowClicked(title:String, optionArray: List<String>){
    showSingleDialog.value =true
    dialogTitle.value = title
    dialogOptionArray.clear()
    dialogOptionArray.addAll(optionArray)
  }
  if(showSingleDialog.value){
    Column(Modifier.fillMaxHeight(0.5f)) {
      if(dialogTitle.value == "BRAND TYPE"){
        AlertSingleChoiceView(state = showSingleDialog, title = dialogTitle.value, optionArray = dialogOptionArray, setSelectedOption = setSelectedBrandType, selectedOption = selectedBrandType)
      }else if(dialogTitle.value == "WARRANTY STATUS"){
        AlertSingleChoiceView(state = showSingleDialog, title = dialogTitle.value, optionArray = dialogOptionArray, setSelectedOption = setSelectedWarranty, selectedOption = selectedWarranty)
      }else if(dialogTitle.value == "NO OF PRODUCTS"){
        AlertSingleChoiceView(state = showSingleDialog, title = dialogTitle.value, optionArray = dialogOptionArray, setSelectedOption = setSelectedNoOfProducts, selectedOption = selectedNoOfProducts)
      }
    }
  }
  if(showBottomSheet.value){
    BottomSheet(showBottomSheet, "Purchase Details",customViewModel,context)
  }

  fun removeImageFromSelectedImages(uri: Uri) {
    val newArr :  MutableList<Uri> = mutableListOf()
    appState.purchaseDetailsSelectedImageUris.forEach {
      if(it !== uri){
        newArr.add(it)
      }
    }
    customViewModel.onImageSelected("Purchase Details", newArr)
    Toast.makeText(context,context.getString(R.string.image_removed_success), Toast.LENGTH_SHORT).show()
  }
  fun showImagePreview(uri: Uri) {
    setSelectedPreviewUri(uri)
    showImageDialog.value = true
  }
  if(showImageDialog.value){
    ImageDialog(uri = selectedPreviewUri!!, state = showImageDialog)
  }

  //IF NEXT BUTTON CLICKED MEANS VISIT STATUS = CLOSED
  //WE HAVE NOT ADDED IMAGE FILES HERE BECAUSE WE HAVE IT IN OTHER APP STATE
  if(nextButtonClicked.value){
    customViewModel.onServiceCallVisitDetailsEdit(purchaseDetails,selectedBrandType,selectedNoOfProducts,selectedWarranty,standardExemptionremark)
    if(selectedWarranty == "In Warranty" && purchaseDetails.isEmpty()){
        nextButtonClicked.value =false
        navigateToForm2.value = false
        alertMessage.value = "Add purchase details"
        showAlertMessage = true
      } else if(selectedWarranty == "Standard Exemption" && standardExemptionremark.isEmpty()){
      nextButtonClicked.value =false
      navigateToForm2.value = false
      alertMessage.value = "Add remark for standard exemption"
      showAlertMessage = true
    } else{
        navigateToForm2.value = true
        function()
      }
  }
  if(showAlertMessage){
    if(alertMessage.value.isNotEmpty()){
      ShowAlertDialog(message = alertMessage.value, context = context, onDismiss = { showAlertMessage = false })
    }
  }
  Column(modifier = Modifier
    .fillMaxWidth(0.9f)
    .shadow(elevation = 10.dp, RoundedCornerShape(5.dp))
    .background(Color.White)
    .padding(7.dp, 0.dp),
  ){
    Column(modifier = Modifier.fillMaxWidth()
    ) {
      Text(text =stringResource(R.string.visit_details).toUpperCase(), Modifier.padding(0.dp, 5.dp), Blue700, fontWeight = FontWeight.W700)
    }
    Spacer(modifier = Modifier.height(10.dp))
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.visit_date).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp, 0.dp), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Text(text = getTodaysDate(), Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91, 166, 224)), fontWeight = FontWeight.W700, fontSize = 12.sp)
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.brand_type).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp, 0.dp), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Row(modifier = Modifier.clickable { onDropDownArrowClicked("BRAND TYPE", listOf("Parryware","Roca","Johnson Pedder","Laufen/Armani")) }, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        val text = selectedBrandType.toUpperCase()
        Text(text = text, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91, 166, 224)), fontWeight = FontWeight.W700, fontSize = 12.sp)
        Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "drop down arrow",tint = Color.Black)
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.warranty_status).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp, 0.dp), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Row(modifier = Modifier.clickable { onDropDownArrowClicked("WARRANTY STATUS", listOf("In Warranty","Out Warranty","Standard Exemption")) }, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        val text = selectedWarranty.takeIf { it.isNotEmpty() }?.toUpperCase() ?: "-SELECT-"
        Text(text = text, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91, 166, 224)), fontWeight = FontWeight.W700, fontSize = 12.sp)
        Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "drop down arrow", tint = Color.Black)
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.no_of_products).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp, 0.dp), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Row(modifier = Modifier.clickable {
          val stringList = (1..20).map { it.toString() }.toList()
          onDropDownArrowClicked("NO OF PRODUCTS", stringList) }, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        val text = selectedNoOfProducts.takeIf { it.isNotEmpty() }?.toUpperCase() ?: "-SELECT-"
        Text(text =text, Modifier.fillMaxWidth(0.9f), Color(android.graphics.Color.rgb(91, 166, 224)), fontWeight = FontWeight.W700, fontSize = 12.sp)
        Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "drop down arrow", tint = Color.Black)
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = stringResource(R.string.purchase_details).toUpperCase(), Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Text(text = ":", Modifier.padding(20.dp, 0.dp), Grey900, fontWeight = FontWeight.W700, fontSize = 12.sp)
      Row(modifier = Modifier.height(40.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween
      ) {
        BasicTextField(modifier = Modifier
          .clip(RoundedCornerShape(50.dp))
          .border(1.dp, Grey700, RoundedCornerShape(50.dp))
          .padding(10.dp)
          .background(Color.White, MaterialTheme.shapes.small,)
          .fillMaxWidth(), value = purchaseDetails, onValueChange = { purchaseDetails = it }, singleLine = true, cursorBrush = SolidColor(Grey900), textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 13.sp,),)
      }
    }
    if(selectedWarranty == "Standard Exemption"){
      Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
      Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = "${stringResource(R.string.standard_exemption).toUpperCase()} ${stringResource(R.string.remarks).toUpperCase()}", Modifier.fillMaxWidth(0.4f), Grey900, fontWeight = FontWeight.W700,fontSize = 12.sp)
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
            value = standardExemptionremark,
            onValueChange = { standardExemptionremark = it },
            singleLine = true,
            cursorBrush = SolidColor(Grey900),
            textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 13.sp),
          )
        }
      }
    }
    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
    ) {
      Button(onClick = { showBottomSheet.value = true }, colors = ButtonDefaults.buttonColors(Blue700)
      ) {
        Row(verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(imageVector = Icons.Default.PhotoCamera, contentDescription = "Camera", tint = Color.White)
          Spacer(modifier = Modifier.width(20.dp))
          Text(text = stringResource(R.string.upload_purchase_details).toUpperCase(),color = Color.White)
        }
      }
    }
    if (appState.purchaseDetailsSelectedImageUris.isNotEmpty()) {
      Spacer(modifier = Modifier.height(5.dp))
      LazyRow {
        items(appState.purchaseDetailsSelectedImageUris) { uri ->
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
    }

    Divider(Modifier.padding(0.dp, 5.dp), DividerColor)
  }
}

