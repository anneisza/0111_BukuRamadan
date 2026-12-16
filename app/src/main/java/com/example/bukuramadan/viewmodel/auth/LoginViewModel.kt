package com.example.bukuramadan.viewmodel.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bukuramadan.modeldata.LoginRequest
import com.example.bukuramadan.repositori.HasilApi
import com.example.bukuramadan.repositori.RepositoryAuth
import com.example.bukuramadan.viewmodel.validasi.ValidasiAuth
import kotlinx.coroutines.launch

data class LoginUiState(
    val identifier: String = "",
    val password: String = "",
    val identifierError: Int? = null,
    val passwordError: Int? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val berhasil: Boolean = false,
    val alertValidasi: Boolean = false
)

class LoginViewModel(private val repo: RepositoryAuth) : ViewModel() {
    var uiState by mutableStateOf(LoginUiState())
        private set

    fun onIdentifierChange(v: String) {
        uiState = uiState.copy(identifier = v, identifierError = null, error = null)
    }

    fun onPasswordChange(v: String) {
        uiState = uiState.copy(password = v, passwordError = null, error = null)
    }

    fun login() {
        val s = uiState
        if (s.isLoading) return

        val iErr = ValidasiAuth.identifier(s.identifier)
        val pErr = ValidasiAuth.passwordLogin(s.password)
        if (iErr != null || pErr != null) {
            uiState = s.copy(identifierError = iErr, passwordError = pErr, alertValidasi = true)
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            val req = LoginRequest(identifier = s.identifier.trim(), password = s.password)
            uiState = when (val hasil = repo.login(req)) {
                is HasilApi.Sukses -> uiState.copy(isLoading = false, berhasil = true)
                is HasilApi.Gagal -> uiState.copy(isLoading = false, error = hasil.pesanLengkap)
            }
        }
    }

    fun tutupAlert() {
        uiState = uiState.copy(alertValidasi = false)
    }
}