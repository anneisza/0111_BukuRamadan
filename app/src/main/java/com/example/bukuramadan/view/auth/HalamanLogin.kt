package com.example.bukuramadan.view.auth

import androidx.compose.foundation.Image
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
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bukuramadan.R
import com.example.bukuramadan.view.komponen.DialogValidasi
import com.example.bukuramadan.view.komponen.KolomTeks
import com.example.bukuramadan.viewmodel.PenyediaViewModel
import com.example.bukuramadan.viewmodel.auth.LoginViewModel

@Composable
fun HalamanLogin(
    onLoginBerhasil: () -> Unit,
    onKeRegister: () -> Unit,
    viewModel: LoginViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val s = viewModel.uiState
    val spasi = dimensionResource(R.dimen.spacing_field)
    val bentukTombol = RoundedCornerShape(50)

    LaunchedEffect(s.berhasil) { if (s.berhasil) onLoginBerhasil() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(96.dp))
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
        Spacer(Modifier.height(32.dp))

        KolomTeks(
            label = stringResource(R.string.label_identifier),
            nilai = s.identifier,
            onNilaiBerubah = viewModel::onIdentifierChange,
            placeholder = stringResource(R.string.hint_identifier),
            errorRes = s.identifierError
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

        s.error?.let {
            Spacer(Modifier.height(spasi))
            Text(it, color = MaterialTheme.colorScheme.error)
        }

        Spacer(Modifier.height(spasi))
        Button(
            onClick = viewModel::login,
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
                Text(stringResource(R.string.btn_login))
            }
        }
        Spacer(Modifier.height(spasi))
        OutlinedButton(
            onClick = onKeRegister,
            shape = bentukTombol,
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensionResource(R.dimen.button_height))
        ) {
            Text(stringResource(R.string.link_to_register))
        }
    }

    if (s.alertValidasi) DialogValidasi(onDismiss = viewModel::tutupAlert)
}