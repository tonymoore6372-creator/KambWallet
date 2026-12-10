package com.kambwallet.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class TransactionType { DEPOSIT_SPLIT, EXPENSE }

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val accountId: Long,
    val depositId: Long? = null,
    val amount: Double,
    val type: TransactionType,
    val category: String = "",
    val note: String = "",
    val date: Long
)
