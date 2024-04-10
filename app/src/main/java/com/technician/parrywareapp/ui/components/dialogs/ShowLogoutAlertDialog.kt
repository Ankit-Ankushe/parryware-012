package com.technician.parrywareapp.ui.components.dialogs

import android.app.AlertDialog
import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.technician.parrywareapp.R

@Composable
fun ShowLogoutAlertDialog(
  context: Context,
  onYes: () -> Unit,
  onDismiss: () -> Unit,
  onNo: () -> Unit
){

  AlertDialog.Builder(context)
    .setTitle(stringResource(id = R.string.alert))
    .setMessage(stringResource(id = R.string.want_to_logout))
    .setPositiveButton(stringResource(id = R.string.yes)) { dialog, which ->
      onYes()
      onDismiss()
      dialog.dismiss()
    }
    .setNegativeButton(stringResource(id = R.string.no)) { dialog, which ->
      // Perform action for "No" button
      onDismiss()
      onNo()
      dialog.dismiss()
    }
    .setCancelable(false)
    .show()
}