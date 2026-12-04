package com.example.carteiravirtual

import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class DepositoActivity : AppCompatActivity() {

    private lateinit var dbHelper: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_deposito)

        dbHelper = DBHelper(this)

        val etValorDeposito: EditText = findViewById(R.id.etValorDeposito)
        val btnConfirmarDeposito: MaterialButton = findViewById(R.id.btnConfirmarDeposito)
        val btnVoltarDeposito: MaterialButton = findViewById(R.id.btnVoltarDeposito)

        //REGRA PARA VALORES INSERIDOS NO DEPOSITO
        btnConfirmarDeposito.setOnClickListener {
            val valor = etValorDeposito.text.toString().toDoubleOrNull()

            if (valor != null && valor > 0.0) {
                val saldoAtual = dbHelper.getSaldo("BRL")
                dbHelper.atualizarSaldo("BRL", saldoAtual + valor)
                Toast.makeText(this, "Depósito realizado com sucesso!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Informe um valor válido", Toast.LENGTH_SHORT).show()
            }
        }

        btnVoltarDeposito.setOnClickListener {
            finish()
        }
    }
}