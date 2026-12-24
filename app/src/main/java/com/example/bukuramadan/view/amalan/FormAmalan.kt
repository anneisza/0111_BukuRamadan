package com.example.bukuramadan.view.amalan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.bukuramadan.R
import com.example.bukuramadan.modeldata.JenisAmalan
import com.example.bukuramadan.view.komponen.BarisChip
import com.example.bukuramadan.view.komponen.KolomDropdown
import com.example.bukuramadan.view.komponen.KolomTeks
import com.example.bukuramadan.view.komponen.PemilihTanggal
import com.example.bukuramadan.viewmodel.amalan.FormAmalanError
import com.example.bukuramadan.viewmodel.amalan.FormAmalanState

private val OPSI_DZIKIR = listOf(
    "Dzikir Pagi / Petang",
    "Istighfar",
    "Tasbih, Tahmid & Takbir",
    "Shalawat Nabi",
    "Tahlil & Hauqalah"
)

@Composable
fun FormAmalan(
    form: FormAmalanState,
    onChange: (FormAmalanState) -> Unit,
    errors: FormAmalanError,
    modifier: Modifier = Modifier
) {
    val spasi = dimensionResource(R.dimen.spacing_field)

    Column(modifier) {
        PemilihTanggal(
            label = stringResource(R.string.label_tanggal),
            nilai = form.tanggal,
            onPilih = { onChange(form.copy(tanggal = it)) },
            errorRes = errors.tanggal
        )
        Spacer(Modifier.height(spasi))

        Text(
            text = stringResource(R.string.label_kategori),
            style = MaterialTheme.typography.labelMedium
        )
        Spacer(Modifier.height(4.dp))
        BarisChip(
            opsi = JenisAmalan.pilihanForm,
            terpilih = form.jenis,
            onPilih = { onChange(form.copy(jenis = it, nama = "")) }
        )
        Spacer(Modifier.height(spasi))

        when (form.jenis) {
            JenisAmalan.DZIKIR -> {
                Text(
                    text = stringResource(R.string.label_bacaan_dzikir),
                    style = MaterialTheme.typography.labelMedium
                )
                Spacer(Modifier.height(4.dp))
                KolomDropdown(
                    nilai = form.nama,
                    opsi = OPSI_DZIKIR,
                    onPilih = { onChange(form.copy(nama = it)) },
                    placeholder = stringResource(R.string.hint_bacaan_dzikir)
                )
                errors.nama?.let {
                    Text(
                        text = stringResource(it),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                Spacer(Modifier.height(spasi))
            }
            JenisAmalan.KEGIATAN_POSITIF -> {
                KolomTeks(
                    label = stringResource(R.string.label_nama_amalan),
                    nilai = form.nama,
                    onNilaiBerubah = { onChange(form.copy(nama = it)) },
                    placeholder = stringResource(R.string.hint_nama_amalan),
                    errorRes = errors.nama
                )
                Spacer(Modifier.height(spasi))
            }
            JenisAmalan.INFAK -> {
                KolomTeks(
                    label = stringResource(R.string.label_nominal),
                    nilai = form.nominal,
                    onNilaiBerubah = { onChange(form.copy(nominal = it)) },
                    placeholder = stringResource(R.string.hint_nominal),
                    errorRes = errors.nominal,
                    bantuan = stringResource(R.string.bantuan_nominal),
                    prefix = "Rp ",
                    tipeKeyboard = KeyboardType.Number
                )
                Spacer(Modifier.height(spasi))
            }
        }

        KolomTeks(
            label = stringResource(R.string.label_keterangan),
            nilai = form.keterangan,
            onNilaiBerubah = { onChange(form.copy(keterangan = it)) },
            errorRes = errors.keterangan,
            placeholder = stringResource(R.string.hint_keterangan),
            barisMin = 3
        )
    }
}
