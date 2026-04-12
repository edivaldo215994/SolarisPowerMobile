package com.fatec.solarispower.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// ESTE IMPORT É ESSENCIAL: Ele conecta a tela com o arquivo Models.kt
import com.fatec.solarispower.model.* @Composable
fun OrdersScreen() {
    // Agora o código encontrará o PedidoRepository que está no Models.kt
    val pedidos = PedidoRepository.todosOsPedidos

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Painel do Vendedor - Pedidos") },
                backgroundColor = MaterialTheme.colors.primary
            )
        }
    ) { padding ->
        if (pedidos.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("Aguardando novos pedidos... ☀️", fontSize = 18.sp)
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(8.dp)
            ) {
                items(pedidos) { pedido ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        elevation = 4.dp
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Pedido: ${pedido.id}", fontWeight = FontWeight.Bold)
                                Text(
                                    pedido.status,
                                    color = if (pedido.status == "Pendente") Color.Red else Color.DarkGray
                                )
                            }

                            Text("Cliente: ${pedido.clienteNome}")
                            Divider(modifier = Modifier.padding(vertical = 8.dp))

                            pedido.itens.forEach { item ->
                                Text("• ${item.nome} (x${item.quantidade}) - R$ ${item.preco}")
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "Total: R$ ${pedido.valorTotal}",
                                color = Color(0xFF388E3C),
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
            }
        }
    }
}