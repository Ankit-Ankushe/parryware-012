package com.technician.parrywareapp.ui.screens

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.technician.parrywareapp.ui.components.HistoryComplaintDetails
import com.technician.parrywareapp.ui.components.historyServiceDetails.ProductCategoryDetailsHistory
import com.technician.parrywareapp.ui.components.historyServiceDetails.UploadProductDetails
import com.technician.parrywareapp.ui.components.historyServiceDetails.VisitDetailsHistory
import com.technician.parrywareapp.ui.components.serviceCallForm1.*
import com.technician.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun ServiceDetails(
    customViewModel: CustomViewModel,
    navHostController: NavHostController,
    context: Context
){
    val appState by customViewModel._stateFlow.collectAsState()
    val selectedCallDetails = appState.selectedHistoryCallDetails
    //OLD BILLS CRM
    val oldBills = if(selectedCallDetails.CallImagesCrmOldBill[0].Message.isNullOrEmpty()){
        selectedCallDetails.CallImagesCrmOldBill
    }else{
        emptyList()
    }
    //BILL DETAILS CRM FILES
    val oldBillsCrm = if(selectedCallDetails.CallImagesCrm[0].Message.isNullOrEmpty()){selectedCallDetails.CallImagesCrm}else{
        emptyList()
    } +if(selectedCallDetails.CallImagesCrmBill[0].Message.isNullOrEmpty()){selectedCallDetails.CallImagesCrmBill}else{
        emptyList()}  + if(selectedCallDetails.CallImagesCrmVideos[0].Message.isNullOrEmpty()){
        selectedCallDetails.CallImagesCrmVideos
    }else{
        emptyList()
    }
    //WARRANTY PORTAL FILES
    val warrantyPortalBills = if(selectedCallDetails.CallImagesWP[0].Message.isNullOrEmpty()){
        selectedCallDetails.CallImagesWP
    }else{
        emptyList()
    }
    //UPLOAD PRODUCT DETAILS
    val uploadProductBills = if(selectedCallDetails.CallImagesApp[0].Message.isNullOrEmpty()){selectedCallDetails.CallImagesApp}else{
        emptyList()} +if(selectedCallDetails.CallImagesAppVideo[0].Message.isNullOrEmpty()){selectedCallDetails.CallImagesAppVideo}else{
        emptyList()}
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(15.dp))
        HistoryComplaintDetails(customViewModel)
        Spacer(modifier = Modifier.height(20.dp))
        ReplacementDetails(customViewModel)
        Spacer(modifier = Modifier.height(20.dp))
        ProductCategoryDetailsHistory(customViewModel)
        Spacer(modifier = Modifier.height(20.dp))
        UploadProductDetails(customViewModel,context,uploadProductBills)
        Spacer(modifier = Modifier.height(20.dp))
        BillDetails(customViewModel,context,oldBillsCrm)
        Spacer(modifier = Modifier.height(20.dp))
        OldBillsDetails(customViewModel,context,oldBills)
        Spacer(modifier = Modifier.height(20.dp))
        WarrantyPortal(customViewModel,context,warrantyPortalBills)
        Spacer(modifier = Modifier.height(20.dp))
        VisitDetailsHistory(customViewModel)
        Spacer(modifier = Modifier.height(20.dp))

    }
}