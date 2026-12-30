package com.proyekakhir.project_catatanperkuliahan.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.proyekakhir.project_catatanperkuliahan.data.Catatan
import com.proyekakhir.project_catatanperkuliahan.data.CatatanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CatatanViewModel : ViewModel() {
    private val repository = CatatanRepository()

    private val _uiState = MutableStateFlow(
        CatatanUiState(
            daftarCatatan = repository.semuaCatatan.value
        )
    )

    val uiState: StateFlow<CatatanUiState> =
        _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.semuaCatatan.collect { daftar ->
                _uiState.update {
                    it.copy(daftarCatatan = daftar)
                }
            }
        }
    }

    fun ubahKataKunci(kataKunci: String) {
        _uiState.update {
            it.copy(kataKunci = kataKunci)
        }
    }

    fun ubahFilter(filter: FilterStatus) {
        _uiState.update {
            it.copy(filterStatus = filter)
        }
    }

    fun simpan(catatan: Catatan) {
        repository.simpan(catatan)
    }

    fun tandaiDipelajari(id: Int) {
        repository.tandaiDipelajari(id)
    }
}