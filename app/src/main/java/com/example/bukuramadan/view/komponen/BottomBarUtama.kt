package com.example.bukuramadan.view.komponen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.bukuramadan.ui.theme.AbuMuda
import com.example.bukuramadan.ui.theme.HijauUtama
import com.example.bukuramadan.ui.theme.TeksGelap
import com.example.bukuramadan.uicontroller.route.DestinasiAmalan
import com.example.bukuramadan.uicontroller.route.DestinasiBeranda
import com.example.bukuramadan.uicontroller.route.DestinasiCeramah
import com.example.bukuramadan.uicontroller.route.DestinasiPuasaSalat
import com.example.bukuramadan.uicontroller.route.DestinasiTilawah
import androidx.compose.material.icons.filled.Home

private data class ItemBar(
    val route: String,
    val ikon: ImageVector,
    val labelRes: Int
)

private val daftarItem = listOf(
    ItemBar(DestinasiBeranda.route, Icons.Default.Home, DestinasiBeranda.titleRes),
    ItemBar(DestinasiPuasaSalat.route, Icons.Default.Edit, DestinasiPuasaSalat.titleRes),
    ItemBar(DestinasiCeramah.route, Icons.Default.RecordVoiceOver, DestinasiCeramah.titleRes),
    ItemBar(DestinasiTilawah.route, Icons.AutoMirrored.Filled.MenuBook, DestinasiTilawah.titleRes),
    ItemBar(DestinasiAmalan.route, Icons.Default.VolunteerActivism, DestinasiAmalan.titleRes)
)

@Composable
fun BottomBarUtama(
    ruteSekarang: String?,
    onPilih: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = HijauUtama,
        shape = RoundedCornerShape(40.dp),
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            daftarItem.forEach { item ->
                val aktif = ruteSekarang == item.route ||
                        ruteSekarang?.startsWith(item.route + "/") == true
                IkonBar(item = item, aktif = aktif, onClick = { onPilih(item.route) })
            }
        }
    }
}

@Composable
private fun IkonBar(item: ItemBar, aktif: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(44.dp)
            .clip(CircleShape)
            .background(if (aktif) Color.White else AbuMuda)
            .border(if (aktif) 2.dp else 1.dp, TeksGelap, CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = item.ikon,
            contentDescription = stringResource(item.labelRes),
            tint = TeksGelap
        )
    }
}