package com.fatec.solarispower.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed // Usamos itemsIndexed para facilitar a atualização
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.fatec.solarispower.model.ItemCarrinho

@Composable
fun CartScreen(carrinho: MutableList<ItemCarrinho>, onFinalizar: () -> Unit) {
    val total = carrinho.sumOf { it.produto.preco * it.quantidade }

    Column(Modifier.padding(16.dp).fillMaxSize()) {
        Text("Meu Carrinho", style = MaterialTheme.typography.headlineMedium)

        LazyColumn(Modifier.weight(1f)) {
            // Usamos itemsIndexed para poder substituir o item na lista pela posição (index)
            itemsIndexed(carrinho) { index, item ->
                Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(item.produto.nome)
                            Text("R$ ${item.produto.preco}")
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            // Botão MENOS
                            IconButton(onClick = {
                                if (item.quantidade > 1) {
                                    // Substituímos o item para forçar a atualização visual
                                    carrinho[index] = item.copy(quantidade = item.quantidade - 1)
                                } else {
                                    carrinho.removeAt(index)
                                }
                            }) {
                                Icon(Icons.Default.Remove, "Menos")
                            }

                            Text("${item.quantidade}")

                            // Botão MAIS
                            IconButton(onClick = {
                                // Substituímos o item para o Compose redesenhar a tela na hora
                                carrinho[index] = item.copy(quantidade = item.quantidade + 1)
                            }) {
                                Icon(Icons.Default.Add, "Mais")
                            }
                        }
                    }
                }
            }
        }

        Divider(
            modifier = Modifier.padding(vertical = 16.dp),
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.outlineVariant
        )

        Text("Total: R$ %.2f".format(total), style = MaterialTheme.typography.headlineSmall)

        Button(
            onClick = onFinalizar,
            Modifier.fillMaxWidth().padding(top = 8.dp),
            enabled = carrinho.isNotEmpty() // Botão só funciona se houver itens
        ) {
            Text("Finalizar Compra")
        }
    }
}