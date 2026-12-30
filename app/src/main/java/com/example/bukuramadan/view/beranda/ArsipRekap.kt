package com.example.bukuramadan.view.beranda

import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.example.bukuramadan.R
import com.example.bukuramadan.modeldata.Rekap
import com.example.bukuramadan.util.LaporanData
import com.example.bukuramadan.util.Tanggal
import com.example.bukuramadan.util.bagikanPdf
import com.example.bukuramadan.util.buatPdfLaporan

private fun barisRekap(context: Context, r: Rekap) = listOf(
    context.getString(R.string.rekap_nama, r.user?.nama.orEmpty()),
    context.getString(R.string.rekap_dicetak, Tanggal.lengkap(Tanggal.hariIni())),
    "",
    context.getString(R.string.rekap_hari_puasa, r.capaian.hariPuasa),
    context.getString(R.string.rekap_salat_berjamaah, r.capaian.salatBerjamaah),
    context.getString(R.string.rekap_salat_sunah, r.capaian.salatSunah),
    context.getString(R.string.rekap_ceramah, r.capaian.ceramah),
    context.getString(R.string.rekap_tilawah, r.capaian.tilawah),
    context.getString(R.string.rekap_amalan, r.capaian.amalan)
)

private fun keLaporanData(r: Rekap) = LaporanData(
    nama = r.user?.nama.orEmpty(),
    username = "-",   // sementara
    periode = "-",    // sementara
    noDok = "-",      // sementara
    dicetak = Tanggal.lengkap(Tanggal.hariIni()),
    totalHari = 0,    // sementara
    ringkasan = listOf(
        "Puasa" to r.capaian.hariPuasa.toString(),
        "Salat berjamaah" to r.capaian.salatBerjamaah.toString(),
        "Salat sunah" to r.capaian.salatSunah.toString(),
        "Ceramah" to r.capaian.ceramah.toString(),
        "Tilawah" to r.capaian.tilawah.toString(),
        "Amalan" to r.capaian.amalan.toString()
    ),
    ibadah = emptyList(),   // sementara
    ceramah = emptyList(),  // sementara
    tilawah = emptyList(),  // sementara
    amalan = emptyList(),   // sementara
    linkBukti = r.laporan.linkGaleriBukti
)

private fun simpanPdf(context: Context, uri: Uri, r: Rekap) {
    val file = buatPdfLaporan(context, keLaporanData(r))
    context.contentResolver.openOutputStream(uri)!!.use { keluar ->
        file.inputStream().use { it.copyTo(keluar) }
    }
}

@Composable
fun AksiRekap(
    rekap: Rekap,
    konten: @Composable (onPratinjau: () -> Unit, onEkspor: () -> Unit, onBagikan: () -> Unit) -> Unit
) {
    val context = LocalContext.current
    var tampil by remember { mutableStateOf(false) }
    val pesanTersimpan = stringResource(R.string.msg_pdf_tersimpan)
    val pesanGagal = stringResource(R.string.msg_pdf_gagal)

    val simpan = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        if (uri != null) {
            val pesan = runCatching { simpanPdf(context, uri, rekap) }
                .fold({ pesanTersimpan }, { pesanGagal })
            Toast.makeText(context, pesan, Toast.LENGTH_SHORT).show()
        }
    }

    konten(
        { tampil = true },
        { simpan.launch("Laporan-Ramadan.pdf") },
        {
            runCatching { bagikanPdf(context, buatPdfLaporan(context, keLaporanData(rekap))) }
                .onFailure {
                    Toast.makeText(context, R.string.msg_pdf_gagal, Toast.LENGTH_SHORT).show()
                }
        }
    )

    if (tampil) {
        AlertDialog(
            onDismissRequest = { tampil = false },
            title = { Text(stringResource(R.string.title_pratinjau_laporan)) },
            text = { Text(barisRekap(context, rekap).joinToString("\n")) },
            confirmButton = {
                TextButton(onClick = { tampil = false }) {
                    Text(stringResource(R.string.btn_tutup))
                }
            }
        )
    }
}