
package com.example.myapplication.view.route

import com.example.pampertemuan14.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "item_edit"
    override val titleRes: Int = R.string.edit_siswa

    const val ITEM_ID_ARG = "idSiswa"
    val routeWithArgs: String = "$route/{$ITEM_ID_ARG}"
}




package com.example.myapplication.view.route

import com.example.pampertemuan14.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "item_edit"
    override val titleRes: Int = R.string.edit_siswa

    const val ITEM_ID_ARG = "idSiswa"

    val routeWithArgs: String = "$route/{$ITEM_ID_ARG}"
}
