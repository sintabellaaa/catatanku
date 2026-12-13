package com.example.catatanku.ui

import com.example.catatanku.data.Catatan

data class CatatanUiState(
    val daftar: List<Catatan> = emptyList(),
    val judulInput: String = "",
    val isiInput: String = "",
    val namaInput: String = "",
    val namaTersimpan: String = "",
    val tampilkanIsi: Boolean = true,
    val catatanYangDiedit: Catatan? = null,
    val sedangMemuat: Boolean = false,
    val pesan: String? = null
)
