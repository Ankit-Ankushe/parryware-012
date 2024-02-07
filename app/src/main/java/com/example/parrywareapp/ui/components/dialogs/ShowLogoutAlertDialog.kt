package com.example.parrywareapp.ui.components.dialogs

import android.app.AlertDialog
import android.content.Context
import androidx.compose.runtime.Composable

@Composable
fun ShowLogoutAlertDialog(
  context: Context,
  onYes: () -> Unit,
  onDismiss: () -> Unit,
  onNo: () -> Unit
){

  AlertDialog.Builder(context)
    .setTitle("ALERT")
    .setMessage("Do you want to Logout?")
    .setPositiveButton("YES") { dialog, which ->
      onYes()
      onDismiss()
      dialog.dismiss()
    }
    .setNegativeButton("NO") { dialog, which ->
      // Perform action for "No" button
      onDismiss()
      onNo()
      dialog.dismiss()
    }
    .setCancelable(false)
    .show()
}