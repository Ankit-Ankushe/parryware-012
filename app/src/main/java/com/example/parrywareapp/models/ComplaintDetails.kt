package com.example.parrywareapp.models

data class DetailedComplaint(
  val ComplaintNo: String = "",
  val CustomerName: String = "",
  val CustomerID: String = "",
  val cccid: String = "",
  val Mobile: String = "",
  val PromoCode: String = "",
  val TelephoneNo: String = "",
  val HouseNo: String = "",
  val StreetName: String = "",
  val Area: String = "",
  val City: String = "",
  val State: String = "",
  val Pincode: String = "",
  val LandMark: String = "",
  val ComplaintDate: String = "",
  val Status: String = "",
  val MemberName: String = "",
  val ComplaintNature: String = "",
  val PurchaseDetails: String = "",
  val PurchaseDate: String = "",
  val DateofPurchase: String = "",
  val WarrantyStatus: String = "",
  val NoofProducts: String = "",
  val BrandType: String = "",
  val ComplaintID: String = "",
  val Customer_Latitude:String= "",
  val Customer_Longitude:String= "",
)

data class ReplacementProduct(
  val Message: String = ""
)

data class ProductCategoryDetail(
  val Message: String = ""
)

data class CallImage(
  val Message: String = ""
)

data class CallImageCrmBill(
  val ComplaintId: String = "",
  val ImageType: String = "",
  val ImageName: String = ""
)

data class OldCallHistory(
  val VisitDate: String = "",
  val VisitStatus: String = "",
  val AllocatedDate: String = "",
  val Observation: String = ""
)

data class ComplaintDetails(
  val status: Int = 0,
  val Complaint: List<DetailedComplaint> = emptyList(),
  val ReplacementProducts: List<ReplacementProduct> = emptyList(),
  val ProductCategoryDetails: List<ProductCategoryDetail> = emptyList(),
  val CallImagesApp: List<CallImage> = emptyList(),
  val CallImagesAppVideo: List<CallImage> = emptyList(),
  val CallImagesCrm: List<CallImage> = emptyList(),
  val CallImagesCrmVideos: List<CallImage> = emptyList(),
  val CallImagesCrmBill: List<CallImage> = emptyList(),
  val CallImagesCrmOldBill: List<CallImageCrmBill> = emptyList(),
  val CallHistory: List<Any> = emptyList(),
  val OldCallHistory: List<OldCallHistory> = emptyList()
)

