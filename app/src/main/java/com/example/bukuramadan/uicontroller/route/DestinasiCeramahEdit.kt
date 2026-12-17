package com.example.bukuramadan.uicontroller.route

import com.example.bukuramadan.R

object DestinasiCeramahEdit : DestinasiNavigasi {
    override val route = "ceramah/edit"
    override val titleRes = R.string.title_edit_ceramah
    const val ID_ARG = "idCeramah"
    val routeWithArgs = "$route/{$ID_ARG}"
    fun buatRoute(id: Int) = "$route/$id"
}