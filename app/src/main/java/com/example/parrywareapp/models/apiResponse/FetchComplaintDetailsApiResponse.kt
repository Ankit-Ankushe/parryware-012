package com.example.parrywareapp.models.apiResponse

import com.example.parrywareapp.models.*

data class FetchComplaintDetailsApiResponse(
  val status: Int,
  val Complaint: List<Complaint>,
  val ReplacementProducts: List<ReplacementProduct>,
  val ProductCategoryDetails: List<ProductCategoryDetail>,
  val CallImagesApp: List<CallImage>,
  val CallImagesAppVideo: List<CallImage>,
  val CallImagesCrm: List<CallImage>,
  val CallImagesCrmVideos: List<CallImage>,
  val CallImagesCrmBill: List<CallImage>,
  val CallImagesCrmOldBill: List<CallImageCrmBill>,
  val CallHistory: List<Any>,
  val OldCallHistory: List<OldCallHistory>
)
data class Complaint(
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
  val Customer_Latitude: String,
  val Customer_Longitude: String,
  val PurchaseDetails: String,
  val PurchaseDate: String,
  val DateofPurchase: String,
  val WarrantyStatus: String,
  val NoofProducts: String,
  val BrandType: String,
  val ComplaintID: String
)
