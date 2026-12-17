package com.example.bukuramadan.view.komponen

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.bukuramadan.R
import com.example.bukuramadan.ui.theme.AbuMuda
import com.example.bukuramadan.util.KameraGaleri

@Composable
fun PemilihFoto(
    fotoBaru: Uri?,
    fotoUrl: String?,
    onFotoDipilih: (Uri) -> Unit,
    modifier: Modifier = Modifier,
    judulKosong: String? = null
) {
    val context = LocalContext.current
    var tampilPilihan by remember { mutableStateOf(false) }

    var uriKamera by rememberSaveable { mutableStateOf<Uri?>(null) }

    val galeri = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri -> if (uri != null) onFotoDipilih(uri) }

    val kamera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { sukses ->
        val uri = uriKamera
        if (sukses && uri != null) onFotoDipilih(uri)
    }

    val model: Any? = fotoBaru ?: fotoUrl
    val bentuk = RoundedCornerShape(16.dp)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 120.dp)
            .clip(bentuk)
            .background(AbuMuda)
            .drawBehind {
                drawRoundRect(
                    color = Color(0xFF9AA39E),
                    cornerRadius = CornerRadius(16.dp.toPx()),
                    style = Stroke(
                        width = 1.5.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 10f))
                    )
                )
            }
            .clickable { tampilPilihan = true },
        contentAlignment = Alignment.Center
    ) {
        if (model != null) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                AsyncImage(
                    model = model,
                    contentDescription = stringResource(R.string.label_foto_bukti),
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                )
                Text(
                    text = stringResource(R.string.msg_ganti_foto),
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(vertical = 6.dp)
                )
            }
        } else {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = judulKosong ?: stringResource(R.string.msg_belum_ada_foto),
                )
                Text(
                    text = stringResource(R.string.msg_ambil_atau_pilih),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }

    if (tampilPilihan) {
        AlertDialog(
            onDismissRequest = { tampilPilihan = false },
            title = { Text(stringResource(R.string.dialog_foto_title)) },
            confirmButton = {
                TextButton(onClick = {
                    tampilPilihan = false
                    val uri = KameraGaleri.buatUriKamera(context)
                    uriKamera = uri
                    kamera.launch(uri)
                }) { Text(stringResource(R.string.btn_ambil_foto)) }
            },
            dismissButton = {
                TextButton(onClick = {
                    tampilPilihan = false
                    galeri.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )
                }) { Text(stringResource(R.string.btn_pilih_galeri)) }
            }
        )
    }
}