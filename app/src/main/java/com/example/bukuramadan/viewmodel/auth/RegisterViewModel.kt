package com.example.bukuramadan.viewmodel.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bukuramadan.modeldata.RegisterRequest
import com.example.bukuramadan.repositori.HasilApi
import com.example.bukuramadan.repositori.RepositoryAuth
import com.example.bukuramadan.viewmodel.validasi.ValidasiAuth
import kotlinx.coroutines.launch

data class RegisterUiState(
    val email: String = "",
    val password: String = "",
    val nama: String = "",
    val username: String = "",
    val emailError: Int? = null,
    val passwordError: Int? = null,
    val namaError: Int? = null,
    val usernameError: Int? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val berhasil: Boolean = false,
    val alertValidasi: Boolean = false
)

class RegisterViewModel(private val repo: RepositoryAuth) : ViewModel() {
    var uiState by mutableStateOf(RegisterUiState())
        private set

    fun onEmailChange(v: String) {
        uiState = uiState.copy(email = v, emailError = null, error = null)
    }

    fun onPasswordChange(v: String) {
        uiState = uiState.copy(password = v, passwordError = null, error = null)
    }

    fun onNamaChange(v: String) {
        uiState = uiState.copy(nama = v, namaError = null, error = null)
    }

    fun onUsernameChange(v: String) {
        uiState = uiState.copy(username = v, usernameError = null, error = null)
    }

    fun register() {
        val s = uiState
        if (s.isLoading) return

        val eErr = ValidasiAuth.email(s.email)
        val pErr = ValidasiAuth.passwordRegister(s.password)
        val nErr = ValidasiAuth.nama(s.nama)
        val uErr = ValidasiAuth.username(s.username)

        if (eErr != null || pErr != null || nErr != null || uErr != null) {
            uiState = s.copy(
                emailError = eErr,
                passwordError = pErr,
                namaError = nErr,
                usernameError = uErr,
                alertValidasi = true
            )
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            val req = RegisterRequest(
                nama = s.nama.trim(),
                username = s.username.trim(),
                email = s.email.trim(),
                password = s.password
            )
            uiState = when (val hasil = repo.register(req)) {
                is HasilApi.Sukses -> uiState.copy(isLoading = false, berhasil = true)
                is HasilApi.Gagal -> uiState.copy(isLoading = false, error = hasil.pesanLengkap)
            }
        }
    }

    fun tutupAlert() {
        uiState = uiState.copy(alertValidasi = false)
    }

    // Dipanggil saat dialog sukses ditutup: bersihkan form
    fun tutupBerhasil() {
        uiState = RegisterUiState()
    }
}