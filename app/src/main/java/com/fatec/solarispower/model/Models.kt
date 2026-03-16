package com.fatec.solarispower.model

data class Produto(val id: Int, val nome: String, val preco: Double, val imagemRes: Int)

data class ItemCarrinho(
    val produto: Produto,
    val quantidade: Int // Deve ser 'val' para usarmos o .copy() com segurança
)