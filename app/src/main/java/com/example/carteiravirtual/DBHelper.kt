package com.example.carteiravirtual


import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME = "CarteiraDB.db"
        const val DATABASE_VERSION = 1
        const val TABLE_NAME = "recursos"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = "CREATE TABLE $TABLE_NAME " +
                "(ID INTEGER PRIMARY KEY AUTOINCREMENT, Moeda TEXT, Saldo REAL)"
        db.execSQL(createTable)

        val moedasIniciais = listOf("BRL", "USD", "EUR", "BTC", "ETH")
        for (moeda in moedasIniciais) {
            val values = ContentValues().apply {
                put("Moeda", moeda)
                put("Saldo", 0.0)
            }
            db.insert(TABLE_NAME, null, values)
        }
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun getSaldo(moeda: String): Double {
        val db = this.readableDatabase
        val cursor = db.query(
            TABLE_NAME,
            arrayOf("Saldo"),
            "Moeda = ?",
            arrayOf(moeda),
            null, null, null
        )

        var saldo = 0.0
        with(cursor) {
            if (moveToFirst()) {
                saldo = getDouble(getColumnIndexOrThrow("Saldo"))
            }
        }
        cursor.close()
        db.close()
        return saldo
    }

    fun atualizarSaldo(moeda: String, novoSaldo: Double) {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put("Saldo", novoSaldo)
        }
        db.update(TABLE_NAME, values, "Moeda = ?", arrayOf(moeda))
        db.close()
    }

    fun getAllRecursos(): List<Pair<String, Double>> {
        val db = this.readableDatabase
        val cursor = db.query(
            TABLE_NAME,
            arrayOf("ID", "Moeda", "Saldo"),
            null, null, null, null, null
        )

        val lista = ArrayList<Pair<String, Double>>()
        with(cursor) {
            while (moveToNext()) {
                val moeda = getString(getColumnIndexOrThrow("Moeda"))
                val saldo = getDouble(getColumnIndexOrThrow("Saldo"))
                lista.add(Pair(moeda, saldo))
            }
        }
        cursor.close()
        db.close()
        return lista
    }
}