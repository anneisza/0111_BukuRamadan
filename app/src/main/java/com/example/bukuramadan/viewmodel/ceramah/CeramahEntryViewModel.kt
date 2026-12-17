package com.example.bukuramadan.viewmodel.ceramah

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bukuramadan.repositori.HasilApi
import com.example.bukuramadan.repositori.RepositoryAuth
import com.example.bukuramadan.repositori.RepositoryCeramah
import com.example.bukuramadan.viewmodel.validasi.ValidasiCeramah
import kotlinx.coroutines.launch

data class CeramahEntryUiState(
    val form: FormCeramahState = FormCeramahState(),
    val errors: FormCeramahError = FormCeramahError(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val berhasil: Boolean = false,
    val sesiHabis: Boolean = false,
    val alertValidasi: Boolean = false
)

class CeramahEntryViewModel(
    private val repo: RepositoryCeramah,
    private val repoAuth: RepositoryAuth
) : ViewModel() {
    var uiState by mutableStateOf(CeramahEntryUiState())
        private set

    fun onFormChange(form: FormCeramahState) {
        val s = uiState
        uiState = s.copy(form = form, errors = s.errors.bersihkan(s.form, form), error = null)
    }

    fun simpan() {
        val s = uiState
        if (s.isLoading) return

        val err = ValidasiCeramah.form(s.form)
        if (err.adaError) {
            uiState = s.copy(errors = err, alertValidasi = true)
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            when (val hasil = repo.create(s.form.keRequest(), s.form.fotoBaru)) {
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