package com.technician.parrywareapp.ui.components.dialogs

import android.app.AlertDialog
import android.content.Context
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowRight
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.technician.parrywareapp.R

@Composable
fun ShowSuccessDialog(message: String, context: Context, onDismiss: () -> Unit, title: String? = null){

  val newMessage = when (message) {
    "Complaint added to revisit successfully" -> stringResource(id = R.string.complaint_added_to_revisit)
    "Complaint Cancelled successfully" -> stringResource(id = R.string.complaint_cancelled)
    "Complaint rescheduled successfully" -> stringResource(id = R.string.complaint_rescheduled)
    "Complaint closed successfully" -> stringResource(id = R.string.complaint_closed)
    else -> message
    }
    AlertDialog.Builder(context)
    .setTitle(title?: stringResource(id = R.string.success))
    .setMessage(newMessage)
    .setPositiveButton(stringResource(id = R.string.ok)) { dialog, which ->
      onDismiss()
      dialog.dismiss()
    }
    .setCancelable(false)
    .show()
}
