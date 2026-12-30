package com.proyekakhir.project_catatanperkuliahan.viewmodel

import com.proyekakhir.project_catatanperkuliahan.data.Catatan

enum class FilterStatus(val label: String) {
    SEMUA("Semua"),
    BELUM_DIPELAJARI("Belum dipelajari"),
    SUDAH_DIPELAJARI("Sudah dipelajari")
}

data class CatatanUiState(
    val daftarCatatan: List<Catatan> = emptyList(),
    val kataKunci: String = "",
    val filterStatus: FilterStatus = FilterStatus.SEMUA
) {
    val hasilFilter: List<Catatan>
        get() = daftarCatatan.filter { catatan ->
            val cocokKataKunci =
                catatan.judul.contains(kataKunci, ignoreCase = true) ||
                        catatan.mataKuliah.contains(kataKunci, ignoreCase = true) ||
                        catatan.isi.contains(kataKunci, ignoreCase = true)

            val cocokStatus = when (filterStatus) {
                FilterStatus.SEMUA -> true
                FilterStatus.BELUM_DIPELAJARI -> !catatan.sudahDipelajari
                FilterStatus.SUDAH_DIPELAJARI -> catatan.sudahDipelajari
            }

            cocokKataKunci && cocokStatus
        }
}

