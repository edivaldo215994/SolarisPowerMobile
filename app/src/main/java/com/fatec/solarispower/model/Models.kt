package com.fatec.solarispower.model

data class ItemCarrinho(
    val id: Int,
    val nome: String,
    val preco: Double,
    var quantidade: Int
)


// Objeto temporário para simular um banco de dados de pedidos
object RepositorioVendas {
    val listaPedidos = mutableListOf<Pedido>()
}

data class Produto(val id: Int, val nome: String, val preco: Double, val imagemRes: Int)

data class Usuario(
    var nome: String = "",
    var identificador: String = "", // CPF ou CNPJ
    var email: String = "",
    var telefone: String = "",
    var senha: String = "",
    var tipo: String = "" // "cliente" ou "vendedor"
)
// NOVO: Representa o pedido que o vendedor vai receber
data class Pedido(
    val id: String = "SOL-${System.currentTimeMillis()}",
    val clienteNome: String,
    val itens: List<ItemCarrinho>,
    val valorTotal: Double,
    var status: String = "Pendente"
)

// NOVO: Uma "caixa" onde guardaremos os pedidos enquanto o app estiver aberto
object PedidoRepository {
    val todosOsPedidos = mutableListOf<Pedido>()
}