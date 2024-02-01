package com.example.parrywareapp.models.apiResponse

import com.example.parrywareapp.models.Defect
import com.example.parrywareapp.models.Repair

data class FetchDefectAndRepairCodesApiResponse(
  val Status: Int,
  val Masters: List<Master>
)
data class Master(
  val Defects: List<Defect>,
  val Repairs: List<Repair>
)