package com.example.catatanku.ui

import com.example.catatanku.data.Catatan

sealed interface CatatanEvent {
    data class JudulBerubah(val nilai: String) : CatatanEvent
    data class IsiBerubah(val nilai: String) : CatatanEvent
    data object Simpan : CatatanEvent
    data class Hapus(val id: Long) : CatatanEvent
    data class MulaiUbah(val catatan: Catatan) : CatatanEvent
    data object BatalUbah : CatatanEvent
    data class NamaBerubah(val nilai: String) : CatatanEvent
    data object SimpanNama : CatatanEvent
    data class TampilkanIsiBerubah(val nilai: Boolean) : CatatanEvent
}