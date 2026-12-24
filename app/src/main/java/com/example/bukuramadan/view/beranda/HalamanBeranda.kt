package com.example.bukuramadan.view.beranda

import android.net.Uri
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
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bukuramadan.R
import com.example.bukuramadan.modeldata.JenisRange
import com.example.bukuramadan.modeldata.Rekap
import com.example.bukuramadan.modeldata.RingkasanHariIni
import com.example.bukuramadan.ui.theme.AbuMuda
import com.example.bukuramadan.ui.theme.GarisAbu
import com.example.bukuramadan.ui.theme.HijauUtama
import com.example.bukuramadan.util.FormatAngka
import com.example.bukuramadan.util.Konfig
import com.example.bukuramadan.util.Tanggal
import com.example.bukuramadan.viewmodel.PenyediaViewModel
import com.example.bukuramadan.viewmodel.beranda.BerandaViewModel
import androidx.compose.material3.TextButton
@Composable
fun HalamanBeranda(
    onKeLogin: () -> Unit,
    viewModel: BerandaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val s = viewModel.uiState
    val rekap = s.rekap
    val nama = rekap?.user?.nama?.ifBlank { null } ?: s.namaCache

    LaunchedEffect(Unit) { viewModel.muat() }
    LaunchedEffect(s.sesiHabis) { if (s.sesiHabis) onKeLogin() }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        Text(
            text = stringResource(R.string.salam_beranda, nama.substringBefore(" ")),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = Tanggal.lengkap(Tanggal.hariIni()),
            style = MaterialTheme.typography.bodyMedium,
            fontStyle = FontStyle.Italic
        )
        Spacer(Modifier.height(16.dp))

        when {
            rekap != null -> IsiBeranda(
                rekap = rekap,
                sedangUnggah = s.sedangUnggah,
                errorUnggah = s.errorUnggah,
                onFotoDipilih = { uri: Uri -> viewModel.unggahFoto(uri) },
                onHapusFoto = viewModel::hapusFoto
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
}

@Composable
private fun IsiBeranda(
    rekap: Rekap,
    sedangUnggah: Boolean,
    errorUnggah: String?,
    onFotoDipilih: (Uri) -> Unit,
    onHapusFoto: () -> Unit
) {
    val capaian = rekap.capaian

    KartuRingkasan(rekap.ringkasanHariIni)
    Spacer(Modifier.height(16.dp))

    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        KotakCapaian(stringResource(R.string.label_hari_puasa), capaian.hariPuasa, Modifier.weight(1f))
        KotakCapaian(stringResource(R.string.label_salat_berjamaah), capaian.salatBerjamaah, Modifier.weight(1f))
        KotakCapaian(stringResource(R.string.label_salat_sunah), capaian.salatSunah, Modifier.weight(1f))
    }
    Spacer(Modifier.height(12.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        KotakCapaian(stringResource(R.string.title_ceramah), capaian.ceramah, Modifier.weight(1f))
        KotakCapaian(stringResource(R.string.title_tilawah), capaian.tilawah, Modifier.weight(1f))
        KotakCapaian(stringResource(R.string.title_amalan), capaian.amalan, Modifier.weight(1f))
    }
    Spacer(Modifier.height(16.dp))

    AksiRekap(rekap) { onPratinjau, onEkspor, onBagikan ->
        KartuRekapIbadah(
            fotoUrl = Konfig.urlFile(rekap.laporan.fotoBersamaOrangtua),
            sedangUnggah = sedangUnggah,
            errorUnggah = errorUnggah,
            onFotoDipilih = onFotoDipilih,
            onPratinjau = onPratinjau,
            onEkspor = onEkspor,
            onBagikan = onBagikan
        )
    }
    if (rekap.laporan.fotoBersamaOrangtua != null) {
        TextButton(onClick = onHapusFoto) {
            Text(stringResource(R.string.hapus_foto_beranda))
        }
    }
}

@Composable
private fun KartuRingkasan(r: RingkasanHariIni) {
    val tilawah = r.tilawah
    val teksTilawah = if (tilawah == null) {
        stringResource(R.string.tanda_kosong)
    } else if (tilawah.jenisRange == JenisRange.AYAT) {
        stringResource(
            R.string.ringkas_ayat,
            tilawah.namaSurah, tilawah.ayatAwal ?: 0, tilawah.ayatAkhir ?: 0
        )
    } else {
        stringResource(
            R.string.ringkas_halaman,
            tilawah.namaSurah, tilawah.halamanAwal ?: 0, tilawah.halamanAkhir ?: 0
        )
    }
    val centang = stringResource(R.string.tanda_centang)
    val kosong = stringResource(R.string.tanda_kosong)

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(2.dp, HijauUtama),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                text = stringResource(R.string.title_ringkasan_hari_ini),
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(Modifier.height(8.dp))
            BarisRingkasan(stringResource(R.string.label_puasa), r.puasa, tebal = true)
            BarisRingkasan(stringResource(R.string.label_salat_berjamaah), r.salatBerjamaah)
            BarisRingkasan(stringResource(R.string.label_tarawih), if (r.tarawih) centang else kosong)
            BarisRingkasan(
                stringResource(R.string.label_kultum_subuh),
                if (r.kultumSubuh) centang else kosong
            )
            BarisRingkasan(stringResource(R.string.title_tilawah), teksTilawah, tebal = true)
            BarisRingkasan(
                stringResource(R.string.label_infak),
                if (r.totalInfak > 0) FormatAngka.rupiah(r.totalInfak.toLong()) else kosong
            )
        }
    }
}

@Composable
private fun BarisRingkasan(label: String, nilai: String, tebal: Boolean = false) {
    HorizontalDivider(color = GarisAbu)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Text(
            text = nilai,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (tebal) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
private fun KotakCapaian(label: String, nilai: Int, modifier: Modifier = Modifier) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = AbuMuda),
        border = BorderStroke(1.dp, GarisAbu),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = nilai.toString(),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}