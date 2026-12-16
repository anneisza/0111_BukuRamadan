package com.example.bukuramadan.view.tilawah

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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.bukuramadan.R
import com.example.bukuramadan.modeldata.JenisRange
import com.example.bukuramadan.view.komponen.BarisChip
import com.example.bukuramadan.view.komponen.KolomTeks
import com.example.bukuramadan.view.komponen.PemilihTanggal
import com.example.bukuramadan.viewmodel.tilawah.FormTilawahError
import com.example.bukuramadan.viewmodel.tilawah.FormTilawahState
import com.example.bukuramadan.viewmodel.tilawah.jumlah

@Composable
fun FormTilawah(
    form: FormTilawahState,
    onChange: (FormTilawahState) -> Unit,
    errors: FormTilawahError,
    modifier: Modifier = Modifier
) {
    val spasi = dimensionResource(R.dimen.spacing_field)
    val isAyat = form.jenis == JenisRange.AYAT
    val jumlah = form.jumlah()

    Column(modifier) {
        PemilihTanggal(
            label = stringResource(R.string.label_tanggal),
            nilai = form.tanggal,
            onPilih = { onChange(form.copy(tanggal = it)) },
            errorRes = errors.tanggal
        )
        Spacer(Modifier.height(spasi))

        KolomTeks(
            label = stringResource(R.string.label_surah),
            nilai = form.surah,
            onNilaiBerubah = { onChange(form.copy(surah = it)) },
            placeholder = stringResource(R.string.hint_surah),
            errorRes = errors.surah
        )
        Spacer(Modifier.height(spasi))

        Text(
            text = stringResource(R.string.label_catat_berdasarkan),
            style = MaterialTheme.typography.labelMedium
        )
        Spacer(Modifier.height(4.dp))
        BarisChip(
            opsi = JenisRange.pilihan,
            terpilih = form.jenis,
            onPilih = {
                if (it != form.jenis) onChange(form.copy(jenis = it, awal = "", akhir = ""))
            }
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = stringResource(R.string.bantuan_pilih_range),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(spasi))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            KolomTeks(
                label = stringResource(
                    if (isAyat) R.string.label_ayat_awal else R.string.label_halaman_awal
                ),
                nilai = form.awal,
                onNilaiBerubah = { onChange(form.copy(awal = it)) },
                errorRes = errors.awal,
                tipeKeyboard = KeyboardType.Number,
                modifier = Modifier.weight(1f)
            )
            KolomTeks(
                label = stringResource(
                    if (isAyat) R.string.label_ayat_akhir else R.string.label_halaman_akhir
                ),
                nilai = form.akhir,
                onNilaiBerubah = { onChange(form.copy(akhir = it)) },
                errorRes = errors.akhir,
                tipeKeyboard = KeyboardType.Number,
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(Modifier.height(4.dp))
        Text(
            text = if (jumlah != null) {
                stringResource(
                    if (isAyat) R.string.bantuan_jumlah_ayat else R.string.bantuan_jumlah_halaman,
                    jumlah
                )
            } else {
                stringResource(
                    if (isAyat) R.string.bantuan_rentang_ayat else R.string.bantuan_rentang_halaman
                )
            },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(spasi))

        KolomTeks(
            label = stringResource(R.string.label_catatan),
            nilai = form.catatan,
            onNilaiBerubah = { onChange(form.copy(catatan = it)) },
            placeholder = stringResource(R.string.hint_catatan),
            barisMin = 3
        )
    }
}