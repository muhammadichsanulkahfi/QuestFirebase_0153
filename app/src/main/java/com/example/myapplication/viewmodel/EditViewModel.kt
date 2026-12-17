
package com.example.myapplication.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.modeldata.DetailSiswa
import com.example.myapplication.modeldata.UIStateSiswa
import com.example.myapplication.modeldata.Siswa
import com.example.myapplication.repositori.RepositorySiswa
import kotlinx.coroutines.launch

class EditViewModel(
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var isError by mutableStateOf(false)
        private set

    private var idSiswa: Long = 0L

    private fun validasiInput(
        detailSiswa: DetailSiswa = uiStateSiswa.detailSiswa
    ): Boolean {
        return with(detailSiswa) {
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

    fun loadSiswa(id: Long) {
        viewModelScope.launch {
            isLoading = true
            isError = false
            idSiswa = id

            try {
                val siswa = repositorySiswa.getDataSiswa()
                    .find { it.id == id }

                if (siswa != null) {
                    updateUiState(
                        DetailSiswa(
                            nama = siswa.nama,
                            alamat = siswa.alamat,
                            telpon = siswa.telpon
                        )
                    )
                } else {
                    isError = true
                }
            } catch (e: Exception) {
                isError = true
            }

            isLoading = false
        }
    }

    suspend fun updateSiswa() {
        if (validasiInput() && idSiswa != 0L) {
            val siswa = Siswa(
                id = idSiswa,
                nama = uiStateSiswa.detailSiswa.nama,
                alamat = uiStateSiswa.detailSiswa.alamat,
                telpon = uiStateSiswa.detailSiswa.telpon
            )

            repositorySiswa.postDataSiswa(siswa)
        }
    }
}



package com.example.myapplication.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.modeldata.DetailSiswa
import com.example.myapplication.modeldata.UIStateSiswa
import com.example.myapplication.modeldata.Siswa
import com.example.myapplication.repositori.RepositorySiswa
import kotlinx.coroutines.launch

class EditViewModel(
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var isError by mutableStateOf(false)
        private set

    private var idSiswa: Long = 0L

    private fun validasiInput(
        detailSiswa: DetailSiswa = uiStateSiswa.detailSiswa
    ): Boolean {
        return with(detailSiswa) {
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

    fun loadSiswa(id: Long) {
        viewModelScope.launch {
            isLoading = true
            isError = false
            idSiswa = id

            try {
                val siswa = repositorySiswa.getDataSiswa()
                    .find { it.id == id }

                if (siswa != null) {
                    updateUiState(
                        DetailSiswa(
                            nama = siswa.nama,
                            alamat = siswa.alamat,
                            telpon = siswa.telpon
                        )
                    )
                } else {
                    isError = true
                }
            } catch (e: Exception) {
                isError = true
            } finally {
                isLoading = false
            }
        }
    }

    suspend fun updateSiswa() {
        if (validasiInput() && idSiswa != 0L) {
            val siswa = Siswa(
                id = idSiswa,
                nama = uiStateSiswa.detailSiswa.nama.trim(),
                alamat = uiStateSiswa.detailSiswa.alamat.trim(),
                telpon = uiStateSiswa.detailSiswa.telpon.trim()
            )

            repositorySiswa.postDataSiswa(siswa)
        }
    }
}

