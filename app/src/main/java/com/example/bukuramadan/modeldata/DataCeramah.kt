package com.example.bukuramadan.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

object JenisCeramah {
    const val TARAWIH = "Ceramah Tarawih"
    const val KULTUM_SUBUH = "Kultum Subuh"

    val pilihan = listOf(TARAWIH, KULTUM_SUBUH)
}

@Serializable
data class Ceramah(
    @SerialName("id_ceramah") val idCeramah: Int = 0,
    val tanggal: String = "",
    @SerialName("jenis_ceramah") val jenisCeramah: String = "",
    @SerialName("nama_masjid") val namaMasjid: String? = null,
    @SerialName("nama_imam") val namaImam: String? = null,
    @SerialName("nama_penceramah") val namaPenceramah: String? = null,
    val judul: String = "",
    val ringkasan: String? = null,

    @SerialName("foto_bukti") val fotoBukti: String? = null
)

data class CeramahRequest(
    val tanggal: String,
    val jenis: String,
    val masjid: String,
    val imam: String,
    val penceramah: String,
    val judul: String,
    val ringkasan: String
)

@Serializable
data class DaftarCeramahResponse(
    val data: List<Ceramah> = emptyList()
)

@Serializable
data class CeramahResponse(
    val message: String? = null,
    val data: Ceramah? = null
)