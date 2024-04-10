package com.technician.parrywareapp.models.apiResponse

import com.technician.parrywareapp.models.Defect
import com.technician.parrywareapp.models.Repair

data class FetchDefectAndRepairCodesApiResponse(
  val Status: Int,
  val Masters: List<Master>
)
data class Master(
  val Defects: List<Defect>,
  val Repairs: List<Repair>
)