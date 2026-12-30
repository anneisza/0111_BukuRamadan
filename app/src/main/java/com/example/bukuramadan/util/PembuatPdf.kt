package com.example.bukuramadan.util

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.text.StaticLayout
import android.text.TextPaint
import java.io.File

data class LaporanData(
    val nama: String,
    val username: String,
    val periode: String,
    val noDok: String,
    val dicetak: String,
    val totalHari: Int,
    val ringkasan: List<Pair<String, String>>,
    val ibadah: List<List<String>>,   // 9 kolom
    val ceramah: List<List<String>>,  // 5 kolom
    val tilawah: List<List<String>>,  // 3 kolom
    val amalan: List<List<String>>,   // 3 kolom
    val linkBukti: String = ""
)

private const val L = 595
private const val T = 842
private const val M = 36f
private const val LEBAR = L - 2 * M
private val HIJAU = Color.rgb(79, 111, 90)

private fun teks(ukuran: Float, tebal: Boolean = false, warna: Int = Color.rgb(34, 34, 34)) =
    TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = ukuran
        isFakeBoldText = tebal
        color = warna
    }

private val garis = Paint(Paint.ANTI_ALIAS_FLAG).apply {
    style = Paint.Style.STROKE
    color = Color.LTGRAY
    strokeWidth = 0.8f
}

private class Halaman(private val doc: PdfDocument) {
    private var nomor = 0
    private lateinit var page: PdfDocument.Page
    lateinit var c: Canvas
    var y = M

    init { baru() }

    fun baru() {
        if (nomor > 0) doc.finishPage(page)
        nomor++
        page = doc.startPage(PdfDocument.PageInfo.Builder(L, T, nomor).create())
        c = page.canvas
        y = M
    }

    fun pastikan(tinggi: Float) { if (y + tinggi > T - M) baru() }
    fun selesai() = doc.finishPage(page)
}

private fun sel(isi: String, p: TextPaint, lebar: Float) =
    StaticLayout.Builder.obtain(isi, 0, isi.length, p, (lebar - 8).toInt()).build()

private fun tinggiBaris(isi: List<String>, lebar: List<Float>, p: TextPaint) =
    isi.indices.maxOf { sel(isi[it], p, lebar[it]).height } + 8f

private fun Halaman.baris(isi: List<String>, x: Float, lebar: List<Float>, p: TextPaint) {
    val tinggi = tinggiBaris(isi, lebar, p)
    var posisi = x
    isi.forEachIndexed { i, s ->
        c.save()
        c.translate(posisi + 4, y + 4)
        sel(s, p, lebar[i]).draw(c)
        c.restore()
        posisi += lebar[i]
    }
    c.drawRect(x, y, x + lebar.sum(), y + tinggi, garis)
    y += tinggi
}

private fun Halaman.tabel(
    x: Float, w: Float, bobot: List<Float>,
    header: List<String>, rows: List<List<String>>
) {
    val lebar = bobot.map { w * it / bobot.sum() }
    val ph = teks(7.5f, true)
    val pi = teks(7.5f)
    pastikan(40f)
    baris(header, x, lebar, ph)
    val data = rows.ifEmpty { listOf(List(header.size) { "-" }) }
    data.forEach {
        if (y + tinggiBaris(it, lebar, pi) > T - M) {
            baru()
            baris(header, x, lebar, ph)
        }
        baris(it, x, lebar, pi)
    }
}

private fun Halaman.judul(isi: String, x: Float = M) {
    c.drawText(isi, x, y + 20, teks(10f, true))
    y += 28
}

private fun Halaman.kotak(rows: List<Pair<String, String>>) {
    val tinggi = rows.size * 17f + 8
    pastikan(tinggi)
    c.drawRoundRect(M, y, M + LEBAR, y + tinggi, 8f, 8f, garis)
    val kanan = teks(9f, true).apply { textAlign = Paint.Align.RIGHT }
    rows.forEachIndexed { i, (label, nilai) ->
        val dasar = y + 16 + i * 17
        c.drawText(label, M + 10, dasar, teks(9f))
        c.drawText(nilai, M + LEBAR - 10, dasar, kanan)
    }
    y += tinggi
}

