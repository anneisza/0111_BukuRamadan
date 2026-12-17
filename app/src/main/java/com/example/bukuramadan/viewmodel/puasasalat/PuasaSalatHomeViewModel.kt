package com.example.bukuramadan.viewmodel.puasasalat

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bukuramadan.modeldata.Puasa
import com.example.bukuramadan.repositori.HasilApi
import com.example.bukuramadan.repositori.RepositoryAuth
import com.example.bukuramadan.repositori.RepositoryPuasaSalat
import com.example.bukuramadan.util.Tanggal
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

enum class FilterStatus(val nilai: Boolean?) {
    SEMUA(null),
    PUASA(true),
    TIDAK_PUASA(false)
}

internal fun awalTahunIni() = Tanggal.hariIni().take(4) + "-01-01"

data class PuasaSalatHomeUiState(
    val daftar: List<Puasa> = emptyList(),
    val dari: String = awalTahunIni(),
    val sampai: String = Tanggal.hariIni(),
    val status: FilterStatus = FilterStatus.SEMUA,
    val isLoading: Boolean = false,
    val error: String? = null,
    val idHapus: Int? = null,
    val sesiHabis: Boolean = false
) {
    val adaFilter: Boolean
        get() = dari != awalTahunIni() || sampai != Tanggal.hariIni() ||
                status != FilterStatus.SEMUA
}

class PuasaSalatHomeViewModel(
    private val repo: RepositoryPuasaSalat,
    private val repoAuth: RepositoryAuth
) : ViewModel() {
    var uiState by mutableStateOf(PuasaSalatHomeUiState())
        private set

    private var jobMuat: Job? = null

    fun muat() {
        jobMuat?.cancel()
        jobMuat = viewModelScope.launch {
            val s = uiState.copy(isLoading = true, error = null)
            uiState = s
            val hasil = repo.getAll(
                dari = s.dari.ifBlank { null },
                sampai = s.sampai.ifBlank { null },
                statusPuasa = s.status.nilai
            )
            when (hasil) {
                is HasilApi.Sukses -> uiState = uiState.copy(
                    isLoading = false,
                    daftar = hasil.data.data.sortedByDescending { it.tanggal }
                )
                is HasilApi.Gagal -> tanganiGagal(hasil)
            }
        }
    }

    fun onDariChange(v: String) {
        uiState = uiState.copy(dari = v)
        muat()
    }

    fun onSampaiChange(v: String) {
        uiState = uiState.copy(sampai = v)
        muat()
    }

    fun onStatusChange(f: FilterStatus) {
        uiState = uiState.copy(status = f)
        muat()
    }

    fun resetFilter() {
        uiState = uiState.copy(
            dari = awalTahunIni(),
            sampai = Tanggal.hariIni(),
            status = FilterStatus.SEMUA
        )
        muat()
    }

    fun mintaHapus(id: Int) {
        uiState = uiState.copy(idHapus = id)
    }

    fun batalHapus() {
        uiState = uiState.copy(idHapus = null)
    }

    fun konfirmasiHapus() {
        val id = uiState.idHapus ?: return
        uiState = uiState.copy(idHapus = null)
        viewModelScope.launch {
            when (val hasil = repo.delete(id)) {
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
}