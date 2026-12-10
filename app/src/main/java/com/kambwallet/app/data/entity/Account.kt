package com.kambwallet.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "accounts")
data class Account(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val splitPercent: Double,
    val balance: Double = 0.0,
    val colorHex: String = "#4CAF50"
)
