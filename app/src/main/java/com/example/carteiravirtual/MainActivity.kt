package com.example.carteiravirtual

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DBHelper
    private lateinit var localSaldo: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = DBHelper(this)
        localSaldo = findViewById(R.id.localSaldo)

        val btnDepositar: MaterialButton = findViewById(R.id.btnDepositar)
        val btnListar: MaterialButton = findViewById(R.id.btnListar)
        val btnConverter: MaterialButton = findViewById(R.id.btnConverter)

        btnDepositar.setOnClickListener {
            startActivity(Intent(this, DepositoActivity::class.java))
        }

        btnListar.setOnClickListener {
            startActivity(Intent(this, ListarRecursosActivity::class.java))
        }

        btnConverter.setOnClickListener {
            startActivity(Intent(this, ConverterActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        val saldo = dbHelper.getSaldo("BRL")
        localSaldo.text = String.format("R$ %.2f", saldo)
    }
}