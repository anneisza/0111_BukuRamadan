package com.example.bukuramadan.viewmodel.tilawah

import com.example.bukuramadan.modeldata.JenisRange
import com.example.bukuramadan.modeldata.Tilawah
import com.example.bukuramadan.modeldata.TilawahRequest
import com.example.bukuramadan.util.Tanggal
import com.example.bukuramadan.util.DaftarSurah
data class FormTilawahState(
    val tanggal: String = Tanggal.hariIni(),
    val surahTerpilih: List<String> = emptyList(),
    val satuSuratPenuh: Boolean = false,
    val jenis: String = JenisRange.AYAT,
    val awal: String = "",
    val akhir: String = "",
    val catatan: String = ""
){
    val surahGabungan: String get() = surahTerpilih.joinToString(", ")
    val isMultiSurah: Boolean get() = surahTerpilih.size > 1
}

data class FormTilawahError(
    val tanggal: Int? = null,
    val surah: Int? = null,
    val awal: Int? = null,
    val akhir: Int? = null,
    val catatan: Int? = null
) {
    val adaError: Boolean
        get() = tanggal != null || surah != null || awal != null || akhir != null || catatan != null

    fun bersihkan(lama: FormTilawahState, baru: FormTilawahState): FormTilawahError {
        val rentangBerubah = lama.awal != baru.awal || lama.akhir != baru.akhir ||
                lama.jenis != baru.jenis || lama.satuSuratPenuh != baru.satuSuratPenuh
        return copy(
            tanggal = if (lama.tanggal != baru.tanggal) null else tanggal,
            surah = if (lama.surahTerpilih != baru.surahTerpilih) null else surah,
            awal = if (rentangBerubah) null else awal,
            akhir = if (rentangBerubah) null else akhir
        )
    }
}

fun FormTilawahState.keRequest(): TilawahRequest {
    val isAyat = jenis == JenisRange.AYAT
    val penuh = isAyat && (satuSuratPenuh || isMultiSurah)
    return TilawahRequest(
        tanggal = tanggal,
        namaSurah = surahGabungan,
        jenisRange = jenis,
        ayatAwal = if (isAyat && !penuh) awal.toIntOrNull() else null,
        ayatAkhir = if (isAyat && !penuh) akhir.toIntOrNull() else null,
        halamanAwal = if (!isAyat) awal.toIntOrNull() else null,
        halamanAkhir = if (!isAyat) akhir.toIntOrNull() else null,
        satuSuratPenuh = penuh,
        catatan = catatan.trim()
    )
}

fun Tilawah.keForm(): FormTilawahState {
    val isAyat = jenisRange == JenisRange.AYAT
    val info = DaftarSurah.cari(namaSurah)
    val penuh = isAyat && info != null && ayatAwal == 1 && ayatAkhir == info.jumlahAyat
    return FormTilawahState(
        tanggal = tanggal,
        surahTerpilih = namaSurah.split(",").map { it.trim() }.filter { it.isNotEmpty() },
        satuSuratPenuh = penuh,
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
    if (jenis == JenisRange.AYAT && (satuSuratPenuh || isMultiSurah)) {
        val total = surahTerpilih.sumOf { DaftarSurah.cari(it)?.jumlahAyat ?: 0 }
        return if (total > 0) total else null
    }
    val a = awal.toIntOrNull()
    val b = akhir.toIntOrNull()
    return if (a != null && b != null && b >= a) b - a + 1 else null
}