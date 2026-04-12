package com.fatec.solarispower.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

// Definição simples do modelo para teste se não estiver em outro lugar
data class Pedido(val id: Int, val cliente: String, val produto: String, val valor: String)

@Composable
fun ListaPedidosVendedorScreen(navController: NavController) {
    // Exemplo de lista para o preview/tela
    val pedidos = listOf(
        Pedido(1, "João Silva", "Painel Solar 330W", "R$ 1.200,00"),
        Pedido(2, "Maria Souza", "Inversor Growatt", "R$ 4.500,00")
    )

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Pedidos Recebidos") }, backgroundColor = Color(0xFF2E7D32), contentColor = Color.White)
        }
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            Text(
                text = "Lista de Pedidos",
                style = MaterialTheme.typography.h6,
                modifier = Modifier.padding(16.dp)
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)
            ) {
                items(pedidos) { pedido ->
                    Card(
                        elevation = 4.dp,
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = "Pedido #${pedido.id}", fontWeight = FontWeight.Bold)
                                Text(text = "Pendente", color = Color.Red)
                            }
                            Text(text = "Cliente: ${pedido.cliente}")
                            Text(text = "Item: ${pedido.produto}")
                            Divider(modifier = Modifier.padding(vertical = 8.dp))
                            Text(
                                text = "Total: ${pedido.valor}",
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF2E7D32)
                            )
                        }
                    }
                }
            }
        }
    }
}