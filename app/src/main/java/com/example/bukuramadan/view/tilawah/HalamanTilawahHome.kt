package com.example.bukuramadan.view.tilawah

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
import com.example.bukuramadan.modeldata.JenisRange
import com.example.bukuramadan.modeldata.Tilawah
import com.example.bukuramadan.ui.theme.AbuMuda
import com.example.bukuramadan.ui.theme.GarisAbu
import com.example.bukuramadan.ui.theme.HijauUtama
import com.example.bukuramadan.ui.theme.Merah
import com.example.bukuramadan.util.Tanggal
import com.example.bukuramadan.view.komponen.DialogHapus
import com.example.bukuramadan.view.komponen.KolomPencarian
import com.example.bukuramadan.viewmodel.PenyediaViewModel
import com.example.bukuramadan.viewmodel.tilawah.TilawahHomeViewModel

@Composable
fun HalamanTilawahHome(
    onTambah: () -> Unit,
    onEdit: (Int) -> Unit,
    onKeLogin: () -> Unit,
    viewModel: TilawahHomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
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
                text = stringResource(R.string.title_tilawah),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(12.dp))
            KolomPencarian(
                nilai = s.query,
                onNilaiBerubah = viewModel::onQueryChange,
                placeholder = stringResource(R.string.hint_cari_tilawah)
            )
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.label_catatan_bacaan),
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
                    items(s.daftar, key = { it.idTilawah }) { tilawah ->
                        KartuTilawah(
                            tilawah = tilawah,
                            onEdit = { onEdit(tilawah.idTilawah) },
                            onHapus = { viewModel.mintaHapus(tilawah.idTilawah) }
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
private fun KartuTilawah(tilawah: Tilawah, onEdit: () -> Unit, onHapus: () -> Unit) {
    val rentang = if (tilawah.jenisRange == JenisRange.AYAT) {
        stringResource(
            R.string.rentang_ayat,
            tilawah.ayatAwal ?: 0,
            tilawah.ayatAkhir ?: 0
        )
    } else {
        stringResource(
            R.string.rentang_halaman,
            tilawah.halamanAwal ?: 0,
            tilawah.halamanAkhir ?: 0
        )
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, GarisAbu),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(start = 16.dp, top = 8.dp, end = 8.dp, bottom = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = Tanggal.lengkap(tilawah.tanggal),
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
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(end = 8.dp)
            ) {
                Text(
                    text = tilawah.namaSurah,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f, fill = false)
                )
                Spacer(Modifier.padding(horizontal = 6.dp))
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = AbuMuda,
                    border = BorderStroke(1.dp, GarisAbu)
                ) {
                    Text(
                        text = rentang,
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
            if (!tilawah.catatan.isNullOrBlank()) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = tilawah.catatan,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(end = 8.dp)
                )
            }
        }
    }
}