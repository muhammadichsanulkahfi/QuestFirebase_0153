
package com.example.myapplication.view.route

import com.example.pampertemuan14.R

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes: Int = R.string.detail_siswa

    const val ITEM_ID_ARG = "idSiswa"
    val routeWithArgs: String = "$route/{$ITEM_ID_ARG}"
}



package com.example.myapplication.view.route

import com.example.pampertemuan14.R

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes: Int = R.string.detail_siswa

    const val ITEM_ID_ARG = "idSiswa"

    val routeWithArgs: String = "$route/{$ITEM_ID_ARG}"
}
