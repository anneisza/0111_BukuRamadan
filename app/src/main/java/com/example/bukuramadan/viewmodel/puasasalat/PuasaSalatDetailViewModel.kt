package com.example.bukuramadan.viewmodel.puasasalat

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bukuramadan.modeldata.Puasa
import com.example.bukuramadan.repositori.HasilApi
import com.example.bukuramadan.repositori.RepositoryAuth
import com.example.bukuramadan.repositori.RepositoryPuasaSalat
import com.example.bukuramadan.uicontroller.route.DestinasiPuasaSalatDetail
import kotlinx.coroutines.launch

data class PuasaSalatDetailUiState(
    val puasa: Puasa? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val dialogHapus: Boolean = false,
    val terhapus: Boolean = false,
    val sesiHabis: Boolean = false
)

class PuasaSalatDetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repo: RepositoryPuasaSalat,
    private val repoAuth: RepositoryAuth
) : ViewModel() {
    private val id: Int = checkNotNull(savedStateHandle[DestinasiPuasaSalatDetail.ID_ARG])

    var uiState by mutableStateOf(PuasaSalatDetailUiState())
        private set

    fun muat() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            when (val hasil = repo.getById(id)) {
                is HasilApi.Sukses -> uiState = uiState.copy(
                    isLoading = false,
                    puasa = hasil.data.data,
                    error = if (hasil.data.data == null) "Data tidak ditemukan" else null
                )
                is HasilApi.Gagal -> tanganiGagal(hasil)
            }
        }
    }

    fun tampilDialogHapus(tampil: Boolean) {
        uiState = uiState.copy(dialogHapus = tampil)
    }

    fun hapus() {
        viewModelScope.launch {
            uiState = uiState.copy(dialogHapus = false, isLoading = true, error = null)
            when (val hasil = repo.delete(id)) {
                is HasilApi.Sukses -> uiState = uiState.copy(isLoading = false, terhapus = true)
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