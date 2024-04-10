package com.technician.parrywareapp.models

import com.technician.parrywareapp.models.apiResponse.*


data class ComplaintDetails(
  val status: Int = 0,
  val Complaint: List<DetailedComplaint> = emptyList(),
  val ReplacementProducts: List<ReplacementProduct> = emptyList(),
  val CallImagesApp: List<CallImage> = emptyList(),
  val CallImagesAppVideo: List<CallImage> = emptyList(),
  val CallImagesCrm: List<CallImage> = emptyList(),
  val CallImagesCrmVideos: List<CallImage> = emptyList(),
  val CallImagesCrmBill: List<CallImage> = emptyList(),
  val CallImagesCrmOldBill: List<CallImageCrmOldBill> = emptyList(),
  val CallImagesWP : List<CallImage> = emptyList()
)

