package com.tech.parrywareapp.models.apiResponse

import com.tech.parrywareapp.models.Defect
import com.tech.parrywareapp.models.Repair

data class FetchDefectAndRepairCodesApiResponse(
  val Status: Int,
  val Masters: List<Master>
)
data class Master(
  val Defects: List<Defect>,
  val Repairs: List<Repair>
)