package com.example.catatanku.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.catatanku.data.Catatan
import com.example.catatanku.ui.theme.CatatanKuliahTheme

/**
 * CatatanScreen adalah Composable tingkat layar (Screen) yang bertanggung jawab
 * untuk mengambil State dari [CatatanViewModel] dan meneruskannya ke [CatatanContent].
 */
@Composable
fun CatatanScreen(viewModel: CatatanViewModel = viewModel()) {
    // Mengumpulkan StateFlow menjadi Compose State secara lifecycle-aware
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    CatatanContent(state = state, onEvent = viewModel::onEvent)
}

/**
 * CatatanContent adalah Stateless Composable yang menampilkan UI berdasarkan [state]
 * dan mengirimkan tindakan pengguna melalui callback [onEvent].
 */
@Composable
fun CatatanContent(
    state: CatatanUiState,
    onEvent: (CatatanEvent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Judul utama layar
        Text("Catatan Kuliah", style = MaterialTheme.typography.headlineSmall)

        // Deskripsi penjelas aplikasi
        Text(
            "Layar membaca state. Tombol hanya mengirim event ke ViewModel.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Input text untuk Judul Catatan
        OutlinedTextField(
            value = state.judulInput,
            onValueChange = { onEvent(CatatanEvent.JudulBerubah(it)) },
            label = { Text("Judul") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        // Input text untuk Isi Catatan
        OutlinedTextField(
            value = state.isiInput,
            onValueChange = { onEvent(CatatanEvent.IsiBerubah(it)) },
            label = { Text("Isi catatan") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 2
        )

        // Tombol Simpan Catatan
        Button(
            onClick = { onEvent(CatatanEvent.Simpan) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Simpan")
        }

        // Menampilkan pesan status atau error jika ada
        state.pesan?.let { pesan ->
            val gagal = pesan.contains("kosong", ignoreCase = true)
            Text(
                text = pesan,
                color = if (gagal) {
                    MaterialTheme.colorScheme.error
                } else {
                    MaterialTheme.colorScheme.primary
                },
                fontWeight = FontWeight.Medium
            )
        }

        // Komponen daftar catatan
        DaftarCatatan(state = state, onEvent = onEvent)
    }
}

/**
 * Composable privat untuk menampilkan daftar catatan, indikator loading, atau pesan kosong.
 */
@Composable
private fun DaftarCatatan(
    state: CatatanUiState,
    onEvent: (CatatanEvent) -> Unit
) {
    when {
        // Jika sedang memuat data awal
        state.sedangMemuat -> CircularProgressIndicator()

        // Jika daftar catatan kosong
        state.daftar.isEmpty() -> Text("Belum ada catatan.")

        // Jika data catatan tersedia
        else -> state.daftar.forEach { catatan ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .padding(12.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(catatan.judul, fontWeight = FontWeight.SemiBold)
                        if (catatan.isi.isNotBlank()) {
                            Text(catatan.isi)
                        }
                    }
                    TextButton(onClick = { onEvent(CatatanEvent.Hapus(catatan.id)) }) {
                        Text("Hapus")
                    }
                }
            }
        }
    }
}

/**
 * Source Code Preview: Menampilkan preview normal dengan data catatan terisi.
 */
@Preview(showBackground = true, name = "Normal State Preview")
@Composable
private fun CatatanContentPreview() {
    CatatanKuliahTheme {
        CatatanContent(
            state = CatatanUiState(
                sedangMemuat = false,
                daftar = listOf(
                    Catatan(id = 1, judul = "Pemrograman Mobile", isi = "Materi Jetpack Compose & State Management"),
                    Catatan(id = 2, judul = "Basis Data", isi = "Normalisasi dan Relasi Tabel")
                )
            ),
            onEvent = {}
        )
    }
}

/**
 * Source Code Preview: Menampilkan preview saat aplikasi sedang memuat (Loading State).
 */
@Preview(showBackground = true, name = "Loading State Preview")
@Composable
private fun CatatanLoadingPreview() {
    CatatanKuliahTheme {
        CatatanContent(
            state = CatatanUiState(
                sedangMemuat = true,
                daftar = emptyList()
            ),
            onEvent = {}
        )
    }
}

/**
 * Source Code Preview: Menampilkan preview saat terjadi pesan error validasi (Error State).
 */
@Preview(showBackground = true, name = "Error State Preview")
@Composable
private fun CatatanErrorPreview() {
    CatatanKuliahTheme {
        CatatanContent(
            state = CatatanUiState(
                sedangMemuat = false,
                daftar = emptyList(),
                pesan = "Judul tidak boleh kosong"
            ),
            onEvent = {}
        )
    }
}