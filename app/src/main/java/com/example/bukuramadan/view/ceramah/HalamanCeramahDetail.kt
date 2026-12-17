package com.example.bukuramadan.view.ceramah

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.bukuramadan.R
import com.example.bukuramadan.modeldata.Ceramah
import com.example.bukuramadan.ui.theme.AbuMuda
import com.example.bukuramadan.ui.theme.GarisAbu
import com.example.bukuramadan.ui.theme.Merah
import com.example.bukuramadan.util.Konfig
import com.example.bukuramadan.util.Tanggal
import com.example.bukuramadan.view.komponen.BarisJudul
import com.example.bukuramadan.view.komponen.DialogHapus
import com.example.bukuramadan.viewmodel.PenyediaViewModel
import com.example.bukuramadan.viewmodel.ceramah.CeramahDetailViewModel

@Composable
fun HalamanCeramahDetail(
    onKembali: () -> Unit,
    onTambah: () -> Unit,
    onEdit: (Int) -> Unit,
    onKeLogin: () -> Unit,
    viewModel: CeramahDetailViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val s = viewModel.uiState

    LaunchedEffect(Unit) { viewModel.muat() }
    LaunchedEffect(s.terhapus) { if (s.terhapus) onKembali() }
    LaunchedEffect(s.sesiHabis) { if (s.sesiHabis) onKeLogin() }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        BarisJudul(stringResource(R.string.title_detail_ceramah), onKembali)
        Spacer(Modifier.height(12.dp))

        val ceramah = s.ceramah
        when {
            ceramah != null -> IsiDetail(
                ceramah = ceramah,
                onTambah = onTambah,
                onEdit = { onEdit(ceramah.idCeramah) },
                onHapus = { viewModel.tampilDialogHapus(true) }
            )
            s.error != null -> Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(s.error, color = MaterialTheme.colorScheme.error)
                Spacer(Modifier.height(8.dp))
                Button(onClick = viewModel::muat) {
                    Text(stringResource(R.string.btn_coba_lagi))
                }
            }
            else -> Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
    }

    if (s.dialogHapus) {
        DialogHapus(
            onKonfirmasi = viewModel::hapus,
            onBatal = { viewModel.tampilDialogHapus(false) }
        )
    }
}

@Composable
private fun IsiDetail(
    ceramah: Ceramah,
    onTambah: () -> Unit,
    onEdit: () -> Unit,
    onHapus: () -> Unit
) {
    val fotoUrl = Konfig.urlFile(ceramah.fotoBukti)

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = AbuMuda),
        border = BorderStroke(1.dp, GarisAbu),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(start = 16.dp, top = 8.dp, end = 8.dp, bottom = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, GarisAbu)
                ) {
                    Text(
                        text = ceramah.jenisCeramah,
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Spacer(Modifier.weight(1f))
                IconButton(onClick = onTambah) {
                    Icon(Icons.Default.Add, contentDescription = stringResource(R.string.desc_tambah))
                }
                IconButton(onClick = onEdit) {
                    Icon(Icons.Default.Edit, contentDescription = stringResource(R.string.desc_edit))
                }
                IconButton(onClick = onHapus) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = stringResource(R.string.desc_hapus),
                        tint = Merah
                    )
                }
            }
            Text(
                text = Tanggal.lengkap(ceramah.tanggal),
                style = MaterialTheme.typography.labelMedium
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = ceramah.judul,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(end = 8.dp)
            )
            Spacer(Modifier.height(4.dp))
            ceramah.namaPenceramah?.takeIf { it.isNotBlank() }?.let {
                Text(stringResource(R.string.info_penceramah, it), style = MaterialTheme.typography.bodySmall)
            }
            ceramah.namaImam?.takeIf { it.isNotBlank() }?.let {
                Text(stringResource(R.string.info_imam, it), style = MaterialTheme.typography.bodySmall)
            }
            ceramah.namaMasjid?.takeIf { it.isNotBlank() }?.let {
                Text(stringResource(R.string.info_masjid, it), style = MaterialTheme.typography.bodySmall)
            }
            ceramah.ringkasan?.takeIf { it.isNotBlank() }?.let {
                Spacer(Modifier.height(12.dp))
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(end = 8.dp)
                )
            }
            if (fotoUrl != null) {
                Spacer(Modifier.height(12.dp))
                Text(
                    text = stringResource(R.string.label_foto_bukti),
                    style = MaterialTheme.typography.labelMedium
                )
                Spacer(Modifier.height(4.dp))
                AsyncImage(
                    model = fotoUrl,
                    contentDescription = stringResource(R.string.label_foto_bukti),
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 8.dp)
                )
            }
        }
    }
}