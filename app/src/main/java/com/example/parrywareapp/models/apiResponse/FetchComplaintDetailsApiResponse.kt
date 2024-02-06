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
