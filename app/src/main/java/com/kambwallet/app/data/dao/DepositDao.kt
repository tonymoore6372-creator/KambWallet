package com.kambwallet.app.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.kambwallet.app.data.entity.Deposit
import kotlinx.coroutines.flow.Flow

@Dao
interface DepositDao {
    @Insert
    suspend fun insert(deposit: Deposit): Long

    @Query("SELECT * FROM deposits ORDER BY date DESC")
    fun getAll(): Flow<List<Deposit>>
}
