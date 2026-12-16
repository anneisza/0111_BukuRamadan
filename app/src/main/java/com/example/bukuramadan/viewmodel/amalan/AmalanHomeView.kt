package com.example.bukuramadan.viewmodel.amalan

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bukuramadan.modeldata.Amalan
import com.example.bukuramadan.modeldata.JenisAmalan
import com.example.bukuramadan.repositori.HasilApi
import com.example.bukuramadan.repositori.RepositoryAmalan
import com.example.bukuramadan.repositori.RepositoryAuth
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class AmalanHomeUiState(
    val daftar: List<Amalan> = emptyList(),
    val query: String = "",
    val filter: String = JenisAmalan.SEMUA,
    val isLoading: Boolean = false,
    val error: String? = null,
    val idHapus: Int? = null,
    val sesiHabis: Boolean = false
)

class AmalanHomeViewModel(
    private val repo: RepositoryAmalan,
    private val repoAuth: RepositoryAuth
) : ViewModel() {
    var uiState by mutableStateOf(AmalanHomeUiState())
        private set

    private var jobMuat: Job? = null

    fun muat() = jadwalkanMuat()

    fun onQueryChange(v: String) {
        uiState = uiState.copy(query = v.take(150))
        jadwalkanMuat(tundaMs = 400)
    }

    fun onFilterChange(v: String) {
        uiState = uiState.copy(filter = v)
        jadwalkanMuat()
    }

    private fun jadwalkanMuat(tundaMs: Long = 0) {
        jobMuat?.cancel()
        jobMuat = viewModelScope.launch {
            if (tundaMs > 0) delay(tundaMs)
            val s = uiState.copy(isLoading = true, error = null)
            uiState = s
            val hasil = repo.getAll(
                search = s.query.trim().ifBlank { null },
                jenis = if (s.filter == JenisAmalan.SEMUA) null else s.filter
            )
            when (hasil) {
                is HasilApi.Sukses ->
                    uiState = uiState.copy(isLoading = false, daftar = hasil.data.data)
                is HasilApi.Gagal -> tanganiGagal(hasil)
            }
        }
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
                is HasilApi.Sukses -> jadwalkanMuat()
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