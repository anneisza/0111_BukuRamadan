package com.example.bukuramadan.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

object JenisAmalan {
    const val SEMUA = "Semua"
    const val DZIKIR = "Dzikir"
    const val INFAK = "Infak"
    const val KEGIATAN_POSITIF = "Kegiatan Positif"

    val pilihanForm = listOf(DZIKIR, INFAK, KEGIATAN_POSITIF)
    val pilihanFilter = listOf(SEMUA) + pilihanForm
}

@Serializable
data class Amalan(
    @SerialName("id_amalan") val idAmalan: Int = 0,
    val tanggal: String = "",
    @SerialName("jenis_amalan") val jenisAmalan: String = "",
    @SerialName("nama_amalan") val namaAmalan: String = "",
    val keterangan: String? = null,
    val nominal: String? = null
) {
    val nominalRupiah: Long? get() = nominal?.toDoubleOrNull()?.toLong()
}

@Serializable
data class AmalanRequest(
    val tanggal: String,
    @SerialName("jenis_amalan") val jenisAmalan: String,
    @SerialName("nama_amalan") val namaAmalan: String,
    val keterangan: String,
    val nominal: Long? = null
)

@Serializable
data class DaftarAmalanResponse(
    val data: List<Amalan> = emptyList()
)

@Serializable
data class AmalanResponse(
    val message: String? = null,
    val data: Amalan? = null
)