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
    private val repoLaporan: RepositoryLaporan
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

}