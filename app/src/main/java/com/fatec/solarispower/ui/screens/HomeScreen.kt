package com.fatec.solarispower.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.* // IMPORTANTE: Agora usando Material 2
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
            Surface(
                modifier = Modifier.fillMaxWidth().height(160.dp),
                elevation = 4.dp,
                color = MaterialTheme.colors.surface
            ) {
                Box(modifier = Modifier.fillMaxSize()) {

                    // 1. ÍCONE DE LOGIN/LOGOUT
                    IconButton(
                        onClick = onLoginClick,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = if (estaLogado) Icons.Default.ExitToApp else Icons.Default.AccountCircle,
                                contentDescription = "Login",
                                tint = if (estaLogado) Color.Red else MaterialTheme.colors.primary,
                                modifier = Modifier.size(28.dp)
                            )
                            Text(
                                text = if (estaLogado) "Sair" else "Entrar",
                                fontSize = 10.sp,
                                color = MaterialTheme.colors.primary
                            )
                        }
                    }

                    // 2. LOGO E NOME CENTRALIZADOS
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.logo_solaris),
                            contentDescription = "Logo Solaris",
                            modifier = Modifier
                                .size(85.dp)
                                .padding(bottom = 4.dp)
                        )
                        Text(
                            text = "SOLARIS POWER",
                            style = MaterialTheme.typography.h6,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colors.primary,
                            letterSpacing = 2.sp
                        )
                    }
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize(),
            contentPadding = PaddingValues(16.dp)
        ) {
            items(produtos) { produto ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    elevation = 6.dp,
                    shape = RoundedCornerShape(12.dp)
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
                            Icon(
                                imageVector = Icons.Default.AddShoppingCart,
                                contentDescription = null,
                                tint = MaterialTheme.colors.primary
                            )
                        }
                    }
                }
            }
        }
    }
}