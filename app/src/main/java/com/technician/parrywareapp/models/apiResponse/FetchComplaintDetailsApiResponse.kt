package com.technician.parrywareapp.models.apiResponse

import com.technician.parrywareapp.models.*

data class FetchComplaintDetailsApiResponse(
  val status: Int =0,
  val Complaint: List<DetailedComplaint> = emptyList(),
  val ReplacementProducts: List<ReplacementProduct> = emptyList(),
  val CallImagesApp: List<CallImage> = emptyList(),
  val CallImagesAppVideo: List<CallImage> = emptyList(),
  val CallImagesCrm: List<CallImage> = emptyList(),
  val CallImagesCrmBill: List<CallImage> = emptyList(),
  val CallImagesCrmOldBill: List<CallImageCrmOldBill> = emptyList(),
  val CallImagesCrmVideos: List<CallImage> = emptyList(),
  val CallImagesWP: List<CallImage> = emptyList()
)

data class DetailedComplaint(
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
  val Customer_Location_Flag: String,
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

data class ReplacementProduct(
  val Message: String
)

data class CallImage(
  val Message: String,
  val ImageName: String,
  val ImageURL: String
)
data class CallImageCrmOldBill(
  val Message: String,
  val ComplaintId: String,
  val ImageType: String,
  val ImageName: String,
  val ImageURL: String
)

