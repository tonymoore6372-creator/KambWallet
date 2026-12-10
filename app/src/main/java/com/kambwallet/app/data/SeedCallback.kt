package com.kambwallet.app.data

import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

/**
 * Seeds the default KambWallet accounts the first time the database is created:
 * Give 10%, Saving 10%, Business 50%, Personal 30%.
 */
class SeedCallback : RoomDatabase.Callback() {
    override fun onCreate(db: SupportSQLiteDatabase) {
        super.onCreate(db)
        db.execSQL("INSERT INTO accounts (name, splitPercent, balance, colorHex) VALUES ('Give', 10.0, 0.0, '#2196F3')")
        db.execSQL("INSERT INTO accounts (name, splitPercent, balance, colorHex) VALUES ('Saving', 10.0, 0.0, '#4CAF50')")
        db.execSQL("INSERT INTO accounts (name, splitPercent, balance, colorHex) VALUES ('Business', 50.0, 0.0, '#FF9800')")
        db.execSQL("INSERT INTO accounts (name, splitPercent, balance, colorHex) VALUES ('Personal', 30.0, 0.0, '#9C27B0')")
    }
}
