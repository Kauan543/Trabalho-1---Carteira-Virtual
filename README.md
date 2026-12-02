# Carteira Virtual - Conversor de Moedas

Aplicativo Android nativo desenvolvido em Kotlin para a disciplina **DS151 - Desenvolvimento para Dispositivos Móveis**, que permite gerenciar uma carteira virtual e realizar a compra e conversão de moedas com cotações em tempo real por meio da API pública [Awesome API](https://docs.awesomeapi.com.br/api-de-moedas).

## Integrantes do Grupo
- **Kauan Calegari**  
  GRR20243595
- **Renan Teles de Oliveira**  
  GRR20246258
- **Lucas Labendzs**  
  GRR20245121
- **João Alberto François**  
  GRR20211640


## Funcionalidades
- **Tela Inicial (`MainActivity`):**
  - Exibe o saldo atual disponível em Reais (`R$`), atualizado automaticamente ao retornar de outras telas.
  - Oferece navegação rápida para depósito, listagem de recursos e conversão de moedas.
- **Depósito (`DepositoActivity`):**
  - Permite inserir um valor em `R$` para adicionar à carteira virtual.
  - Valida valores maiores que zero e persiste o novo saldo no banco de dados local.
- **Listar Recursos (`ListarRecursosActivity`):**
  - Exibe em uma lista todos os recursos financeiros armazenados no dispositivo (`Real (BRL)`, `Dólar (USD)`, `Euro (EUR)`, `Bitcoin (BTC)` e `Ethereum (ETH)`).
  - Apresenta o nome de cada moeda e seu respectivo saldo formatado (2 casas decimais para moedas fiduciárias e 6 casas para criptoativos).
- **Converter Recursos (`ConverterActivity`):**
  - Permite selecionar a moeda de origem, a moeda de destino e o valor da operação.
  - Valida se as moedas são diferentes, se o valor é válido e se há saldo suficiente na moeda de origem antes da requisição.
  - Exibe um `ProgressBar` enquanto consulta as cotações em tempo real na Awesome API, calcula o valor convertido, atualiza os saldos de origem e destino no SQLite e informa o resultado na tela.

## Tecnologias Utilizadas
- **Linguagem:** Kotlin
- **Plataforma:** Android Nativo (XML / ConstraintLayout / Material Components)
- **Persistência Local:** SQLite (`SQLiteOpenHelper`)
- **Consumo de API:** Retrofit 2 + Gson
- **Assincronismo:** Kotlin Coroutines (`lifecycleScope` + `Dispatchers.IO`)

## Estrutura do Projeto
```text
app/src/main/java/com/example/carteiravirtual/
├── MainActivity.kt            # Tela inicial com saldo em R$ e menu de navegação
├── DepositoActivity.kt        # Tela de depósito de saldo em R$
├── ListarRecursosActivity.kt  # Tela de listagem dos saldos persistidos por moeda
├── ConverterActivity.kt       # Tela de conversão e compra de moedas via Awesome API
├── DBHelper.kt                # Gerenciamento do banco de dados SQLite local
├── AwesomeApiService.kt       # Interface de endpoints da Awesome API
└── CotacaoItem.kt             # Modelo de dados para resposta JSON das cotações
