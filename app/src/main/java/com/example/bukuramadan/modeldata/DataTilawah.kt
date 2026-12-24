package com.example.bukuramadan.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

object JenisRange {
    const val AYAT = "Ayat"
    const val HALAMAN = "Halaman"

    val pilihan = listOf(AYAT, HALAMAN)
}

@Serializable
data class Tilawah(
    @SerialName("id_tilawah") val idTilawah: Int = 0,
    val tanggal: String = "",
    @SerialName("nama_surah") val namaSurah: String = "",
    @SerialName("jenis_range") val jenisRange: String = "",
    @SerialName("ayat_awal") val ayatAwal: Int? = null,
    @SerialName("ayat_akhir") val ayatAkhir: Int? = null,
    @SerialName("halaman_awal") val halamanAwal: Int? = null,
    @SerialName("halaman_akhir") val halamanAkhir: Int? = null,
    @SerialName("jumlah_ayat") val jumlahAyat: Int? = null,
    val catatan: String? = null
)

@Serializable
data class TilawahRequest(
    val tanggal: String,
    @SerialName("nama_surah") val namaSurah: String,
    @SerialName("jenis_range") val jenisRange: String,
    @SerialName("ayat_awal") val ayatAwal: Int? = null,
    @SerialName("ayat_akhir") val ayatAkhir: Int? = null,
    @SerialName("halaman_awal") val halamanAwal: Int? = null,
    @SerialName("halaman_akhir") val halamanAkhir: Int? = null,
    @SerialName("satu_surat_penuh") val satuSuratPenuh: Boolean = false,
    val catatan: String
)

@Serializable
data class DaftarTilawahResponse(
    val data: List<Tilawah> = emptyList()
)

@Serializable
data class TilawahResponse(
    val message: String? = null,
    val data: JsonElement? = null
)
