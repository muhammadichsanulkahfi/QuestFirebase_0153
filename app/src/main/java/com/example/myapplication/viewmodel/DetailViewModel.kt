package com.example.myapplication.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.modeldata.Siswa
import com.example.myapplication.repositori.RepositorySiswa
import kotlinx.coroutines.launch

sealed interface DetailUiSiswa {
    data class Success(val siswa: Siswa) : DetailUiSiswa
    object Error : DetailUiSiswa
    object Loading : DetailUiSiswa
}

class DetailViewModel(
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    var detailUiSiswa: DetailUiSiswa by mutableStateOf(
        DetailUiSiswa.Loading
    )
        private set

    fun loadSiswa(id: Long) {
        viewModelScope.launch {
            detailUiSiswa = DetailUiSiswa.Loading

            detailUiSiswa = try {
                val siswa = repositorySiswa.getDataSiswa()
                    .find { it.id == id }

                if (siswa != null) {
                    DetailUiSiswa.Success(siswa)
                } else {
                    DetailUiSiswa.Error
                }
            } catch (e: Exception) {
                DetailUiSiswa.Error
            }
        }
    }
}




package com.example.myapplication.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.modeldata.Siswa
import com.example.myapplication.repositori.RepositorySiswa
import kotlinx.coroutines.launch

sealed interface DetailUiSiswa {
    data class Success(val siswa: Siswa) : DetailUiSiswa
    object Error : DetailUiSiswa
    object Loading : DetailUiSiswa
}

class DetailViewModel(
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    var detailUiSiswa: DetailUiSiswa by mutableStateOf(
        DetailUiSiswa.Loading
    )
        private set

    fun loadSiswa(id: Long) {
        viewModelScope.launch {
            detailUiSiswa = DetailUiSiswa.Loading

            detailUiSiswa = try {
                val siswa = repositorySiswa.getDataSiswa()
                    .find { it.id == id }

                if (siswa != null) {
                    DetailUiSiswa.Success(siswa)
                } else {
                    DetailUiSiswa.Error
                }
            } catch (e: Exception) {
                DetailUiSiswa.Error
            }
        }
    }
}
