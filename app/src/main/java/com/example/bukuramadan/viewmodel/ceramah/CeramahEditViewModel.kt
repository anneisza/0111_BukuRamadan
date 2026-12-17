package com.example.bukuramadan.viewmodel.ceramah

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bukuramadan.R
import com.example.bukuramadan.repositori.HasilApi
import com.example.bukuramadan.repositori.RepositoryAuth
import com.example.bukuramadan.repositori.RepositoryCeramah
import com.example.bukuramadan.uicontroller.route.DestinasiCeramahEdit
import com.example.bukuramadan.util.Konfig
import com.example.bukuramadan.viewmodel.validasi.ValidasiCeramah
import kotlinx.coroutines.launch

data class CeramahEditUiState(
    val form: FormCeramahState = FormCeramahState(),
    val errors: FormCeramahError = FormCeramahError(),
    val fotoLamaUrl: String? = null,
    val dataSiap: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null,
    val berhasil: Boolean = false,
    val sesiHabis: Boolean = false,
    val alertValidasi: Boolean = false
)

class CeramahEditViewModel(
    savedStateHandle: SavedStateHandle,
    private val context: Context,
    private val repo: RepositoryCeramah,
    private val repoAuth: RepositoryAuth
) : ViewModel() {
    private val id: Int = checkNotNull(savedStateHandle[DestinasiCeramahEdit.ID_ARG])

    var uiState by mutableStateOf(CeramahEditUiState())
        private set

    init {
        muatData()
    }

    fun muatData() {
        viewModelScope.launch {
            uiState = uiState.copy(error = null)
            when (val hasil = repo.getById(id)) {
                is HasilApi.Sukses -> {
                    val data = hasil.data.data
                    uiState = if (data == null) {
                        uiState.copy(error = context.getString(R.string.data_gakketemu))
                    } else {
                        uiState.copy(
                            form = data.keForm(),
                            fotoLamaUrl = Konfig.urlFile(data.fotoBukti),
                            dataSiap = true
                        )
                    }
                }
                is HasilApi.Gagal -> tanganiGagal(hasil)
            }
        }
    }

    fun onFormChange(form: FormCeramahState) {
        val s = uiState
        uiState = s.copy(form = form, errors = s.errors.bersihkan(s.form, form), error = null)
    }

    fun simpan() {
        val s = uiState
        if (s.isLoading || !s.dataSiap) return

        val err = ValidasiCeramah.form(s.form)
        if (err.adaError) {
            uiState = s.copy(errors = err, alertValidasi = true)
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            when (val hasil = repo.update(id, s.form.keRequest(), s.form.fotoBaru)) {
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
}