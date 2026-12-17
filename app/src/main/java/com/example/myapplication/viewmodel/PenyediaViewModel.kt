
package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.myapplication.repositori.AplikasiDataSiswa

object PenyediaViewModel {

    val Factory: ViewModelProvider.Factory =
        object : ViewModelProvider.Factory {

            override fun <T : ViewModel> create(
                modelClass: Class<T>,
                extras: CreationExtras
            ): T {

                val aplikasi = checkNotNull(
                    extras[
                        ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY
                    ]
                ) as AplikasiDataSiswa

                val repository = aplikasi.container.repositorySiswa

                return when {

                    modelClass.isAssignableFrom(HomeViewModel::class.java) -> {
                        HomeViewModel(repository) as T
                    }

                    modelClass.isAssignableFrom(EntryViewModel::class.java) -> {
                        EntryViewModel(repository) as T
                    }

                    modelClass.isAssignableFrom(DetailViewModel::class.java) -> {
                        DetailViewModel(repository) as T
                    }

                    modelClass.isAssignableFrom(EditViewModel::class.java) -> {
                        EditViewModel(repository) as T
                    }

                    else -> throw IllegalArgumentException(
                        "ViewModel tidak ditemukan"
                    )
                }
            }
        }
}



package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.myapplication.repositori.AplikasiDataSiswa

object PenyediaViewModel {

    val Factory: ViewModelProvider.Factory =
        object : ViewModelProvider.Factory {

            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(
                modelClass: Class<T>,
                extras: CreationExtras
            ): T {

                val aplikasi = checkNotNull(
                    extras[
                        ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY
                    ]
                ) as AplikasiDataSiswa

                val repository =
                    aplikasi.container.repositorySiswa

                return when {
                    modelClass.isAssignableFrom(HomeViewModel::class.java) -> {
                        HomeViewModel(repository) as T
                    }

                    modelClass.isAssignableFrom(EntryViewModel::class.java) -> {
                        EntryViewModel(repository) as T
                    }

                    modelClass.isAssignableFrom(DetailViewModel::class.java) -> {
                        DetailViewModel(repository) as T
                    }

                    modelClass.isAssignableFrom(EditViewModel::class.java) -> {
                        EditViewModel(repository) as T
                    }

                    else -> throw IllegalArgumentException(
                        "ViewModel tidak ditemukan"
                    )
                }
            }
        }
}
