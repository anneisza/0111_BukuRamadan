package com.example.bukuramadan.uicontroller.route

import com.example.bukuramadan.R

object DestinasiAmalanEdit : DestinasiNavigasi {
    override val route = "amalan/edit"
    override val titleRes = R.string.title_edit_amalan
    const val ID_ARG = "idAmalan"
    val routeWithArgs = "$route/{$ID_ARG}"
    fun buatRoute(id: Int) = "$route/$id"
}