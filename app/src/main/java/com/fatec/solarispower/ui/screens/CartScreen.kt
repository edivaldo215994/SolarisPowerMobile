package com.fatec.solarispower.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
// IMPORTANTE: Certifique-se de que o import abaixo aponta para onde você criou a classe Pedido
import com.fatec.solarispower.model.* @Composable
fun CartScreen(
    carrinho: List<ItemCarrinho>,
    onAtualizarQtd: (ItemCarrinho, Int) -> Unit,
    onRemover: (ItemCarrinho) -> Unit,
    onFinalizar: () -> Unit,
    onVoltar: () -> Unit
) {
    var mostrarSucesso by remember { mutableStateOf(false) }

    if (mostrarSucesso) {
        AlertDialog(
            onDismissRequest = { },
            title = { Text("Sucesso!") },
            text = { Text("Compra finalizada com sucesso! Voltando para a vitrine.") },
            confirmButton = {
                Button(onClick = {
                    mostrarSucesso = false
                    onFinalizar() // Esta função limpará o carrinho na MainActivity
                }) { Text("OK") }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Carrinho") }, navigationIcon = {
                IconButton(onClick = onVoltar) { Icon(Icons.Default.ArrowBack, "") }
            })
        }
    ) { p ->
        Column(Modifier.padding(p).fillMaxSize()) {
            if (carrinho.isEmpty()) {
                Box(Modifier.fillMaxSize(), Alignment.Center) { Text("Carrinho vazio.") }
            } else {
                LazyColumn(Modifier.weight(1f)) {
                    items(carrinho) { item ->
                        Card(Modifier.padding(8.dp).fillMaxWidth(), elevation = 4.dp) {
                            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text(item.nome)
                                    Text("R$ ${item.preco}")
                                }
                                IconButton(onClick = { onAtualizarQtd(item, -1) }) { Icon(Icons.Default.Remove, "") }
                                Text("${item.quantidade}")
                                IconButton(onClick = { onAtualizarQtd(item, 1) }) { Icon(Icons.Default.Add, "") }
                                IconButton(onClick = { onRemover(item) }) { Icon(Icons.Default.Delete, "") }
                            }
                        }
                    }
                }
                Button(
                    onClick = {
                        // 1. Criamos o objeto do pedido usando a lista 'carrinho'
                        // Certifique-se que no Models.kt a classe Pedido existe apenas UMA vez
                        val novoPedido = Pedido(
                            clienteNome = "Edivaldo",
                            itens = carrinho.toList(),
                            valorTotal = carrinho.sumOf { it.preco * it.quantidade }
                        )

                        // 2. Guardamos na lista global do PedidoRepository
                        PedidoRepository.todosOsPedidos.add(novoPedido)

                        // 3. Ativamos o alerta visual
                        mostrarSucesso = true
                    },
                    modifier = Modifier.fillMaxWidth().padding(16.dp)
                ) {
                    Text("FINALIZAR COMPRA")
                }
            }
        }
    }
}