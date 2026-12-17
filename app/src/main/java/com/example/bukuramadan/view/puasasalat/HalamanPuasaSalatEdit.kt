package com.example.bukuramadan.view.puasasalat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bukuramadan.R
import com.example.bukuramadan.view.komponen.BarisJudul
import com.example.bukuramadan.view.komponen.DialogValidasi
import com.example.bukuramadan.view.komponen.TombolUtama
import com.example.bukuramadan.viewmodel.PenyediaViewModel
import com.example.bukuramadan.viewmodel.puasasalat.PuasaSalatEditViewModel

@Composable
fun HalamanPuasaSalatEdit(
    onKembali: () -> Unit,
    onBerhasil: () -> Unit,
    onKeLogin: () -> Unit,
    viewModel: PuasaSalatEditViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val s = viewModel.uiState
    val spasi = dimensionResource(R.dimen.spacing_field)

    LaunchedEffect(s.berhasil) { if (s.berhasil) onBerhasil() }
    LaunchedEffect(s.sesiHabis) { if (s.sesiHabis) onKeLogin() }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        BarisJudul(stringResource(R.string.ps_title_edit), onKembali)
        Spacer(Modifier.height(spasi))

        when {
            s.dataSiap -> {
                FormPuasaSalat(
                    form = s.form,
                    onChange = viewModel::onFormChange,
                    errors = s.errors,
                    tanggalTerkunci = true
                )

                s.error?.let {
                    Spacer(Modifier.height(spasi))
                    Text(it, color = MaterialTheme.colorScheme.error)
                }

                Spacer(Modifier.height(spasi))
                TombolUtama(
                    teks = stringResource(R.string.btn_simpan),
                    onClick = viewModel::simpan,
                    isLoading = s.isLoading
                )
            }

            s.error != null -> Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(s.error, color = MaterialTheme.colorScheme.error)
                Spacer(Modifier.height(8.dp))
                Button(onClick = viewModel::muatData) {
                    Text(stringResource(R.string.btn_coba_lagi))
                }
            }
            else -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
    }

    if (s.alertValidasi) DialogValidasi(onDismiss = viewModel::tutupAlert)
}