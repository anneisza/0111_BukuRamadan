package com.example.bukuramadan.view.komponen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.bukuramadan.ui.theme.GarisAbu

@Composable
fun KolomDropdown(
    nilai: String,
    opsi: List<String>,
    onPilih: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier
) {
    var terbuka by remember { mutableStateOf(false) }

    Box(modifier) {
        OutlinedButton(
            onClick = { terbuka = true },
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, GarisAbu),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Text(
                text = nilai.ifBlank { placeholder },
                color = if (nilai.isBlank()) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Icon(Icons.Default.ArrowDropDown, contentDescription = null)
        }
        DropdownMenu(expanded = terbuka, onDismissRequest = { terbuka = false }) {
            opsi.forEach { o ->
                DropdownMenuItem(
                    text = { Text(o) },
                    onClick = {
                        onPilih(o)
                        terbuka = false
                    }
                )
            }
        }
    }
}