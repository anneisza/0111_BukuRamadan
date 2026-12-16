package com.example.bukuramadan.uicontroller.route

import com.example.bukuramadan.R

object DestinasiTilawahEdit : DestinasiNavigasi {
    override val route = "tilawah/edit"
    override val titleRes = R.string.title_edit_tilawah
    const val ID_ARG = "idTilawah"
    val routeWithArgs = "$route/{$ID_ARG}"
    fun buatRoute(id: Int) = "$route/$id"
}