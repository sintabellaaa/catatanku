package com.example.catatanku.data

/**
 * Data class yang merepresentasikan entitas sebuah Catatan Kuliah.
 *
 * @property id Nomor identifikasi unik untuk setiap catatan.
 * @property judul Judul atau topik dari catatan kuliah.
 * @property isi Rincian atau isi lengkap dari catatan kuliah.
 */
data class Catatan(
    val id: Int,
    val judul: String,
    val isi: String
)