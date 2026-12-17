package com.example.bukuramadan.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RekapResponse(
    val data: Rekap? = null
)

@Serializable
data class Rekap(
    val user: UserData? = null,
    @SerialName("tahun_ramadan") val tahunRamadan: Int = 0,
    @SerialName("ringkasan_hari_ini") val ringkasanHariIni: RingkasanHariIni = RingkasanHariIni(),
    val capaian: Capaian = Capaian(),
    val laporan: InfoLaporan = InfoLaporan()
)

@Serializable
data class RingkasanHariIni(
    val tanggal: String = "",
    val puasa: String = "-",
    @SerialName("salat_berjamaah") val salatBerjamaah: String = "0/5",
    val tarawih: Boolean = false,
    @SerialName("kultum_subuh") val kultumSubuh: Boolean = false,
    val tilawah: Tilawah? = null,
    @SerialName("total_infak") val totalInfak: Double = 0.0
)

@Serializable
data class Capaian(
    @SerialName("hari_puasa") val hariPuasa: Int = 0,
    @SerialName("salat_berjamaah") val salatBerjamaah: Int = 0,
    @SerialName("salat_sunah") val salatSunah: Int = 0,
    val ceramah: Int = 0,
    val tilawah: Int = 0,
    val amalan: Int = 0,
    @SerialName("total_hari_tercatat") val totalHariTercatat: Int = 0
)

@Serializable
data class InfoLaporan(
    @SerialName("id_laporan") val idLaporan: Int? = null,
    @SerialName("tahun_ramadan") val tahunRamadan: Int = 0,
    @SerialName("foto_bersama_orangtua") val fotoBersamaOrangtua: String? = null,
    @SerialName("tanggal_ekspor") val tanggalEkspor: String? = null,
    @SerialName("siap_ekspor") val siapEkspor: Boolean = false,
    @SerialName("link_galeri_bukti") val linkGaleriBukti: String = ""
)