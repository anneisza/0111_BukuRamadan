package com.example.bukuramadan.uicontroller.route

import com.example.bukuramadan.R

object DestinasiPuasaSalatDetail : DestinasiNavigasi {
    override val route = "puasasalat/detail"
    override val titleRes = R.string.ps_title_detail
    const val ID_ARG = "idPuasa"
    val routeWithArgs = "$route/{$ID_ARG}"
    fun buatRoute(id: Int) = "$route/$id"
}