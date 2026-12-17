package com.example.bukuramadan.uicontroller.route

import com.example.bukuramadan.R

object DestinasiCeramahDetail : DestinasiNavigasi {
    override val route = "ceramah/detail"
    override val titleRes = R.string.title_detail_ceramah
    const val ID_ARG = "idCeramah"
    val routeWithArgs = "$route/{$ID_ARG}"
    fun buatRoute(id: Int) = "$route/$id"
}