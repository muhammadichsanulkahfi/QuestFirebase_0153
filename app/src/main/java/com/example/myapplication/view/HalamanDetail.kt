
package com.example.myapplication.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.pampertemuan14.R
import com.example.myapplication.viewmodel.DetailViewModel
import com.example.myapplication.viewmodel.DetailUiSiswa
import com.example.myapplication.viewmodel.PenyediaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanDetail(
    idSiswa: Long,
    navigateBack: () -> Unit,
    navigateToEdit: (Long) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {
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
                title = stringResource(R.string.detail_siswa),
                canNavigateBack = true,
                navigateUp = navigateBack,
                scrollBehavior = scrollBehavior
            )
        }
    ) { innerPadding ->

        when (val status = viewModel.detailUiSiswa) {

            DetailUiSiswa.Loading -> {
                LoadingScreen(
                    modifier = Modifier.padding(innerPadding)
                )
            }

            DetailUiSiswa.Error -> {
                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .padding(16.dp)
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

            is DetailUiSiswa.Success -> {
                DetailSiswaBody(
                    nama = status.siswa.nama,
                    alamat = status.siswa.alamat,
                    telpon = status.siswa.telpon,
                    onEditClick = {
                        navigateToEdit(status.siswa.id)
                    },
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}

@Composable
fun DetailSiswaBody(
    nama: String,
    alamat: String,
    telpon: String,
    onEditClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Nama Siswa",
                    style = MaterialTheme.typography.labelLarge
                )

                Text(
                    text = nama,
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = "Alamat",
                    style = MaterialTheme.typography.labelLarge
                )

                Text(
                    text = alamat,
                    style = MaterialTheme.typography.bodyLarge
                )

                Text(
                    text = "Nomor Telepon",
                    style = MaterialTheme.typography.labelLarge
                )

                Text(
                    text = telpon,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        Button(
            onClick = onEditClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Edit Data Siswa")
        }
    }
}



