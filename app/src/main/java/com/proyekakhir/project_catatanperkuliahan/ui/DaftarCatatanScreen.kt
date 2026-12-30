package com.proyekakhir.project_catatanperkuliahan.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.proyekakhir.project_catatanperkuliahan.data.Catatan

@Composable
fun BerandaScreen(
    daftarCatatan: List<Catatan>,
    onBukaCatatan: () -> Unit,
    onBukaReferensi: () -> Unit,
    onTambah: () -> Unit
) {
    // ghjghjf
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "Catatan Perkuliahan",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(8.dp))
        Text("Simpan materi dan tandai yang sudah dipelajari.")
        Spacer(Modifier.height(16.dp))

        Text("Jumlah catatan: ${daftarCatatan.size}")
        Text("Sudah dipelajari: ${daftarCatatan.count { it.sudahDipelajari }}")

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = onBukaCatatan,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buka daftar catatan")
        }

        Button(
            onClick = onTambah,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tambah catatan")
        }

        Button(
            onClick = onBukaReferensi,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buka referensi")
        }
    }
}

@Composable
fun DaftarCatatanScreen(
    daftarCatatan: List<Catatan>,
    onBukaDetail: (Int) -> Unit,
    onTambah: () -> Unit
) {
    var kataKunci by rememberSaveable { mutableStateOf("") }
    var filter by rememberSaveable { mutableStateOf("Semua") }

    val hasilFilter = daftarCatatan.filter { item ->
        val cocokKataKunci =
            item.judul.contains(kataKunci, ignoreCase = true) ||
                    item.mataKuliah.contains(kataKunci, ignoreCase = true) ||
                    item.isi.contains(kataKunci, ignoreCase = true)

        val cocokStatus = when (filter) {
            "Belum dipelajari" -> !item.sudahDipelajari
            "Sudah dipelajari" -> item.sudahDipelajari
            else -> true
        }

        cocokKataKunci && cocokStatus
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Daftar Catatan",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        OutlinedTextField(
            value = kataKunci,
            onValueChange = { kataKunci = it },
            label = { Text("Cari judul, isi, atau mata kuliah") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        androidx.compose.foundation.layout.Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            listOf("Semua", "Belum dipelajari", "Sudah dipelajari")
                .forEach { pilihan ->
                    FilterChip(
                        selected = filter == pilihan,
                        onClick = { filter = pilihan },
                        label = { Text(pilihan) }
                    )
                }
        }

        Button(
            onClick = onTambah,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tambah catatan")
        }

        if (hasilFilter.isEmpty()) {
            Text("Catatan tidak ditemukan. Coba kata kunci atau filter lain.")
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 10.dp)
            ) {
                items(
                    items = hasilFilter,
                    key = { it.id }
                ) { item ->
                    ElevatedCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onBukaDetail(item.id)
                            }
                    ) {
                        Column(Modifier.padding(14.dp)) {
                            Text(
                                text = item.judul,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = item.mataKuliah,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(item.tanggal)
                            Text(
                                if (item.sudahDipelajari) {
                                    "Sudah dipelajari"
                                } else {
                                    "Belum dipelajari"
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ReferensiScreen() {
    val contohReferensi = listOf(
        "Pemrograman Android dengan Kotlin",
        "Dasar-Dasar Basis Data",
        "Pengantar Jaringan Komputer"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Referensi Kuliah",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text("Contoh referensi lokal. Pencarian Open Library masuk Modul 6.")

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 12.dp)
        ) {
            items(contohReferensi) { judul ->
                ElevatedCard(Modifier.fillMaxWidth()) {
                    Text(
                        text = judul,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}