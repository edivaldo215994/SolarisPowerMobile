package com.fatec.solarispower.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fatec.solarispower.R
import com.fatec.solarispower.model.Produto

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    estaLogado: Boolean,
    onLoginClick: () -> Unit,
    onAdicionarAoCarrinho: (Produto) -> Unit
) {
    val produtos = listOf(
        Produto(1, "Painel Solar 330W", 850.0, R.drawable.painel),
        Produto(2, "Inversor On-Grid", 2500.0, R.drawable.inversor),
        Produto(3, "Bateria 12V", 1200.0, R.drawable.bateria)
    )

    Scaffold(
        topBar = {
            // Aumentamos a altura total da barra para 160.dp para evitar cortes
            Surface(
                modifier = Modifier.fillMaxWidth().height(160.dp),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 4.dp
            ) {
                Box(modifier = Modifier.fillMaxSize()) {

                    // 1. ÍCONE DE LOGIN (Posicionado no canto superior direito, sem cortes)
                    IconButton(
                        onClick = onLoginClick,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = if (estaLogado) Icons.Default.Logout else Icons.Default.AccountCircle,
                                contentDescription = "Login",
                                tint = if (estaLogado) Color.Red else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(28.dp)
                            )
                            Text(
                                text = if (estaLogado) "Sair" else "Entrar",
                                fontSize = 10.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    // 2. LOGO E NOME (Centralizados com destaque total)
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.logo_solaris),
                            contentDescription = "Logo Solaris",
                            modifier = Modifier
                                .size(85.dp) // LOGO MUITO MAIOR PARA DESTAQUE
                                .padding(bottom = 4.dp)
                        )
                        Text(
                            text = "SOLARIS POWER",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.primary,
                            letterSpacing = 2.sp
                        )
                    }
                }
            }
        }
    ) { padding ->
        // Mantendo a funcionalidade original da lista
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize(),
            contentPadding = PaddingValues(16.dp)
        ) {
            items(produtos) { produto ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp).fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = produto.imagemRes),
                            contentDescription = produto.nome,
                            modifier = Modifier.size(90.dp).clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = produto.nome, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text(text = "R$ ${produto.preco}", color = Color.Gray)
                        }
                        IconButton(onClick = { onAdicionarAoCarrinho(produto) }) {
                            Icon(Icons.Default.AddShoppingCart, null, tint = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }
    }
}