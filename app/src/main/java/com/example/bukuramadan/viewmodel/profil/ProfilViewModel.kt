package com.example.bukuramadan.viewmodel.profil

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bukuramadan.modeldata.UserData
import com.example.bukuramadan.repositori.HasilApi
import com.example.bukuramadan.repositori.RepositoryAuth
import com.example.bukuramadan.repositori.RepositoryProfil
import kotlinx.coroutines.launch

data class ProfilUiState(
    val user: UserData = UserData(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val sesiHabis: Boolean = false
)

class ProfilViewModel(
    private val repoAuth: RepositoryAuth,
    private val repoProfil: RepositoryProfil
) : ViewModel() {
    var uiState by mutableStateOf(ProfilUiState(user = repoAuth.dataUser()))
        private set

    fun muat() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            when (val hasil = repoProfil.ambilProfil()) {
                is HasilApi.Sukses -> uiState = uiState.copy(
                    isLoading = false,
                    user = hasil.data.data ?: uiState.user
                )
                is HasilApi.Gagal -> {
                    if (hasil.tokenTidakValid) {
                        repoAuth.logout()
                        uiState = uiState.copy(isLoading = false, sesiHabis = true)
                    } else {
                        uiState = uiState.copy(isLoading = false, error = hasil.pesanLengkap)
                    }
                }
            }
        }
    }

    fun logout() {
        repoAuth.logout()
        uiState = uiState.copy(sesiHabis = true)
    }
}