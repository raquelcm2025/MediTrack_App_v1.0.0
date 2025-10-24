package com.app.meditrackappv100.data.db

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class MediTrackDbHelper(ctx: Context) :
    SQLiteOpenHelper(ctx, "meditrack.db", null, 2) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE controls (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT NOT NULL,
                edad INTEGER NOT NULL,
                peso REAL NOT NULL,
                altura REAL NOT NULL,
                presion TEXT NOT NULL,
                comentario TEXT,
                imc REAL NOT NULL,
                fecha TEXT NOT NULL,
                hora TEXT NOT NULL
            );
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS controls")
        onCreate(db)
    }
}
