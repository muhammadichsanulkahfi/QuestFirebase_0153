package com.example.myapplication.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.myapplication.modeldata.DetailSiswa
import com.example.myapplication.modeldata.UIStateSiswa
import com.example.myapplication.modeldata.toDataSiswa
import com.example.myapplication.repositori.RepositorySiswa

class EntryViewModel(
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    /* Fungsi untuk memvalidasi input */
    private fun validasiInput(
        uiState: DetailSiswa = uiStateSiswa.detailSiswa
    ): Boolean {
        return with(uiState) {
            nama.isNotBlank() &&
                    alamat.isNotBlank() &&
                    telpon.isNotBlank()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = validasiInput(detailSiswa)
        )
    }

    /* Fungsi untuk menyimpan data yang di-entry */
    suspend fun addSiswa() {
        if (validasiInput()) {
            repositorySiswa.postDataSiswa(
                uiStateSiswa.detailSiswa.toDataSiswa()
            )
        }
    }
}




package com.example.myapplication.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.myapplication.modeldata.DetailSiswa
import com.example.myapplication.modeldata.UIStateSiswa
import com.example.myapplication.modeldata.toDataSiswa
import com.example.myapplication.repositori.RepositorySiswa

class EntryViewModel(
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    private fun validasiInput(
        uiState: DetailSiswa = uiStateSiswa.detailSiswa
    ): Boolean {
        return with(uiState) {
            nama.isNotBlank() &&
                    alamat.isNotBlank() &&
                    telpon.filter { it.isDigit() }.length in 10..15
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = validasiInput(detailSiswa)
        )
    }

    suspend fun addSiswa() {
        if (validasiInput()) {
            val dataSiswa = uiStateSiswa.detailSiswa.copy(
                nama = uiStateSiswa.detailSiswa.nama.trim(),
                alamat = uiStateSiswa.detailSiswa.alamat.trim(),
                telpon = uiStateSiswa.detailSiswa.telpon.trim()
            )

            repositorySiswa.postDataSiswa(
                dataSiswa.toDataSiswa()
            )
        }
    }
}
