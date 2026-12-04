package com.example.carteiravirtual

data class CotacaoItem(
    val code: String, //MOEDA DE ENTRADA
    val codein: String, //MOEDA QUE SERA CONVERTIDA
    val bid: String //VALOR DE COMPRA DA MOEDA QUE SERA CONVERTIDA
)
