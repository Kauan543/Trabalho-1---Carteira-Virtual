package com.example.carteiravirtual

import retrofit2.http.GET
import retrofit2.http.Path

interface AwesomeApiService {
    @GET("json/last/{pares}")  //AQUI CHAMA API
    suspend fun getCotacoes(@Path("pares") pares: String): Map<String, CotacaoItem>
}