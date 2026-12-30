package com.example.bukuramadan.viewmodel.beranda

import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bukuramadan.modeldata.Rekap
import com.example.bukuramadan.repositori.HasilApi
import com.example.bukuramadan.repositori.RepositoryAuth
import com.example.bukuramadan.repositori.RepositoryLaporan
import kotlinx.coroutines.launch
import com.example.bukuramadan.modeldata.JenisRange
import com.example.bukuramadan.modeldata.NamaSalat
import com.example.bukuramadan.repositori.RepositoryAmalan
import com.example.bukuramadan.repositori.RepositoryCeramah
import com.example.bukuramadan.repositori.RepositoryPuasaSalat
import com.example.bukuramadan.repositori.RepositoryTilawah
import com.example.bukuramadan.util.FormatAngka
import com.example.bukuramadan.util.LaporanData
import com.example.bukuramadan.util.Tanggal
import com.example.bukuramadan.util.Telat
data class BerandaUiState(
    val rekap: Rekap? = null,
    val namaCache: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val sedangUnggah: Boolean = false,
    val errorUnggah: String? = null,
    val sesiHabis: Boolean = false
)

class BerandaViewModel(
    private val repoAuth: RepositoryAuth,
    private val repoLaporan: RepositoryLaporan,
    private val repoPuasa: RepositoryPuasaSalat,
    private val repoCeramah: RepositoryCeramah,
    private val repoTilawah: RepositoryTilawah,
    private val repoAmalan: RepositoryAmalan
) : ViewModel() {
    var uiState by mutableStateOf(BerandaUiState(namaCache = repoAuth.namaUser().orEmpty()))
        private set

    fun muat() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            when (val hasil = repoLaporan.getRekap()) {
                is HasilApi.Sukses -> {
                    val rekap = hasil.data.data
                    uiState = uiState.copy(
                        isLoading = false,
                        rekap = rekap ?: uiState.rekap,
                        error = if (rekap == null) "Data tidak ditemukan" else null
                    )
                }
                is HasilApi.Gagal -> tanganiGagal(hasil)
            }
        }
    }

    fun unggahFoto(uri: Uri) {
        if (uiState.sedangUnggah) return
        viewModelScope.launch {
            uiState = uiState.copy(sedangUnggah = true, errorUnggah = null)
            when (val hasil = repoLaporan.unggahFotoOrangtua(uri)) {
                is HasilApi.Sukses -> {
                    uiState = uiState.copy(sedangUnggah = false)
                    muat()
                }
                is HasilApi.Gagal -> {
                    if (hasil.tokenTidakValid) {
                        repoAuth.logout()
                        uiState = uiState.copy(sedangUnggah = false, sesiHabis = true)
                    } else {
                        uiState = uiState.copy(
                            sedangUnggah = false,
                            errorUnggah = hasil.pesanLengkap
                        )
                    }
                }
            }
        }
    }

    fun hapusFoto() {
        viewModelScope.launch {
            when (val hasil = repoLaporan.hapusFotoOrangtua()) {
                is HasilApi.Sukses -> muat()
                is HasilApi.Gagal -> tanganiGagal(hasil)
            }
        }
    }

    private fun tanganiGagal(hasil: HasilApi.Gagal) {
        if (hasil.tokenTidakValid) {
            repoAuth.logout()
            uiState = uiState.copy(isLoading = false, sesiHabis = true)
        } else {
            uiState = uiState.copy(isLoading = false, error = hasil.pesanLengkap)
        }
    }

    suspend fun ambilDataLaporan(): String? =
        when (val hasil = repoLaporan.getRekapMentah()) {
            is HasilApi.Sukses -> hasil.data.string()
            is HasilApi.Gagal -> null
        }
    suspend fun susunLaporan(): LaporanData? {
        val r = uiState.rekap ?: return null
        val puasa = repoPuasa.getAll(null, null, null) as? HasilApi.Sukses ?: return null
        val ceramah = repoCeramah.getAll(null, null) as? HasilApi.Sukses ?: return null
        val tilawah = repoTilawah.getAll(null) as? HasilApi.Sukses ?: return null
        val amalan = repoAmalan.getAll(null, null) as? HasilApi.Sukses ?: return null
        val tahun = r.tahunRamadan.toString()

        fun tgl(t: String) = Tanggal.singkat(t.take(10))

        return LaporanData(
            nama = r.user?.nama.orEmpty(),
            username = r.user?.username?.ifBlank { null } ?: repoAuth.dataUser().username,
            periode = "Ramadan $tahun",
            noDok = "BR-$tahun-${r.laporan.idLaporan ?: 0}",
            dicetak = Tanggal.lengkap(Tanggal.hariIni()),
            totalHari = r.capaian.totalHariTercatat,
            ringkasan = listOf(
                "Puasa" to r.capaian.hariPuasa.toString(),
                "Salat berjamaah" to r.capaian.salatBerjamaah.toString(),
                "Salat sunah" to r.capaian.salatSunah.toString(),
                "Ceramah" to r.capaian.ceramah.toString(),
                "Tilawah" to r.capaian.tilawah.toString(),
                "Amalan" to r.capaian.amalan.toString()
            ),
            ibadah = puasa.data.data
                .filter { it.tanggal.startsWith(tahun) }
                .sortedBy { it.tanggal }
                .map { p ->
                    fun salat(nama: String): String {
                        val s = p.salat.find { it.namaSalat.equals(nama, true) } ?: return "-"
                        return if (s.terlaksana) s.caraPelaksanaan ?: "Ya" else "Tidak"
                    }
                    val ket = when {
                        !p.statusPuasa -> p.alasanTidakPuasa ?: "-"
                        Telat.cek(p.tanggal.take(10), p.dibuatPada) -> "Telat mengisi"
                        else -> "-"
                    }
                    listOf(tgl(p.tanggal), if (p.statusPuasa) "Ya" else "Tidak") +
                            NamaSalat.wajib.map { salat(it) } +
                            listOf(salat("Tarawih"), ket)
                },
            ceramah = ceramah.data.data
                .filter { it.tanggal.startsWith(tahun) }
                .sortedBy { it.tanggal }
                .map {
                    listOf(
                        tgl(it.tanggal),
                        it.jenisCeramah,
                        listOfNotNull(it.namaImam, it.namaMasjid).joinToString("\n"),
                        listOfNotNull(it.namaPenceramah, it.judul).joinToString("\n"),
                        if (it.fotoBukti.isNullOrBlank()) "-" else "Ada"
                    )
                },
            tilawah = tilawah.data.data
                .filter { it.tanggal.startsWith(tahun) }
                .sortedBy { it.tanggal }
                .map {
                    val rentang = if (it.jenisRange == JenisRange.AYAT) {
                        "Ayat ${it.ayatAwal}-${it.ayatAkhir}"
                    } else {
                        "Hal ${it.halamanAwal}-${it.halamanAkhir}"
                    }
                    listOf(tgl(it.tanggal), it.namaSurah, rentang)
                },
            amalan = amalan.data.data
                .filter { it.tanggal.startsWith(tahun) }
                .sortedBy { it.tanggal }
                .map { a ->
                    listOf(
                        a.jenisAmalan,
                        a.namaAmalan,
                        a.nominalRupiah?.let { FormatAngka.rupiah(it) } ?: "-"
                    )
                }
        )
    }

}