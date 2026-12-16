package com.example.bukuramadan.viewmodel.amalan

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bukuramadan.repositori.HasilApi
import com.example.bukuramadan.repositori.RepositoryAmalan
import com.example.bukuramadan.repositori.RepositoryAuth
import com.example.bukuramadan.viewmodel.validasi.ValidasiAmalan
import kotlinx.coroutines.launch

data class AmalanEntryUiState(
    val form: FormAmalanState = FormAmalanState(),
    val errors: FormAmalanError = FormAmalanError(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val berhasil: Boolean = false,
    val sesiHabis: Boolean = false,
    val alertValidasi: Boolean = false
)

class AmalanEntryViewModel(
    private val repo: RepositoryAmalan,
    private val repoAuth: RepositoryAuth
) : ViewModel() {
    var uiState by mutableStateOf(AmalanEntryUiState())
        private set

    fun onFormChange(form: FormAmalanState) {
        val s = uiState
        val baru = form.bersih()
        uiState = s.copy(form = baru, errors = s.errors.bersihkan(s.form, baru), error = null)
    }

    fun simpan() {
        val s = uiState
        if (s.isLoading) return

        val err = ValidasiAmalan.form(s.form)
        if (err.adaError) {
            uiState = s.copy(errors = err, alertValidasi = true)
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            when (val hasil = repo.create(s.form.keRequest())) {
                is HasilApi.Sukses -> uiState = uiState.copy(isLoading = false, berhasil = true)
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

    fun tutupAlert() {
        uiState = uiState.copy(alertValidasi = false)
    }
}