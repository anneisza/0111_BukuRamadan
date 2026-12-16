package com.example.bukuramadan.view.komponen

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.bukuramadan.R

@Composable
fun DialogHapus(onKonfirmasi: () -> Unit, onBatal: () -> Unit) {
    AlertDialog(
        onDismissRequest = onBatal,
        title = { Text(stringResource(R.string.dialog_hapus_title)) },
        text = { Text(stringResource(R.string.dialog_hapus_message)) },
        confirmButton = {
            TextButton(onClick = onKonfirmasi) {
                Text(stringResource(R.string.btn_hapus), color = MaterialTheme.colorScheme.error)
            }
        },
        dismissButton = {
            TextButton(onClick = onBatal) { Text(stringResource(R.string.btn_batal)) }
        }
    )
}