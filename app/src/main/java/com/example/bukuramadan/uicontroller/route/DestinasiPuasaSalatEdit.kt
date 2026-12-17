package com.example.bukuramadan.uicontroller.route

import com.example.bukuramadan.R

object DestinasiPuasaSalatEdit : DestinasiNavigasi {
    override val route = "puasasalat/edit"
    override val titleRes = R.string.ps_title_edit
    const val ID_ARG = "idPuasa"
    val routeWithArgs = "$route/{$ID_ARG}"
    fun buatRoute(id: Int) = "$route/$id"
}