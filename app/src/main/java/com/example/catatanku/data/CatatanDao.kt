package com.example.catatanku.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CatatanDao {
    @Query("SELECT * FROM catatan ORDER BY dibuat_pada DESC")
    fun amatiSemua(): Flow<List<Catatan>>

    @Insert
    suspend fun sisipkan(catatan: Catatan)

    @Update
    suspend fun perbarui(catatan: Catatan)

    @Query("DELETE FROM catatan WHERE id = :id")
    suspend fun hapusById(id: Long)
}