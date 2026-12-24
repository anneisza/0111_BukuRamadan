package com.example.bukuramadan.view.ceramah

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.bukuramadan.R
import com.example.bukuramadan.modeldata.JenisCeramah
import com.example.bukuramadan.view.komponen.BarisChip
import com.example.bukuramadan.view.komponen.KolomTeks
import com.example.bukuramadan.view.komponen.PemilihFoto
import com.example.bukuramadan.view.komponen.PemilihTanggal
import com.example.bukuramadan.viewmodel.ceramah.FormCeramahError
import com.example.bukuramadan.viewmodel.ceramah.FormCeramahState

@Composable
fun FormCeramah(
    form: FormCeramahState,
    onChange: (FormCeramahState) -> Unit,
    errors: FormCeramahError,
    modifier: Modifier = Modifier,
    fotoLamaUrl: String? = null
) {
    val spasi = dimensionResource(R.dimen.spacing_field)

    Column(modifier) {
        Text(
            text = stringResource(R.string.label_jenis_ceramah),
            style = MaterialTheme.typography.labelMedium
        )
        Spacer(Modifier.height(4.dp))
        BarisChip(
            opsi = JenisCeramah.pilihan,
            terpilih = form.jenis,
            onPilih = { onChange(form.copy(jenis = it)) }
        )
        Spacer(Modifier.height(spasi))

        PemilihTanggal(
            label = stringResource(R.string.label_tanggal),
            nilai = form.tanggal,
            onPilih = { onChange(form.copy(tanggal = it)) },
            errorRes = errors.tanggal
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = stringResource(R.string.bantuan_catatan_harian),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(spasi))

        KolomTeks(
            label = stringResource(R.string.label_masjid),
            nilai = form.masjid,
            onNilaiBerubah = { onChange(form.copy(masjid = it)) },
            placeholder = stringResource(R.string.hint_masjid),
            errorRes = errors.masjid
        )
        Spacer(Modifier.height(spasi))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            KolomTeks(
                label = stringResource(R.string.label_nama_imam),
                nilai = form.imam,
                onNilaiBerubah = { onChange(form.copy(imam = it)) },
                placeholder = stringResource(R.string.hint_nama_imam),
                errorRes = errors.imam,
                modifier = Modifier.weight(1f)
            )
            KolomTeks(
                label = stringResource(R.string.label_penceramah),
                nilai = form.penceramah,
                onNilaiBerubah = { onChange(form.copy(penceramah = it)) },
                placeholder = stringResource(R.string.hint_penceramah),
                errorRes = errors.penceramah,
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(Modifier.height(spasi))

        Text(
            text = stringResource(R.string.label_isi_ceramah),
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(spasi))
        KolomTeks(
            label = stringResource(R.string.label_judul),
            nilai = form.judul,
            onNilaiBerubah = { onChange(form.copy(judul = it)) },
            placeholder = stringResource(R.string.hint_judul),
            errorRes = errors.judul
        )
        Spacer(Modifier.height(spasi))
        KolomTeks(
            label = stringResource(R.string.label_ringkasan),
            nilai = form.ringkasan,
            onNilaiBerubah = { onChange(form.copy(ringkasan = it)) },
            placeholder = stringResource(R.string.hint_ringkasan),
            errorRes = errors.ringkasan,
            barisMin = 5
        )
        Spacer(Modifier.height(spasi))

        Text(
            text = stringResource(R.string.label_foto_bukti),
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(8.dp))
        PemilihFoto(
            fotoBaru = form.fotoBaru,
            fotoUrl = fotoLamaUrl,
            onFotoDipilih = { onChange(form.copy(fotoBaru = it)) }
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = stringResource(R.string.bantuan_izin_foto),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}