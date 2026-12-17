package com.example.bukuramadan.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

object JenisSalat {
    const val WAJIB = "wajib"
    const val RAWATIB = "rawatib"
    const val SUNAH = "sunah"
    const val SUNAH_LAIN = "sunah_lain"
}

object CaraSalat {
    const val BERJAMAAH = "Berjamaah"
    const val SENDIRI = "Sendiri"
    const val TIDAK = "Tidak"
    const val JAMAAH = "Jamaah"
}

object NamaSalat {
    val wajib = listOf("Subuh", "Dzuhur", "Ashar", "Maghrib", "Isya")
    val sunah = listOf("Tarawih", "Witir", "Tahajud", "Dhuha")
    val adaBadiyah = setOf("Dzuhur", "Maghrib", "Isya")

    fun qabliyah(salat: String) = "Qabliyah $salat"
    fun badiyah(salat: String) = "Badiyah $salat"
}

@Serializable
data class Salat(
    @SerialName("id_salat") val idSalat: Int = 0,
    @SerialName("jenis_salat") val jenisSalat: String = "",
    @SerialName("nama_salat") val namaSalat: String = "",
    val terlaksana: Boolean = false,
    @SerialName("cara_pelaksanaan") val caraPelaksanaan: String? = null,
    @SerialName("alasan_tidak_salat") val alasanTidakSalat: String? = null
)

@Serializable
data class Puasa(
    @SerialName("id_puasa") val idPuasa: Int = 0,
    val tanggal: String = "",
    @SerialName("status_puasa") val statusPuasa: Boolean = false,
    @SerialName("alasan_tidak_puasa") val alasanTidakPuasa: String? = null,
    @SerialName("dibuat_pada") val dibuatPada: String? = null,
    val salat: List<Salat> = emptyList()
)

@Serializable
data class SalatRequest(
    @SerialName("jenis_salat") val jenisSalat: String,
    @SerialName("nama_salat") val namaSalat: String,
    val terlaksana: Boolean,
    @SerialName("cara_pelaksanaan") val caraPelaksanaan: String? = null,
    @SerialName("alasan_tidak_salat") val alasanTidakSalat: String? = null
)

@Serializable
data class PuasaRequest(
    val tanggal: String,
    @SerialName("status_puasa") val statusPuasa: Boolean,
    @SerialName("alasan_tidak_puasa") val alasanTidakPuasa: String? = null,
    val salat: List<SalatRequest> = emptyList()
)

@Serializable
data class DaftarPuasaResponse(
    val data: List<Puasa> = emptyList()
)

@Serializable
data class PuasaResponse(
    val message: String? = null,
    val data: Puasa? = null
)

fun Puasa.jumlahBerjamaah(): Int = salat.count {
    it.jenisSalat == JenisSalat.WAJIB && it.terlaksana &&
            it.caraPelaksanaan.orEmpty().contains("jamaah", ignoreCase = true)
}