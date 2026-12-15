package com.example.bukuramadan.view.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bukuramadan.R
import com.example.bukuramadan.view.komponen.DialogValidasi
import com.example.bukuramadan.view.komponen.KolomTeks
import com.example.bukuramadan.viewmodel.PenyediaViewModel
import com.example.bukuramadan.viewmodel.auth.RegisterViewModel

@Composable
fun HalamanRegister(
    onRegisterBerhasil: () -> Unit,
    onKeLogin: () -> Unit,
    viewModel: RegisterViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val s = viewModel.uiState
    val spasi = dimensionResource(R.dimen.spacing_field)
    val bentukTombol = RoundedCornerShape(50)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(48.dp))
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = stringResource(R.string.app_name),
            modifier = Modifier.size(75.dp)
        )
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(25.dp))

        KolomTeks(
            label = stringResource(R.string.label_email),
            nilai = s.email,
            onNilaiBerubah = viewModel::onEmailChange,
            placeholder = stringResource(R.string.hint_email),
            errorRes = s.emailError,
            tipeKeyboard = KeyboardType.Email
        )
        Spacer(Modifier.height(spasi))
        KolomTeks(
            label = stringResource(R.string.label_password),
            nilai = s.password,
            onNilaiBerubah = viewModel::onPasswordChange,
            placeholder = stringResource(R.string.hint_password),
            errorRes = s.passwordError,
            sandi = true
        )
        Spacer(Modifier.height(spasi))
        KolomTeks(
            label = stringResource(R.string.label_nama),
            nilai = s.nama,
            onNilaiBerubah = viewModel::onNamaChange,
            placeholder = stringResource(R.string.hint_nama),
            errorRes = s.namaError
        )
        Spacer(Modifier.height(spasi))
        KolomTeks(
            label = stringResource(R.string.label_username),
            nilai = s.username,
            onNilaiBerubah = viewModel::onUsernameChange,
            placeholder = stringResource(R.string.hint_username),
            errorRes = s.usernameError
        )

        s.error?.let {
            Spacer(Modifier.height(spasi))
            Text(it, color = MaterialTheme.colorScheme.error)
        }

        Spacer(Modifier.height(spasi))
        Button(
            onClick = viewModel::register,
            enabled = !s.isLoading,
            shape = bentukTombol,
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensionResource(R.dimen.button_height))
        ) {
            if (s.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    color = MaterialTheme.colorScheme.onPrimary,
                    strokeWidth = 2.dp
                )
            } else {
                Text(stringResource(R.string.btn_register))
            }
        }
        Spacer(Modifier.height(spasi))
        OutlinedButton(
            onClick = onKeLogin,
            shape = bentukTombol,
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensionResource(R.dimen.button_height))
        ) {
            Text(stringResource(R.string.link_to_login))
        }
    }

    if (s.alertValidasi) DialogValidasi(onDismiss = viewModel::tutupAlert)

    if (s.berhasil) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text(stringResource(R.string.register_berhasil_title)) },
            text = { Text(stringResource(R.string.register_berhasil_message)) },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.tutupBerhasil()
                    onRegisterBerhasil()
                }) { Text(stringResource(R.string.btn_ok)) }
            }
        )
    }
}