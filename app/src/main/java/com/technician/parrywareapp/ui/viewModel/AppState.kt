package com.technician.parrywareapp.ui.viewModel

import android.location.Location
import android.net.Uri
import com.technician.parrywareapp.models.*
import com.technician.parrywareapp.models.ProductCategoryDetails
import com.technician.parrywareapp.models.apiResponse.*

data class AppState(
  val productCategories: List<ProductCategory> = listOf(),
  val mobileNo: Long = 0,
  val mobileNoValidation: Boolean = false,
  val mobileNoValidationMessage: String = "",
  val OTP: String = "",
  val otpValidationMessage:String= "",
  val profileDetails:Plumber = Plumber(),
  val allocatedCalls: List<Call> = listOf(),
  val revisitCalls:List<Call> = listOf(),
  val showLoader:Boolean = true,
  val language: String = "en",
  val pfrComplaint: List<HistoryCall> = listOf(),
  val wcCnComplaint: List<HistoryCall> = listOf(),
  val closedComplaint: List<HistoryCall> = listOf(),
  val selectedCall: Call = Call(),
  val defectCodes: List<Defect> = listOf(),
  val repairCodes: List<Repair> = listOf(),
  val purchaseDetailsSelectedImageUris: List<Uri> = listOf(),
  val productDetailsSelectedImageUris: List<Uri> = listOf(),
  val productDetailsSelectedVideoUris: List<Uri> = listOf(),
  val productCategoryDetails: ProductCategoryDetails = ProductCategoryDetails(),
  val complaintDetails: FetchComplaintDetailsApiResponse = FetchComplaintDetailsApiResponse(),
  val serviceCallWorkDetails: ServiceCallWorkDetails = ServiceCallWorkDetails(),
  val serviceCallVisitDetails: ServiceCallVisitDetails = ServiceCallVisitDetails(),
  val userCurrentLocation: Location? = null,
  val customerLat: String = "",
  val customerLong: String = "",
  val selectedHistoryCallDetails: FetchClosedComplaintDetailsApiResponse = FetchClosedComplaintDetailsApiResponse(),
  val customerCallHistory : CustomerCallHistoryItem = CustomerCallHistoryItem()
)