fun buatPdfLaporan(context: Context, d: LaporanData): File {
    val doc = PdfDocument()
    val h = Halaman(doc)

    val kanan = teks(8f).apply { textAlign = Paint.Align.RIGHT }
    h.c.drawText("BUKURAMADAN · LAPORAN BULANAN SISWA", M, M + 8, teks(8f, true, HIJAU))
    h.c.drawText("LAPORAN KEGIATAN RAMADAN", M, M + 28, teks(16f, true))
    h.c.drawText("Periode: ${d.periode}", M, M + 43, teks(9f))
    h.c.drawText("No. Dok: ${d.noDok}", L - M, M + 8, kanan)
    h.c.drawText("Dicetak: ${d.dicetak}", L - M, M + 21, kanan)
    h.c.drawLine(M, M + 52, L - M, M + 52, Paint().apply { color = HIJAU; strokeWidth = 2f })
    h.y = M + 64

    h.kotak(
        listOf(
            "Nama Lengkap" to d.nama,
            "Nama Pengguna" to "@${d.username}",
            "Total Hari Tercatat" to "${d.totalHari} Hari"
        )
    )
    h.judul("Ringkasan Capaian Ibadah")
    h.kotak(d.ringkasan)

    h.pastikan(80f)
    h.judul("A. Rekap Puasa, Salat Wajib, dan Tarawih")
    h.tabel(
        M, LEBAR, listOf(1.3f, 0.8f, 1.2f, 1.2f, 1.2f, 1.2f, 1.2f, 1.2f, 1.3f),
        listOf("Tanggal", "Puasa", "Subuh", "Dzuhur", "Ashar", "Magrib", "Isya", "Tarawih", "Ket."),
        d.ibadah
    )

    h.pastikan(80f)
    h.judul("B. Rekap Ceramah")
    h.tabel(
        M, LEBAR, listOf(1f, 1.5f, 1.5f, 2.5f, 1f),
        listOf("Tanggal", "Kegiatan", "Imam & Masjid", "Penceramah & Tema", "Bukti"),
        d.ceramah
    )

    // C dan D bersebelahan kalau muat, kalau tidak disusun ke bawah
    val setengah = (LEBAR - 10) / 2
    val perkiraan = 50f + maxOf(d.tilawah.size, d.amalan.size, 1) * 30f
    h.pastikan(minOf(perkiraan, 100f))
    val sebelahan = h.y + perkiraan <= T - M
    val lebarCD = if (sebelahan) setengah else LEBAR
    val atas = h.y
    h.judul("C. Rekap Tilawah")
    h.tabel(M, lebarCD, listOf(1f, 1.2f, 1f), listOf("Tanggal", "Surah", "Rentang"), d.tilawah)
    val bawahC = h.y
    val xD = if (sebelahan) M + setengah + 10 else M
    if (sebelahan) h.y = atas else h.pastikan(80f)
    h.judul("D. Rekap Amalan & Infak", xD)
    h.tabel(xD, lebarCD, listOf(1.2f, 1.3f, 1f), listOf("Kategori", "Amalan", "Nominal"), d.amalan)
    if (sebelahan) h.y = maxOf(h.y, bawahC)

    // Satu tautan untuk guru memeriksa foto bukti
    if (d.linkBukti.isNotBlank()) {
        h.pastikan(50f)
        h.judul("Foto Bukti (untuk validasi guru)")
        h.c.drawText(d.linkBukti, M, h.y + 10, teks(8.5f, warna = Color.BLUE))
        h.y += 18
    }

    // Tanda tangan
    h.pastikan(110f)
    val x = L - M - 160
    val atasTtd = h.y + 20
    h.c.drawRoundRect(x, atasTtd, x + 160, atasTtd + 85, 8f, 8f, garis)
    val tengah = teks(9f).apply { textAlign = Paint.Align.CENTER }
    h.c.drawText("Guru / Pembimbing", x + 80, atasTtd + 16, tengah)
    h.c.drawText("( ........................ )", x + 80, atasTtd + 74, tengah)

    h.selesai()
    val folder = File(context.cacheDir, "laporan").apply { mkdirs() }
    val file = File(folder, "Laporan_Ramadan.pdf")
    file.outputStream().use { doc.writeTo(it) }
    doc.close()
    return file
}


