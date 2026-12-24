package com.example.bukuramadan.viewmodel.tilawah

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bukuramadan.repositori.HasilApi
import com.example.bukuramadan.repositori.RepositoryAuth
import com.example.bukuramadan.repositori.RepositoryTilawah
import com.example.bukuramadan.uicontroller.route.DestinasiTilawahEdit
import com.example.bukuramadan.viewmodel.validasi.ValidasiTilawah
import kotlinx.coroutines.launch
import com.example.bukuramadan.modeldata.Tilawah
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.decodeFromJsonElement

data class TilawahEditUiState(
    val form: FormTilawahState = FormTilawahState(),
    val errors: FormTilawahError = FormTilawahError(),
    val dataSiap: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null,
    val berhasil: Boolean = false,
    val sesiHabis: Boolean = false,
    val alertValidasi: Boolean = false
)

class TilawahEditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repo: RepositoryTilawah,
    private val repoAuth: RepositoryAuth
) : ViewModel() {
    private val id: Int = checkNotNull(savedStateHandle[DestinasiTilawahEdit.ID_ARG])

    var uiState by mutableStateOf(TilawahEditUiState())
        private set

    init {
        muatData()
    }

    fun muatData() {
        viewModelScope.launch {
            uiState = uiState.copy(error = null)
            when (val hasil = repo.getById(id)) {
                is HasilApi.Sukses -> {
                    val jsonElement = hasil.data.data
                    val data = jsonElement?.let {
                        runCatching {
                            jsonParser.decodeFromJsonElement<Tilawah>(it)
                        }.getOrNull()
                    }
                    uiState = if (data == null) {
                        uiState.copy(error = "Data tidak ditemukan")
                    } else {
                        uiState.copy(form = data.keForm(), dataSiap = true)
                    }
                }
                is HasilApi.Gagal -> tanganiGagal(hasil)
            }
        }
    }


    fun onFormChange(form: FormTilawahState) {
        val s = uiState
        val baru = form.bersih()
        uiState = s.copy(form = baru, errors = s.errors.bersihkan(s.form, baru), error = null)
    }

    fun simpan() {
        val s = uiState
        if (s.isLoading || !s.dataSiap) return

        val err = ValidasiTilawah.form(s.form)
        if (err.adaError) {
            uiState = s.copy(errors = err, alertValidasi = true)
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            when (val hasil = repo.update(id, s.form.keRequest())) {
                is HasilApi.Sukses -> uiState = uiState.copy(isLoading = false, berhasil = true)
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

    fun tutupAlert() {
        uiState = uiState.copy(alertValidasi = false)
    }
    private companion object {
        val jsonParser = Json { ignoreUnknownKeys = true }
    }
}