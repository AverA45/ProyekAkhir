package com.proyekakhir.project_catatanperkuliahan.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.proyekakhir.project_catatanperkuliahan.data.Catatan

@Composable
fun DetailCatatanScreen(
    catatan: Catatan?,
    onKembali: () -> Unit,
    onEdit: () -> Unit,
    onTandaiDipelajari: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        TextButton(onClick = onKembali) {
            Text("← Kembali")
        }

        if (catatan == null) {
            Text("Catatan tidak ditemukan")
            return
        }

        Text(catatan.mataKuliah, color = MaterialTheme.colorScheme.primary)
        Text(
            catatan.judul,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(catatan.tanggal)

        Spacer(Modifier.height(16.dp))
        Text(catatan.isi)

        Spacer(Modifier.height(16.dp))
        Text(
            if (catatan.sudahDipelajari) "Status: sudah dipelajari"
            else "Status: belum dipelajari"
        )

        if (!catatan.sudahDipelajari) {
            Button(
                onClick = onTandaiDipelajari,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Tandai sudah dipelajari")
            }
        }

        Button(
            onClick = onEdit,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Edit catatan")
        }
    }
}

@Composable
fun FormCatatanScreen(
    catatanAwal: Catatan?,
    onKembali: () -> Unit,
    onSimpan: (Catatan) -> Unit
) {
    var mataKuliah by remember(catatanAwal?.id) {
        mutableStateOf(catatanAwal?.mataKuliah.orEmpty())
    }
    var judul by remember(catatanAwal?.id) {
        mutableStateOf(catatanAwal?.judul.orEmpty())
    }
    var isi by remember(catatanAwal?.id) {
        mutableStateOf(catatanAwal?.isi.orEmpty())
    }
    var tanggal by remember(catatanAwal?.id) {
        mutableStateOf(catatanAwal?.tanggal ?: "2026-12-21")
    }
    var pesanError by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        TextButton(onClick = onKembali) {
            Text("← Kembali")
        }

        Text(
            text = if (catatanAwal == null) "Tambah Catatan" else "Edit Catatan",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        OutlinedTextField(
            value = mataKuliah,
            onValueChange = { mataKuliah = it },
            label = { Text("Mata kuliah") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul catatan") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = isi,
            onValueChange = { isi = it },
            label = { Text("Isi catatan") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 4
        )

        OutlinedTextField(
            value = tanggal,
            onValueChange = { tanggal = it },
            label = { Text("Tanggal (YYYY-MM-DD)") },
            modifier = Modifier.fillMaxWidth()
        )

        if (pesanError.isNotBlank()) {
            Text(
                text = pesanError,
                color = MaterialTheme.colorScheme.error
            )
        }

        Button(
            onClick = {
                pesanError = when {
                    mataKuliah.isBlank() -> "Mata kuliah wajib diisi"
                    judul.isBlank() -> "Judul wajib diisi"
                    isi.isBlank() -> "Isi catatan wajib diisi"
                    !runCatching {
                        java.time.LocalDate.parse(tanggal)
                    }.isSuccess -> "Tanggal harus berformat YYYY-MM-DD"
                    else -> ""
                }

                if (pesanError.isBlank()) {
                    onSimpan(
                        Catatan(
                            id = catatanAwal?.id ?: 0,
                            mataKuliah = mataKuliah.trim(),
                            judul = judul.trim(),
                            isi = isi.trim(),
                            tanggal = tanggal.trim(),
                            sudahDipelajari = catatanAwal?.sudahDipelajari ?: false
                        )
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Simpan")
        }
    }
}