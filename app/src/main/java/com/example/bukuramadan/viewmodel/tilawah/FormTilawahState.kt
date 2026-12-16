package com.example.bukuramadan.viewmodel.tilawah

import com.example.bukuramadan.modeldata.JenisRange
import com.example.bukuramadan.modeldata.Tilawah
import com.example.bukuramadan.modeldata.TilawahRequest
import com.example.bukuramadan.util.Tanggal

data class FormTilawahState(
    val tanggal: String = Tanggal.hariIni(),
    val surah: String = "",
    val jenis: String = JenisRange.AYAT,
    val awal: String = "",
    val akhir: String = "",
    val catatan: String = ""
)

data class FormTilawahError(
    val tanggal: Int? = null,
    val surah: Int? = null,
    val awal: Int? = null,
    val akhir: Int? = null
) {
    val adaError: Boolean
        get() = tanggal != null || surah != null || awal != null || akhir != null

    fun bersihkan(lama: FormTilawahState, baru: FormTilawahState): FormTilawahError {
        val rentangBerubah = lama.awal != baru.awal || lama.akhir != baru.akhir ||
                lama.jenis != baru.jenis
        return copy(
            tanggal = if (lama.tanggal != baru.tanggal) null else tanggal,
            surah = if (lama.surah != baru.surah) null else surah,
            awal = if (rentangBerubah) null else awal,
            akhir = if (rentangBerubah) null else akhir
        )
    }
}

fun FormTilawahState.keRequest(): TilawahRequest {
    val isAyat = jenis == JenisRange.AYAT
    return TilawahRequest(
        tanggal = tanggal,
        namaSurah = surah.trim(),
        jenisRange = jenis,
        ayatAwal = if (isAyat) awal.toIntOrNull() else null,
        ayatAkhir = if (isAyat) akhir.toIntOrNull() else null,
        halamanAwal = if (!isAyat) awal.toIntOrNull() else null,
        halamanAkhir = if (!isAyat) akhir.toIntOrNull() else null,
        catatan = catatan.trim()
    )
}

fun Tilawah.keForm(): FormTilawahState {
    val isAyat = jenisRange == JenisRange.AYAT
    return FormTilawahState(
        tanggal = tanggal,
        surah = namaSurah,
        jenis = jenisRange,
        awal = (if (isAyat) ayatAwal else halamanAwal)?.toString().orEmpty(),
        akhir = (if (isAyat) ayatAkhir else halamanAkhir)?.toString().orEmpty(),
        catatan = catatan.orEmpty()
    )
}

fun FormTilawahState.bersih() = copy(
    awal = awal.filter { it.isDigit() }.take(4),
    akhir = akhir.filter { it.isDigit() }.take(4)
)

fun FormTilawahState.jumlah(): Int? {
    val a = awal.toIntOrNull()
    val b = akhir.toIntOrNull()
    return if (a != null && b != null && b >= a) b - a + 1 else null
}