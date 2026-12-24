package com.example.bukuramadan.view.ceramah

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bukuramadan.R
import com.example.bukuramadan.modeldata.Ceramah
import com.example.bukuramadan.modeldata.JenisCeramah
import com.example.bukuramadan.ui.theme.AbuMuda
import com.example.bukuramadan.ui.theme.GarisAbu
import com.example.bukuramadan.ui.theme.HijauUtama
import com.example.bukuramadan.ui.theme.Merah
import com.example.bukuramadan.util.Tanggal
import com.example.bukuramadan.view.komponen.BarisChip
import com.example.bukuramadan.view.komponen.DialogHapus
import com.example.bukuramadan.view.komponen.KolomPencarian
import com.example.bukuramadan.viewmodel.PenyediaViewModel
import com.example.bukuramadan.viewmodel.ceramah.CeramahHomeViewModel

@Composable
fun HalamanCeramahHome(
    onTambah: () -> Unit,
    onDetail: (Int) -> Unit,
    onEdit: (Int) -> Unit,
    onKeLogin: () -> Unit,
    viewModel: CeramahHomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val s = viewModel.uiState

    LaunchedEffect(Unit) { viewModel.muat() }
    LaunchedEffect(s.sesiHabis) { if (s.sesiHabis) onKeLogin() }

    Box(Modifier.fillMaxSize()) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(12.dp))
            Text(
                text = stringResource(R.string.title_ceramah),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(12.dp))
            BarisChip(
                opsi = listOf("Semua") + JenisCeramah.pilihan,
                terpilih = s.jenis,
                onPilih = viewModel::onJenisChange
            )
            Spacer(Modifier.height(12.dp))
            KolomPencarian(
                nilai = s.query,
                onNilaiBerubah = viewModel::onQueryChange,
                placeholder = stringResource(R.string.hint_cari_ceramah)
            )
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = s.jenis.uppercase(),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = stringResource(R.string.jumlah_catatan, s.daftar.size),
                    style = MaterialTheme.typography.labelMedium
                )
            }
            Spacer(Modifier.height(8.dp))

            if (s.isLoading && s.daftar.isNotEmpty()) {
                LinearProgressIndicator(Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
            }

            when {
                s.error != null -> Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(s.error, color = MaterialTheme.colorScheme.error)
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = viewModel::muat) {
                        Text(stringResource(R.string.btn_coba_lagi))
                    }
                }
                s.daftar.isEmpty() && s.isLoading -> Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }
                s.daftar.isEmpty() -> Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) { Text(stringResource(R.string.msg_kosong)) }
                else -> LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 88.dp)
                ) {
                    items(s.daftar, key = { it.idCeramah }) { ceramah ->
                        KartuCeramah(
                            ceramah = ceramah,
                            onClick = { onDetail(ceramah.idCeramah) },
                            onEdit = { onEdit(ceramah.idCeramah) },
                            onHapus = { viewModel.mintaHapus(ceramah.idCeramah) }
                        )
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = onTambah,
            containerColor = HijauUtama,
            contentColor = Color.White,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = stringResource(R.string.desc_tambah))
        }
    }

    if (s.idHapus != null) {
        DialogHapus(
            onKonfirmasi = viewModel::konfirmasiHapus,
            onBatal = viewModel::batalHapus
        )
    }
}

@Composable
private fun KartuCeramah(
    ceramah: Ceramah,
    onClick: () -> Unit,
    onEdit: () -> Unit,
    onHapus: () -> Unit
) {
    val info = listOfNotNull(
        ceramah.namaPenceramah?.takeIf { it.isNotBlank() }
            ?.let { stringResource(R.string.info_penceramah, it) },
        ceramah.namaMasjid?.takeIf { it.isNotBlank() }
    ).joinToString(" · ")
    val adaBukti = !ceramah.fotoBukti.isNullOrBlank()

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, GarisAbu),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(start = 16.dp, top = 8.dp, end = 8.dp, bottom = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = Tanggal.lengkap(ceramah.tanggal),
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = onHapus) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = stringResource(R.string.desc_hapus),
                        tint = Merah
                    )
                }
                IconButton(onClick = onEdit) {
                    Icon(
                        Icons.Default.Edit,
                        contentDescription = stringResource(R.string.desc_edit)
                    )
                }
            }
            Text(
                text = ceramah.judul,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(end = 8.dp)
            )
            if (info.isNotBlank()) {
                Spacer(Modifier.height(4.dp))
                Text(text = info, style = MaterialTheme.typography.bodySmall)
            }
            Spacer(Modifier.height(8.dp))
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (adaBukti) HijauUtama else AbuMuda,
                contentColor = if (adaBukti) Color.White else MaterialTheme.colorScheme.onSurface,
                border = if (adaBukti) null else BorderStroke(1.dp, GarisAbu)
            ) {
                Text(
                    text = stringResource(
                        if (adaBukti) R.string.chip_ada_bukti else R.string.chip_belum_bukti
                    ),
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }
    }
}