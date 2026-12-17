package com.example.bukuramadan.viewmodel.puasasalat

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bukuramadan.repositori.HasilApi
import com.example.bukuramadan.repositori.RepositoryAuth
import com.example.bukuramadan.repositori.RepositoryPuasaSalat
import com.example.bukuramadan.viewmodel.validasi.ValidasiPuasaSalat
import kotlinx.coroutines.launch

data class PuasaSalatEntryUiState(
    val form: FormPuasaSalatState = FormPuasaSalatState(),
    val errors: FormPuasaSalatError = FormPuasaSalatError(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val berhasil: Boolean = false,
    val sesiHabis: Boolean = false,
    val alertValidasi: Boolean = false
)

class PuasaSalatEntryViewModel(
    private val repo: RepositoryPuasaSalat,
    private val repoAuth: RepositoryAuth
) : ViewModel() {
    var uiState by mutableStateOf(PuasaSalatEntryUiState())
        private set

    fun onFormChange(form: FormPuasaSalatState) {
        val s = uiState
        uiState = s.copy(form = form, errors = s.errors.bersihkan(s.form, form), error = null)
    }

    fun simpan() {
        val s = uiState
        if (s.isLoading) return

        val err = ValidasiPuasaSalat.form(s.form)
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