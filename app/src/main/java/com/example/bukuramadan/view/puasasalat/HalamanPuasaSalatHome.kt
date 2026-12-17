package com.example.bukuramadan.view.puasasalat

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
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import com.example.bukuramadan.modeldata.Puasa
import com.example.bukuramadan.modeldata.jumlahBerjamaah
import com.example.bukuramadan.ui.theme.GarisAbu
import com.example.bukuramadan.ui.theme.HijauUtama
import com.example.bukuramadan.ui.theme.Merah
import com.example.bukuramadan.util.Tanggal
import com.example.bukuramadan.util.Telat
import com.example.bukuramadan.view.komponen.BarisChip
import com.example.bukuramadan.view.komponen.DialogHapus
import com.example.bukuramadan.view.komponen.PemilihTanggal
import com.example.bukuramadan.viewmodel.PenyediaViewModel
import com.example.bukuramadan.viewmodel.puasasalat.FilterStatus
import com.example.bukuramadan.viewmodel.puasasalat.PuasaSalatHomeViewModel

@Composable
fun HalamanPuasaSalatHome(
    onTambah: () -> Unit,
    onDetail: (Int) -> Unit,
    onEdit: (Int) -> Unit,
    onKeLogin: () -> Unit,
    viewModel: PuasaSalatHomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val s = viewModel.uiState

    LaunchedEffect(Unit) { viewModel.muat() }
    LaunchedEffect(s.sesiHabis) { if (s.sesiHabis) onKeLogin() }

    val opsiStatus = listOf(
        stringResource(R.string.ps_filter_semua),
        stringResource(R.string.ps_filter_puasa),
        stringResource(R.string.ps_filter_tidak_puasa)
    )

    Box(Modifier.fillMaxSize()) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(12.dp))
            Text(
                text = stringResource(R.string.ps_title_puasa_salat),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(Modifier.weight(1f)) {
                    PemilihTanggal(
                        label = stringResource(R.string.ps_label_dari),
                        nilai = s.dari,
                        onPilih = viewModel::onDariChange,
                        errorRes = null
                    )
                }
                Box(Modifier.weight(1f)) {
                    PemilihTanggal(
                        label = stringResource(R.string.ps_label_sampai),
                        nilai = s.sampai,
                        onPilih = viewModel::onSampaiChange,
                        errorRes = null
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            BarisChip(
                opsi = opsiStatus,
                terpilih = opsiStatus[s.status.ordinal],
                onPilih = { teks ->
                    val idx = opsiStatus.indexOf(teks)
                    if (idx >= 0) viewModel.onStatusChange(FilterStatus.entries[idx])
                }
            )
            if (s.adaFilter) {
                TextButton(onClick = viewModel::resetFilter) {
                    Text(stringResource(R.string.ps_btn_reset_filter))
                }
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
                    items(s.daftar, key = { it.idPuasa }) { puasa ->
                        KartuPuasaSalat(
                            puasa = puasa,
                            onClick = { onDetail(puasa.idPuasa) },
                            onEdit = { onEdit(puasa.idPuasa) },
                            onHapus = { viewModel.mintaHapus(puasa.idPuasa) }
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
private fun KartuPuasaSalat(
    puasa: Puasa,
    onClick: () -> Unit,
    onEdit: () -> Unit,
    onHapus: () -> Unit
) {
    val telat = Telat.cek(puasa.tanggal, puasa.dibuatPada)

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
                    text = Tanggal.lengkap(puasa.tanggal),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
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
                text = stringResource(R.string.ps_salat_berjamaah_jumlah, puasa.jumlahBerjamaah()),
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                LencanaPuasaSalat(
                    teks = stringResource(
                        if (puasa.statusPuasa) R.string.ps_badge_puasa else R.string.ps_badge_tidak_puasa
                    ),
                    hijau = puasa.statusPuasa
                )
                if (telat) LencanaPuasaSalat(stringResource(R.string.ps_badge_telat))
            }
        }
    }
}