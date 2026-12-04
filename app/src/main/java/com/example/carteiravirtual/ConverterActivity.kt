package com.example.carteiravirtual

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ConverterActivity : AppCompatActivity() {

    private lateinit var dbHelper: DBHelper
    private lateinit var awesomeApi: AwesomeApiService
    private lateinit var progressBar: ProgressBar
    private lateinit var tvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_converter)

        dbHelper = DBHelper(this)

        val spOrigem: Spinner = findViewById(R.id.spOrigem)
        val spDestino: Spinner = findViewById(R.id.spDestino)
        val etValor: EditText = findViewById(R.id.etValor)
        val btnConverter: MaterialButton = findViewById(R.id.btnConverter)
        val btnVoltarConverter: MaterialButton = findViewById(R.id.btnVoltarConverter)
        progressBar = findViewById(R.id.progressBar)
        tvResultado = findViewById(R.id.tvResultado)

        val moedas = listOf("BRL", "USD", "EUR", "BTC", "ETH")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, moedas)
        spOrigem.adapter = adapter
        spDestino.adapter = adapter
        spDestino.setSelection(1)

        //CHAMA API
        val retrofit = Retrofit.Builder()
            .baseUrl("https://economia.awesomeapi.com.br/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        awesomeApi = retrofit.create(AwesomeApiService::class.java)

        btnConverter.setOnClickListener {
            val origem = spOrigem.selectedItem.toString()
            val destino = spDestino.selectedItem.toString()
            val valor = etValor.text.toString().toDoubleOrNull()

            //CONFIRMAÇOES DO VALOR
            if (valor == null || valor <= 0.0) {
                Toast.makeText(this, "Informe um valor válido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (origem == destino) {
                Toast.makeText(this, "Escolha moedas diferentes", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val saldoOrigem = dbHelper.getSaldo(origem)
            if (saldoOrigem < valor) {
                Toast.makeText(this, "Saldo insuficiente em $origem", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            converterMoeda(origem, destino, valor, saldoOrigem)
        }

        btnVoltarConverter.setOnClickListener {
            finish()
        }
    }

    private fun converterMoeda(origem: String, destino: String, valor: Double, saldoOrigem: Double) {

        // para mostrar rodinha de carregamento
        progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                //para rodar em segundo plano a busca da API
                val cotacoes = withContext(Dispatchers.IO) {
                    awesomeApi.getCotacoes("USD-BRL,EUR-BRL,BTC-BRL,ETH-BRL")
                }
                //REAL E O DENOMINADOR COMUM
                val taxaOrigemEmBrl = if (origem == "BRL") 1.0 else cotacoes["${origem}BRL"]!!.bid.toDouble()
                val taxaDestinoEmBrl = if (destino == "BRL") 1.0 else cotacoes["${destino}BRL"]!!.bid.toDouble()

                val valorConvertido = (valor * taxaOrigemEmBrl) / taxaDestinoEmBrl
                //Retira o valor da moeda de origem
                dbHelper.atualizarSaldo(origem, saldoOrigem - valor)
                val saldoDestinoAtual = dbHelper.getSaldo(destino)
                //acrescenta o valor na moeda de destino
                dbHelper.atualizarSaldo(destino, saldoDestinoAtual + valorConvertido)

                progressBar.visibility = View.GONE

                val formato = if (destino == "BTC" || destino == "ETH") "%.6f" else "%.2f"
                tvResultado.text = String.format("Convertido: $formato %s", valorConvertido, destino)

            } catch (e: Exception) {
                progressBar.visibility = View.GONE
                tvResultado.text = "Erro ao consultar cotação."
            }
        }
    }
}