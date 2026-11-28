package com.example.carteiravirtual

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class ListarRecursosActivity : AppCompatActivity() {

    private lateinit var dbHelper: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_listar_recursos)

        dbHelper = DBHelper(this)
        val lvRecursos: ListView = findViewById(R.id.lvRecursos)
        val btnVoltarRecursos: MaterialButton = findViewById(R.id.btnVoltarRecursos)

        val recursos = dbHelper.getAllRecursos()
        val itensFormatados = recursos.map { (moeda, saldo) ->
            val nomeMoeda = when (moeda) {
                "BRL" -> "Real (BRL)"
                "USD" -> "Dólar (USD)"
                "EUR" -> "Euro (EUR)"
                "BTC" -> "Bitcoin (BTC)"
                "ETH" -> "Ethereum (ETH)"
                else -> moeda
            }
            val valorFormatado = if (moeda == "BTC" || moeda == "ETH") {
                String.format("%.6f", saldo)
            } else {
                String.format("%.2f", saldo)
            }
            "$nomeMoeda  —  $valorFormatado"
        }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, itensFormatados)
        lvRecursos.adapter = adapter

        btnVoltarRecursos.setOnClickListener {
            finish()
        }
    }
}