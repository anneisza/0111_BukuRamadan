
package com.example.bukuramadan.view.tilawah

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.bukuramadan.R
import com.example.bukuramadan.modeldata.JenisRange
import com.example.bukuramadan.ui.theme.GarisAbu
import com.example.bukuramadan.ui.theme.HijauUtama
import com.example.bukuramadan.util.DaftarSurah
import com.example.bukuramadan.view.komponen.BarisChip
import com.example.bukuramadan.view.komponen.KolomPencarian
import com.example.bukuramadan.view.komponen.KolomTeks
import com.example.bukuramadan.view.komponen.PemilihTanggal
import com.example.bukuramadan.viewmodel.tilawah.FormTilawahError
import com.example.bukuramadan.viewmodel.tilawah.FormTilawahState
import com.example.bukuramadan.viewmodel.tilawah.jumlah

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FormTilawah(
    form: FormTilawahState,
    onChange: (FormTilawahState) -> Unit,
    errors: FormTilawahError,
    modifier: Modifier = Modifier,
    izinkanMultiSurah: Boolean = true
) {
    val spasi = dimensionResource(R.dimen.spacing_field)
    val isAyat = form.jenis == JenisRange.AYAT
    val jumlah = form.jumlah()
    var tampilDialogSurah by remember { mutableStateOf(false) }

    Column(modifier) {
        PemilihTanggal(
            label = stringResource(R.string.label_tanggal),
            nilai = form.tanggal,
            onPilih = { onChange(form.copy(tanggal = it)) },
            errorRes = errors.tanggal
        )

        Spacer(Modifier.height(spasi))

        Text(
            text = stringResource(R.string.label_surah),
            style = MaterialTheme.typography.labelMedium
        )

        Spacer(Modifier.height(4.dp))

        OutlinedButton(
            onClick = { tampilDialogSurah = true },
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(
                1.dp,
                if (errors.surah != null) {
                    MaterialTheme.colorScheme.error
                } else {
                    GarisAbu
                }
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Text(
                text = form.surahGabungan.ifBlank {
                    stringResource(R.string.hint_pilih_surah)
                },
                color = if (form.surahTerpilih.isEmpty()) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
                modifier = Modifier.weight(1f)
            )

            Icon(
                Icons.Default.ArrowDropDown,
                contentDescription = null
            )
        }

        errors.surah?.let {
            Text(
                text = stringResource(it),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        if (form.surahTerpilih.isNotEmpty()) {
            Spacer(Modifier.height(6.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                form.surahTerpilih.forEach { nama ->
                    InputChip(
                        selected = true,
                        onClick = {
                            onChange(
                                form.copy(
                                    surahTerpilih = form.surahTerpilih - nama
                                )
                            )
                        },
                        label = { Text(nama) },
                        trailingIcon = {
                            Icon(
                                Icons.Default.Close,
                                contentDescription = null
                            )
                        }
                    )
                }
            }
        }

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
                if (it != form.jenis) {
                    onChange(
                        form.copy(
                            jenis = it,
                            awal = "",
                            akhir = "",
                            satuSuratPenuh = false
                        )
                    )
                }
            }
        )

        Spacer(Modifier.height(spasi))

        if (isAyat && !form.isMultiSurah && form.surahTerpilih.size == 1) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable {
                    val baruPenuh = !form.satuSuratPenuh
                    val info = DaftarSurah.cari(form.surahTerpilih.first())

                    onChange(
                        form.copy(
                            satuSuratPenuh = baruPenuh,
                            awal = if (baruPenuh) "1" else "",
                            akhir = if (baruPenuh && info != null) {
                                info.jumlahAyat.toString()
                            } else {
                                ""
                            }
                        )
                    )
                }
            ) {
                Checkbox(
                    checked = form.satuSuratPenuh,
                    onCheckedChange = null,
                    colors = CheckboxDefaults.colors(
                        checkedColor = HijauUtama
                    )
                )

                Text(
                    text = stringResource(R.string.label_satu_surat_penuh),
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(Modifier.height(8.dp))
        }

        if (isAyat && (form.isMultiSurah || form.satuSuratPenuh)) {
            Text(
                text = stringResource(
                    R.string.bantuan_multi_surah,
                    form.surahTerpilih.size,
                    jumlah ?: 0
                ),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = HijauUtama
            )

            Spacer(Modifier.height(spasi))
        } else {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KolomTeks(
                    label = stringResource(
                        if (isAyat) {
                            R.string.label_ayat_awal
                        } else {
                            R.string.label_halaman_awal
                        }
                    ),
                    nilai = form.awal,
                    onNilaiBerubah = {
                        onChange(form.copy(awal = it))
                    },
                    errorRes = errors.awal,
                    tipeKeyboard = KeyboardType.Number,
                    modifier = Modifier.weight(1f)
                )

                KolomTeks(
                    label = stringResource(
                        if (isAyat) {
                            R.string.label_ayat_akhir
                        } else {
                            R.string.label_halaman_akhir
                        }
                    ),
                    nilai = form.akhir,
                    onNilaiBerubah = {
                        onChange(form.copy(akhir = it))
                    },
                    errorRes = errors.akhir,
                    tipeKeyboard = KeyboardType.Number,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(4.dp))

            Text(
                text = if (jumlah != null) {
                    stringResource(
                        if (isAyat) {
                            R.string.bantuan_jumlah_ayat
                        } else {
                            R.string.bantuan_jumlah_halaman
                        },
                        jumlah
                    )
                } else {
                    stringResource(
                        if (isAyat) {
                            R.string.bantuan_rentang_ayat
                        } else {
                            R.string.bantuan_rentang_halaman
                        }
                    )
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(Modifier.height(spasi))
        }

        KolomTeks(
            label = stringResource(R.string.label_catatan),
            nilai = form.catatan,
            onNilaiBerubah = {
                onChange(form.copy(catatan = it))
            },
            placeholder = stringResource(R.string.hint_catatan),
            errorRes = errors.catatan,
            barisMin = 3
        )
    }

    if (tampilDialogSurah) {
        DialogPilihSurah(
            terpilih = form.surahTerpilih,
            izinkanMulti = izinkanMultiSurah,
            onUbah = { daftarBaru: List<String> ->
                onChange(
                    form.copy(
                        surahTerpilih = daftarBaru,
                        satuSuratPenuh = false,
                        awal = "",
                        akhir = ""
                    )
                )
            },
            onTutup = {
                tampilDialogSurah = false
            }
        )
    }
}

@Composable
private fun DialogPilihSurah(
    terpilih: List<String>,
    izinkanMulti: Boolean,
    onUbah: (List<String>) -> Unit,
    onTutup: () -> Unit
) {
    var cari by remember { mutableStateOf("") }

    val hasil = remember(cari) {
        val q = cari.trim()

        if (q.isEmpty()) {
            DaftarSurah.semua
        } else {
            DaftarSurah.semua.filter {
                it.nama.contains(q, ignoreCase = true) ||
                        it.nomor.toString() == q
            }
        }
    }

    AlertDialog(
        onDismissRequest = onTutup,
        title = {
            Text(stringResource(R.string.title_dialog_surah))
        },
        text = {
            Column {
                KolomPencarian(
                    nilai = cari,
                    onNilaiBerubah = { cari = it },
                    placeholder = stringResource(
                        R.string.hint_cari_nama_surah
                    )
                )

                Spacer(Modifier.height(8.dp))

                LazyColumn(
                    Modifier.heightIn(max = 320.dp)
                ) {
                    items(
                        hasil,
                        key = { it.nomor }
                    ) { surah ->
                        val dicentang = surah.nama in terpilih

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    if (izinkanMulti) {
                                        val baru = if (dicentang) {
                                            terpilih - surah.nama
                                        } else {
                                            terpilih + surah.nama
                                        }

                                        onUbah(baru)
                                    } else {
                                        onUbah(listOf(surah.nama))
                                        onTutup()
                                    }
                                }
                                .padding(vertical = 6.dp)
                        ) {
                            Checkbox(
                                checked = dicentang,
                                onCheckedChange = null,
                                colors = CheckboxDefaults.colors(
                                    checkedColor = HijauUtama
                                )
                            )

                            Text(
                                text = "${surah.nomor}. ${surah.nama} (${surah.jumlahAyat} ayat)",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onTutup) {
                Text(stringResource(R.string.btn_selesai))
            }
        }
    )
}
