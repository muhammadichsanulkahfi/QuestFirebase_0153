
package com.example.myapplication.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

import com.example.pampertemuan14.R
import com.example.myapplication.viewmodel.EditViewModel
import com.example.myapplication.viewmodel.PenyediaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanEdit(
    idSiswa: Long,
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {
    val coroutineScope = rememberCoroutineScope()

    val scrollBehavior =
        TopAppBarDefaults.enterAlwaysScrollBehavior()

    LaunchedEffect(idSiswa) {
        viewModel.loadSiswa(idSiswa)
    }

    Scaffold(
        modifier = modifier.nestedScroll(
            scrollBehavior.nestedScrollConnection
        ),
        topBar = {
            SiswaTopAppBar(
                title = stringResource(R.string.edit_siswa),
                canNavigateBack = true,
                navigateUp = navigateBack,
                scrollBehavior = scrollBehavior
            )
        }
    ) { innerPadding ->

        when {
            viewModel.isLoading -> {
                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxWidth()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                }
            }

            viewModel.isError -> {
                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("Data siswa tidak ditemukan.")

                    Button(
                        onClick = {
                            viewModel.loadSiswa(idSiswa)
                        }
                    ) {
                        Text("Coba Lagi")
                    }
                }
            }

            else -> {
                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    FormTambahSiswa(
                        detailSiswa = viewModel.uiStateSiswa.detailSiswa,
                        onValueChange = viewModel::updateUiState,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Button(
                        onClick = {
                            coroutineScope.launch {
                                try {
                                    viewModel.updateSiswa()
                                    navigateBack()
                                } catch (e: Exception) {
                                    // Gagal menyimpan perubahan.
                                }
                            }
                        },
                        enabled = viewModel.uiStateSiswa.isEntryValid,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Simpan Perubahan")
                    }
                }
            }
        }
    }
}




package com.example.myapplication.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

import com.example.pampertemuan14.R
import com.example.myapplication.viewmodel.EditViewModel
import com.example.myapplication.viewmodel.PenyediaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanEdit(
    idSiswa: Long,
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {
    val coroutineScope = rememberCoroutineScope()
    val saveError = remember { mutableStateOf(false) }

    val scrollBehavior =
        TopAppBarDefaults.enterAlwaysScrollBehavior()

    LaunchedEffect(idSiswa) {
        viewModel.loadSiswa(idSiswa)
    }

    Scaffold(
        modifier = modifier.nestedScroll(
            scrollBehavior.nestedScrollConnection
        ),
        topBar = {
            SiswaTopAppBar(
                title = stringResource(R.string.edit_siswa),
                canNavigateBack = true,
                navigateUp = navigateBack,
                scrollBehavior = scrollBehavior
            )
        }
    ) { innerPadding ->

        when {
            viewModel.isLoading -> {
                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxWidth()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                }
            }

            viewModel.isError -> {
                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("Data siswa tidak ditemukan.")

                    Button(
                        onClick = {
                            viewModel.loadSiswa(idSiswa)
                        }
                    ) {
                        Text("Coba Lagi")
                    }
                }
            }

            else -> {
                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    FormTambahSiswa(
                        detailSiswa = viewModel.uiStateSiswa.detailSiswa,
                        onValueChange = viewModel::updateUiState,
                        modifier = Modifier.fillMaxWidth()
                    )

                    if (saveError.value) {
                        Text("Gagal menyimpan perubahan. Silakan coba lagi.")
                    }

                    Button(
                        onClick = {
                            coroutineScope.launch {
                                try {
                                    viewModel.updateSiswa()
                                    navigateBack()
                                } catch (e: Exception) {
                                    saveError.value = true
                                }
                            }
                        },
                        enabled = viewModel.uiStateSiswa.isEntryValid,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Simpan Perubahan")
                    }
                }
            }
        }
    }
}


