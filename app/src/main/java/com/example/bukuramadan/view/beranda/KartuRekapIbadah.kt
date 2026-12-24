package com.example.bukuramadan.view.beranda

import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.bukuramadan.R
import com.example.bukuramadan.ui.theme.GarisAbu
import com.example.bukuramadan.view.komponen.PemilihFoto
import com.example.bukuramadan.view.komponen.TombolUtama
import androidx.compose.material3.TextButton
@Composable
fun KartuRekapIbadah(
    fotoUrl: String?,
    sedangUnggah: Boolean,
    errorUnggah: String?,
    onFotoDipilih: (Uri) -> Unit,
    onPratinjau: () -> Unit,
    onEkspor: () -> Unit,
    onBagikan: () -> Unit,
    modifier: Modifier = Modifier
) {
    val fotoSiap = fotoUrl != null && !sedangUnggah
    val bentukTombol = RoundedCornerShape(50)

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, GarisAbu),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                text = stringResource(R.string.title_rekap_ibadah),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.desc_rekap_ibadah),
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(Modifier.height(12.dp))

            TombolUtama(
                teks = stringResource(R.string.btn_pratinjau),
                onClick = onPratinjau,
                enabled = fotoSiap
            )
            Spacer(Modifier.height(12.dp))

            PemilihFoto(
                fotoBaru = null,
                fotoUrl = fotoUrl,
                onFotoDipilih = onFotoDipilih,
                judulKosong = stringResource(R.string.msg_foto_ortu_kosong)
            )

            if (sedangUnggah) {
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(Modifier.fillMaxWidth())
                Text(
                    text = stringResource(R.string.msg_mengunggah),
                    style = MaterialTheme.typography.bodySmall
                )
            }
            errorUnggah?.let {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
            if (fotoUrl == null && !sedangUnggah) {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = stringResource(R.string.msg_foto_ortu_wajib),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(
                    onClick = onEkspor,
                    enabled = fotoSiap,
                    shape = bentukTombol,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.PictureAsPdf, contentDescription = null, Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(stringResource(R.string.btn_ekspor_pdf))
                }
                OutlinedButton(
                    onClick = onBagikan,
                    enabled = fotoSiap,
                    shape = bentukTombol,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(stringResource(R.string.btn_bagikan))
                }
            }
        }
    }
}