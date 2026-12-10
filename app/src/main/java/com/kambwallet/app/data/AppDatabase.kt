package com.kambwallet.app.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.kambwallet.app.data.dao.AccountDao
import com.kambwallet.app.data.dao.DepositDao
import com.kambwallet.app.data.dao.TransactionDao
import com.kambwallet.app.data.entity.Account
import com.kambwallet.app.data.entity.Deposit
import com.kambwallet.app.data.entity.Transaction

@Database(
    entities = [Account::class, Deposit::class, Transaction::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun accountDao(): AccountDao
    abstract fun depositDao(): DepositDao
    abstract fun transactionDao(): TransactionDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kambwallet.db"
                ).addCallback(SeedCallback())
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
