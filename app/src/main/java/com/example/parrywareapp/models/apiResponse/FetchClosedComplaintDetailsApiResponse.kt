package com.example.parrywareapp.models.apiResponse


data class FetchClosedComplaintDetailsApiResponse(
  val status: Int = 0,
  val Complaint: List<HistoryComplaintDetails> = listOf(),
  val ReplacementProducts: List<ReplacementProduct> = listOf(),
  val CallImagesApp: List<ReplacementProduct> = listOf(),
  val CallImagesAppVideo: List<ReplacementProduct> = listOf(),
  val CallImagesCrm: List<ReplacementProduct> = listOf(),
  val CallImagesCrmBill: List<ReplacementProduct> = listOf(),
  val CallImagesCrmOldBill: List<CallImagesCrmOldBill> = listOf(),
  val CallImagesCrmVideos: List<ReplacementProduct> = listOf(),
  val CallHistory : List<ReplacementProduct> = listOf(),
  val OldCallHistory : List<OldCallHistory> = listOf(),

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
  val ComplaintID: String
)

data class CallImagesCrmOldBill(
  val ComplaintId: String,
  val ImageType: String,
  val ImageName: String
)
data class OldCallHistory(
  val VisitDate: String = "",
  val VisitStatus: String = "",
  val AllocatedDate: String = "",
  val Observation: String = ""
)

