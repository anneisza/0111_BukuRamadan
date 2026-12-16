package com.example.bukuramadan.viewmodel.beranda

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bukuramadan.repositori.HasilApi
import com.example.bukuramadan.repositori.RepositoryAuth
import com.example.bukuramadan.repositori.RepositoryProfil
import kotlinx.coroutines.launch

data class BerandaUiState(
    val nama: String = "",
    val hasilTes: String? = null,
    val sesiHabis: Boolean = false
)

class BerandaViewModel(
    private val repoAuth: RepositoryAuth,
    private val repoProfil: RepositoryProfil
) : ViewModel() {
    var uiState by mutableStateOf(BerandaUiState(nama = repoAuth.namaUser().orEmpty()))
        private set

    fun tesSesi() {
        viewModelScope.launch {
            uiState = uiState.copy(hasilTes = "Memuat…")
            uiState = when (val hasil = repoProfil.ambilProfil()) {
                is HasilApi.Sukses ->
                    uiState.copy(hasilTes = "Sesi OK: @${hasil.data.data?.username}")
                is HasilApi.Gagal -> if (hasil.tokenTidakValid) {
                    repoAuth.logout()
                    uiState.copy(sesiHabis = true)
                } else {
                    uiState.copy(hasilTes = hasil.pesanLengkap)
                }
            }
        }
    }

    fun logout() {
        repoAuth.logout()
        uiState = uiState.copy(sesiHabis = true)
    }
}