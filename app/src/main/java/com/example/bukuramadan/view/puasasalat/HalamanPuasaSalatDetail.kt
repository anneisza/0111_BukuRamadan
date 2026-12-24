package com.example.bukuramadan.view.puasasalat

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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bukuramadan.R
import com.example.bukuramadan.modeldata.CaraSalat
import com.example.bukuramadan.modeldata.JenisSalat
import com.example.bukuramadan.modeldata.NamaSalat
import com.example.bukuramadan.modeldata.Puasa
import com.example.bukuramadan.ui.theme.GarisAbu
import com.example.bukuramadan.ui.theme.Merah
import com.example.bukuramadan.util.Tanggal
import com.example.bukuramadan.util.Telat
import com.example.bukuramadan.view.komponen.DialogHapus
import com.example.bukuramadan.view.komponen.TombolUtama
import com.example.bukuramadan.viewmodel.PenyediaViewModel
import com.example.bukuramadan.viewmodel.puasasalat.PuasaSalatDetailViewModel
import androidx.compose.material3.Scaffold
@Composable
fun HalamanPuasaSalatDetail(
    onKembali: () -> Unit,
    onEdit: (Int) -> Unit,
    onKeLogin: () -> Unit,
    viewModel: PuasaSalatDetailViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val s = viewModel.uiState

    LaunchedEffect(Unit) { viewModel.muat() }
    LaunchedEffect(s.terhapus) { if (s.terhapus) onKembali() }
    LaunchedEffect(s.sesiHabis) { if (s.sesiHabis) onKeLogin() }

    Scaffold(
        bottomBar = {
            s.puasa?.let { p ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    TombolUtama(
                        teks = stringResource(R.string.ps_btn_ubah_catatan),
                        onClick = { onEdit(p.idPuasa) },
                        isLoading = false
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onKembali) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.ps_desc_kembali)
                    )
                }
                Text(
                    text = stringResource(R.string.ps_title_detail),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                s.puasa?.let { p ->
                    IconButton(onClick = { onEdit(p.idPuasa) }) {
                        Icon(
                            Icons.Default.Edit,
                            contentDescription = stringResource(R.string.desc_edit)
                        )
                    }
                    IconButton(onClick = { viewModel.tampilDialogHapus(true) }) {
                        Icon(
                            Icons.Default.Delete,
                            contentDescription = stringResource(R.string.desc_hapus),
                            tint = Merah
                        )
                    }
                }
            }
            Spacer(Modifier.height(8.dp))

            when {
                s.puasa != null -> IsiDetail(s.puasa)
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
                else -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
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
private fun IsiDetail(p: Puasa) {
    val belumDiisi = stringResource(R.string.ps_belum_diisi)
    val telat = Telat.cek(p.tanggal, p.dibuatPada)

    fun cari(jenis: String, nama: String) =
        p.salat.firstOrNull { it.jenisSalat == jenis && it.namaSalat == nama }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = Tanggal.lengkap(p.tanggal),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f, fill = false)
            )
            if (telat) LencanaPuasaSalat(stringResource(R.string.ps_badge_telat))
        }

        KartuBagian {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(R.string.ps_label_puasa),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                LencanaPuasaSalat(
                    teks = stringResource(
                        if (p.statusPuasa) R.string.ps_status_ya_berpuasa
                        else R.string.ps_status_tidak_berpuasa
                    ),
                    hijau = p.statusPuasa
                )
            }
            if (!p.statusPuasa && !p.alasanTidakPuasa.isNullOrBlank()) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.ps_alasan, p.alasanTidakPuasa),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        KartuBagian {
            Text(
                text = stringResource(R.string.ps_judul_salat_wajib),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Row(Modifier.fillMaxWidth()) {
                Text(
                    stringResource(R.string.ps_kolom_salat),
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.weight(0.9f)
                )
                Text(
                    stringResource(R.string.ps_kolom_pelaksanaan),
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.weight(1.2f)
                )
                Text(
                    stringResource(R.string.ps_kolom_rawatib),
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.weight(1.2f)
                )
            }
            HorizontalDivider(Modifier.padding(vertical = 8.dp), color = GarisAbu)

            NamaSalat.wajib.forEach { nama ->
                val baris = cari(JenisSalat.WAJIB, nama)
                val sebelum = cari(JenisSalat.RAWATIB, NamaSalat.qabliyah(nama)) != null
                val sesudah = cari(JenisSalat.RAWATIB, NamaSalat.badiyah(nama)) != null
                val teksPelaksanaan = when {
                    baris == null -> belumDiisi
                    !baris.terlaksana -> CaraSalat.TIDAK
                    else -> baris.caraPelaksanaan ?: belumDiisi
                }
                val teksRawatib = when {
                    sebelum && sesudah -> stringResource(R.string.ps_rawatib_keduanya)
                    sebelum -> stringResource(R.string.ps_rawatib_sebelum)
                    sesudah -> stringResource(R.string.ps_rawatib_sesudah)
                    else -> belumDiisi
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = nama,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(0.9f)
                    )
                    Box(Modifier.weight(1.2f)) {
                        LencanaPuasaSalat(
                            teks = teksPelaksanaan,
                            hijau = baris != null && baris.terlaksana
                        )
                    }
                    Text(
                        text = teksRawatib,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.weight(1.2f)
                    )
                }
                if (baris != null && !baris.terlaksana && !baris.alasanTidakSalat.isNullOrBlank()) {
                    Text(
                        text = stringResource(R.string.ps_alasan, baris.alasanTidakSalat),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(Modifier.height(8.dp))
            }
        }

        KartuBagian {
            Text(
                text = stringResource(R.string.ps_judul_salat_sunah),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            NamaSalat.sunah.forEach { nama ->
                val baris = cari(JenisSalat.SUNAH, nama)
                val tercatat = baris != null && baris.terlaksana
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = nama,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold
                    )
                    LencanaPuasaSalat(
                        teks = if (tercatat) {
                            stringResource(R.string.ps_status_tercatat) +
                                    (baris?.caraPelaksanaan?.let { " ($it)" } ?: "")
                        } else belumDiisi,
                        hijau = tercatat
                    )
                }
            }
            HorizontalDivider(Modifier.padding(vertical = 8.dp), color = GarisAbu)
            val sunahLain = p.salat.firstOrNull { it.jenisSalat == JenisSalat.SUNAH_LAIN }
            Text(
                text = stringResource(R.string.ps_sunah_lain_nilai, sunahLain?.namaSalat ?: belumDiisi),
                style = MaterialTheme.typography.bodyMedium
            )
        }


    }
}