package com.example.bukuramadan.view.beranda

import android.content.Context
import android.content.Intent
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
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
import com.example.bukuramadan.util.Tanggal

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

private fun tulisPdf(context: Context, uri: Uri, r: Rekap) {
    val pdf = PdfDocument()
    try {
        val halaman = pdf.startPage(PdfDocument.PageInfo.Builder(595, 842, 1).create())
        val judul = Paint().apply { textSize = 20f; isFakeBoldText = true }
        val isi = Paint().apply { textSize = 14f }
        halaman.canvas.drawText(
            context.getString(R.string.judul_laporan_ramadan),
            50f,
            60f,
            judul
        )
        barisRekap(context, r).forEachIndexed { i, teks ->
            halaman.canvas.drawText(teks, 50f, 100f + i * 24f, isi)
        }
        pdf.finishPage(halaman)
        context.contentResolver.openOutputStream(uri)!!.use { pdf.writeTo(it) }
    } finally {
        pdf.close()
    }
}

@Composable
fun AksiRekap(
    rekap: Rekap,
    konten: @Composable (onPratinjau: () -> Unit, onEkspor: () -> Unit, onBagikan: () -> Unit) -> Unit
) {
    val context = LocalContext.current
    var tampil by remember { mutableStateOf(false) }

    val simpan = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        if (uri != null) {
            val pesan = runCatching { tulisPdf(context, uri, rekap) }
                .fold(
                    { context.getString(R.string.msg_pdf_tersimpan) },
                    { context.getString(R.string.msg_pdf_gagal) }
                )
            Toast.makeText(context, pesan, Toast.LENGTH_SHORT).show()
        }
    }

    konten(
        { tampil = true },
        { simpan.launch("Laporan-Ramadan.pdf") },
        {
            val judulLaporan = context.getString(R.string.judul_laporan_ramadan)
            val isiTeks = "$judulLaporan\n" + barisRekap(context, rekap).joinToString("\n")
            val kirim = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, isiTeks)
            }
            context.startActivity(
                Intent.createChooser(kirim, context.getString(R.string.judul_bagikan_laporan))
            )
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
