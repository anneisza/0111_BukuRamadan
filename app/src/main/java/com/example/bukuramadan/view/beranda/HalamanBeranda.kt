package com.example.bukuramadan.view.beranda

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bukuramadan.R
import com.example.bukuramadan.viewmodel.PenyediaViewModel
import com.example.bukuramadan.viewmodel.beranda.BerandaViewModel

@Composable
fun HalamanBeranda(
    onKeLogin: () -> Unit,
    viewModel: BerandaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val s = viewModel.uiState
    val bentukTombol = RoundedCornerShape(50)

    LaunchedEffect(s.sesiHabis) { if (s.sesiHabis) onKeLogin() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.salam_beranda, s.nama.substringBefore(" ")),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(8.dp))
        Text("Beranda sementara")
        Spacer(Modifier.height(24.dp))

        Button(
            onClick = viewModel::tesSesi,
            shape = bentukTombol,
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.btn_tes_sesi)) }

        s.hasilTes?.let {
            Spacer(Modifier.height(12.dp))
            Text(it)
        }

        Spacer(Modifier.height(12.dp))
        OutlinedButton(
            onClick = viewModel::logout,
            shape = bentukTombol,
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.btn_logout)) }
    }
}