package com.proyekakhir.project_catatanperkuliahan.data

data class Catatan(
    val id: Int,
    val mataKuliah: String,
    val judul: String,
    val isi: String,
    val tanggal: String,
    val sudahDipelajari: Boolean = false
)

fun dataContohCatatan(): List<Catatan> = listOf(
    Catatan(
        id = 1,
        mataKuliah = "Pemrograman Berbasis Platform",
        judul = "Jetpack Compose",
        isi = "Jetpack Compose digunakan untuk membuat tampilan Android dengan Kotlin secara deklaratif.",
        tanggal = "2026-12-20"
    ),
    Catatan(
        id = 2,
        mataKuliah = "Basis Data",
        judul = "Normalisasi Database",
        isi = "Normalisasi membantu mengurangi duplikasi dan menjaga konsistensi data.",
        tanggal = "2026-12-19"
    ),
    Catatan(
        id = 3,
        mataKuliah = "Jaringan Komputer",
        judul = "REST API",
        isi = "REST API memungkinkan aplikasi bertukar data melalui HTTP.",
        tanggal = "2026-12-18"
    )
)