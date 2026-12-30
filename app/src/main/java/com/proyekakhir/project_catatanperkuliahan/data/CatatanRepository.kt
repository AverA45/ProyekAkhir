package com.proyekakhir.project_catatanperkuliahan.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CatatanRepository {
    private val _semuaCatatan =
        MutableStateFlow(dataContohCatatan())

    val semuaCatatan: StateFlow<List<Catatan>> =
        _semuaCatatan.asStateFlow()

    fun simpan(catatan: Catatan) {
        val daftarBaru = _semuaCatatan.value.toMutableList()

        if (catatan.id == 0) {
            val idBaru = (daftarBaru.maxOfOrNull { it.id } ?: 0) + 1
            daftarBaru.add(catatan.copy(id = idBaru))
        } else {
            val index = daftarBaru.indexOfFirst { it.id == catatan.id }

            if (index >= 0) {
                daftarBaru[index] = catatan
            } else {
                daftarBaru.add(catatan)
            }
        }

        _semuaCatatan.value = daftarBaru
    }

    fun tandaiDipelajari(id: Int) {
        val daftarBaru = _semuaCatatan.value.map { catatan ->
            if (catatan.id == id) {
                catatan.copy(sudahDipelajari = true)
            } else {
                catatan
            }
        }

        _semuaCatatan.value = daftarBaru
    }
}