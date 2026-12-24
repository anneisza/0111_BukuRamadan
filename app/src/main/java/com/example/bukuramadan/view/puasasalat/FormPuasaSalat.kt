package com.example.bukuramadan.view.puasasalat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.bukuramadan.R
import com.example.bukuramadan.modeldata.CaraSalat
import com.example.bukuramadan.modeldata.NamaSalat
import com.example.bukuramadan.ui.theme.HijauUtama
import com.example.bukuramadan.util.Tanggal
import com.example.bukuramadan.view.komponen.KolomDropdown
import com.example.bukuramadan.view.komponen.KolomTeks
import com.example.bukuramadan.view.komponen.PemilihTanggal
import com.example.bukuramadan.viewmodel.puasasalat.FormPuasaSalatError
import com.example.bukuramadan.viewmodel.puasasalat.FormPuasaSalatState
import com.example.bukuramadan.viewmodel.puasasalat.SalatWajibForm
import com.example.bukuramadan.viewmodel.puasasalat.SunahForm
import androidx.compose.foundation.layout.fillMaxWidth
@Composable
fun FormPuasaSalat(
    form: FormPuasaSalatState,
    onChange: (FormPuasaSalatState) -> Unit,
    errors: FormPuasaSalatError,
    modifier: Modifier = Modifier,
    tanggalTerkunci: Boolean = false
) {
    val spasi = dimensionResource(R.dimen.spacing_field)
    val opsiPelaksanaan = listOf(CaraSalat.BERJAMAAH, CaraSalat.SENDIRI, CaraSalat.TIDAK)
    val warnaRadio = RadioButtonDefaults.colors(selectedColor = HijauUtama)

    Column(modifier) {
        if (tanggalTerkunci) {
            Text(
                text = stringResource(R.string.label_tanggal),
                style = MaterialTheme.typography.labelMedium
            )
            Text(
                text = Tanggal.lengkap(form.tanggal),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        } else {
            PemilihTanggal(
                label = stringResource(R.string.label_tanggal),
                nilai = form.tanggal,
                onPilih = { onChange(form.copy(tanggal = it)) },
                errorRes = errors.tanggal
            )
        }
        Spacer(Modifier.height(spasi))

        Text(
            text = stringResource(R.string.ps_label_puasa),
            style = MaterialTheme.typography.labelMedium
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = form.puasa,
                onClick = { onChange(form.copy(puasa = true)) },
                colors = warnaRadio
            )
            Text(stringResource(R.string.ps_opsi_ya))
            Spacer(Modifier.width(16.dp))
            RadioButton(
                selected = !form.puasa,
                onClick = { onChange(form.copy(puasa = false)) },
                colors = warnaRadio
            )
            Text(stringResource(R.string.ps_opsi_tidak))
        }
        if (!form.puasa) {
            KolomTeks(
                label = stringResource(R.string.ps_label_alasan_puasa),
                nilai = form.alasanTidakPuasa,
                onNilaiBerubah = { onChange(form.copy(alasanTidakPuasa = it.take(200))) },
                placeholder = stringResource(R.string.ps_hint_alasan_puasa),
                errorRes = errors.alasanPuasa
            )
        }
        Spacer(Modifier.height(spasi))

        Text(
            text = stringResource(R.string.ps_judul_salat_wajib),
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(8.dp))
        form.wajib.forEach { w ->
            BarisSalatWajib(
                w = w,
                errorRes = errors.alasanSalat[w.nama],
                opsi = opsiPelaksanaan,
                onUbah = { baru ->
                    onChange(
                        form.copy(wajib = form.wajib.map { if (it.nama == w.nama) baru else it })
                    )
                }
            )
            Spacer(Modifier.height(8.dp))
        }
        Spacer(Modifier.height(spasi))

        Text(
            text = stringResource(R.string.ps_judul_salat_sunah),
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(4.dp))
        form.sunah.forEach { s ->
            BarisSalatSunah(
                s = s,
                onUbah = { baru ->
                    onChange(
                        form.copy(sunah = form.sunah.map { if (it.nama == s.nama) baru else it })
                    )
                }
            )
        }
        Spacer(Modifier.height(spasi))

        KolomTeks(
            label = stringResource(R.string.ps_label_sunah_lain),
            nilai = form.sunahLain,
            onNilaiBerubah = { onChange(form.copy(sunahLain = it.take(30))) },
            errorRes = errors.sunahLain,
            placeholder = stringResource(R.string.ps_hint_sunah_lain)
        )
        Text(
            text = stringResource(R.string.ps_bantuan_sunah_lain),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun BarisSalatWajib(
    w: SalatWajibForm,
    errorRes: Int?,
    opsi: List<String>,
    onUbah: (SalatWajibForm) -> Unit
) {
    val warnaCek = CheckboxDefaults.colors(checkedColor = HijauUtama)
    val sudahSalat = w.pelaksanaan.isNotBlank() && w.pelaksanaan != CaraSalat.TIDAK

    Column {
        Text(
            text = w.nama,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold
        )
        KolomDropdown(
            nilai = w.pelaksanaan,
            opsi = opsi,
            onPilih = {
                onUbah(
                    if (it == CaraSalat.TIDAK) w.copy(pelaksanaan = it, sebelum = false, sesudah = false)
                    else w.copy(pelaksanaan = it)
                )
            },
            placeholder = stringResource(R.string.ps_hint_pelaksanaan),
            modifier = Modifier.fillMaxWidth()
        )
        if (sudahSalat) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = w.sebelum,
                    onCheckedChange = { onUbah(w.copy(sebelum = it)) },
                    colors = warnaCek
                )
                Text(stringResource(R.string.ps_qabliyah))
                if (w.nama in NamaSalat.adaBadiyah) {
                    Spacer(Modifier.width(16.dp))
                    Checkbox(
                        checked = w.sesudah,
                        onCheckedChange = { onUbah(w.copy(sesudah = it)) },
                        colors = warnaCek
                    )
                    Text(stringResource(R.string.ps_badiyah))
                }
            }
        }
        if (w.pelaksanaan == CaraSalat.TIDAK) {
            KolomTeks(
                label = stringResource(R.string.ps_label_alasan_salat),
                nilai = w.alasan,
                onNilaiBerubah = { onUbah(w.copy(alasan = it.take(200))) },
                placeholder = stringResource(R.string.ps_hint_alasan_salat),
                errorRes = errorRes
            )
        }
    }
}

@Composable
private fun BarisSalatSunah(s: SunahForm, onUbah: (SunahForm) -> Unit) {
    val warnaCek = CheckboxDefaults.colors(checkedColor = HijauUtama)
    val warnaRadio = RadioButtonDefaults.colors(selectedColor = HijauUtama)

    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(
            checked = s.dikerjakan,
            onCheckedChange = { onUbah(s.copy(dikerjakan = it)) },
            colors = warnaCek
        )
        Text(
            text = s.nama,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
        if (s.dikerjakan) {
            RadioButton(
                selected = s.cara == CaraSalat.JAMAAH,
                onClick = { onUbah(s.copy(cara = CaraSalat.JAMAAH)) },
                colors = warnaRadio
            )
            Text(stringResource(R.string.ps_opsi_jamaah), style = MaterialTheme.typography.bodyMedium)
            RadioButton(
                selected = s.cara == CaraSalat.SENDIRI,
                onClick = { onUbah(s.copy(cara = CaraSalat.SENDIRI)) },
                colors = warnaRadio
            )
            Text(stringResource(R.string.ps_opsi_sendiri), style = MaterialTheme.typography.bodyMedium)
        }
    }
}