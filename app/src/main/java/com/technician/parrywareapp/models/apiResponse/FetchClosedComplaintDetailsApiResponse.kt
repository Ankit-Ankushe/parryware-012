package com.technician.parrywareapp.models.apiResponse


data class FetchClosedComplaintDetailsApiResponse(
  val status: Int = 0,
  val Complaint: List<HistoryComplaintDetails> = listOf(),
  val CallHistory : List<CallHistory> = listOf(),
  val ReplacementProducts: List<ReplacementProduct> = listOf(),
  val ProductCategoryDetails: List<ProductCategoryDetails> = listOf(),
  val CallImagesApp: List<CallImage> = listOf(),
  val CallImagesAppVideo: List<CallImage> = listOf(),
  val CallImagesCrm: List<CallImage> = listOf(),
  val CallImagesCrmVideos: List<CallImage> = listOf(),
  val CallImagesCrmBill: List<CallImage> = listOf(),
  val CallImagesCrmOldBill: List<CallImageCrmOldBill> = listOf(),
  val CallImagesWP: List<CallImage> = listOf(),
  val OldCallHistory : List<CallHistory> = listOf(),
)
data class HistoryComplaintDetails(
  val ComplaintNo: String,
  val CustomerName: String,
  val CustomerID: String,
  val cccid: String,
  val Mobile: String,
  val PromoCode: String,
  val TelephoneNo: String,
  val HouseNo: String,
  val StreetName: String,
  val Area: String,
  val City: String,
  val State: String,
  val Pincode: String,
  val LandMark: String,
  val ComplaintDate: String,
  val Status: String,
  val MemberName: String,
  val ComplaintNature: String,
  val PurchaseDetails: String,
  val PurchaseDate: String,
  val DateofPurchase: String,
  val WarrantyStatus: String,
  val NoofProducts: String,
  val BrandType: String,
  val ComplaintID: String,
  val TravelledKM : String,
  val StandardExemption:String
)

data class OldCallHistory(
  val VisitDate: String = "",
  val VisitStatus: String = "",
  val AllocatedDate: String = "",
  val Observation: String = ""
)
data class CallHistory(
  val VisitDate: String,
  val visitremarks: String,
  val PurchaseDetails: String,
  val replacement: String,
  val visitstatus: String,
  val enddate: String,
  val revisitdate: String,
  val LabourBillNo: String,
  val LabourBillAmt: String,
  val ProductsBillNo: String,
  val ProductsBillAmt: String,
  val SparesBillNo: String,
  val SparesBillAmt: String,
  val CCExpensesBillNo: String,
  val CCExpensesAmt: String,
  val OthersBillNo: String,
  val OthersBillAmt: String,
  val defectname: String,
  val repairname: String
)
data class ProductCategoryDetails(
  val Message: String,
  val ProductCategoryName: String,
  val Qty: String,
  val Remarks: String
)