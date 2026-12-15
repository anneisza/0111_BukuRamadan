package com.example.bukuramadan.view.komponen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.bukuramadan.R

@Composable
fun KolomTeks(
    label: String,
    nilai: String,
    onNilaiBerubah: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String? = null,
    errorRes: Int? = null,
    tipeKeyboard: KeyboardType = KeyboardType.Text,
    sandi: Boolean = false
) {
    var tampilSandi by remember { mutableStateOf(false) }

    val ikonSandi: (@Composable () -> Unit)? = if (sandi) {
        {
            IconButton(onClick = { tampilSandi = !tampilSandi }) {
                Icon(
                    imageVector = if (tampilSandi) Icons.Default.VisibilityOff
                    else Icons.Default.Visibility,
                    contentDescription = stringResource(
                        if (tampilSandi) R.string.desc_sembunyi_sandi
                        else R.string.desc_tampil_sandi
                    )
                )
            }
        }
    } else null

    Column(modifier) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        OutlinedTextField(
            value = nilai,
            onValueChange = onNilaiBerubah,
            placeholder = placeholder?.let { { Text(it) } },
            isError = errorRes != null,
            supportingText = errorRes?.let { { Text(stringResource(it)) } },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            visualTransformation = if (sandi && !tampilSandi) PasswordVisualTransformation()
            else VisualTransformation.None,
            keyboardOptions = KeyboardOptions(
                keyboardType = if (sandi) KeyboardType.Password else tipeKeyboard
            ),
            trailingIcon = ikonSandi,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
