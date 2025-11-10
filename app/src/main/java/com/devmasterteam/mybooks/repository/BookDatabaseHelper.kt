package com.devmasterteam.mybooks.repository

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class BookDatabaseHelper (context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("")
    }

    override fun onUpgrade(
        p0: SQLiteDatabase,
        p1: Int,
        p2: Int
    ) {
        TODO("Not yet implemented")
    }

     companion object{
         private const val DATABASE_NAME = "booksDB"
         private const val DATABASE_VERSION = 1

         private const val CREATE_TABLE_BOOKS = """ 
             CREATE TABLE Books(
             Id INTEGER PRIMARY KEY AUTOINCREMENT,
             Title TEXT NOT NULL,
             Author TEXT NOT NULL,
             Genre TEXT NOT NULL,
             Fovorite INTEGER NOT NULL,
             );
         """
     }
}