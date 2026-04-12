package com.fatec.solarispower

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*
import com.fatec.solarispower.model.*
import com.fatec.solarispower.ui.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val carrinho = remember { mutableStateListOf<ItemCarrinho>() }
            var usuarioLogado by remember { mutableStateOf<Usuario?>(null) }

            Scaffold(
                bottomBar = {
                    // A barra inferior só aparece se o usuário NÃO for um vendedor logado
                    // Vendedores geralmente usam uma navegação restrita aos pedidos
                    if (usuarioLogado?.tipo != "vendedor") {
                        BottomNavigation {
                            BottomNavigationItem(
                                icon = { Icon(Icons.Default.Home, "") },
                                label = { Text("Vitrine") },
                                selected = false, // Você pode implementar lógica de 'currentDestination' aqui
                                onClick = { navController.navigate("home") }
                            )
                            BottomNavigationItem(
                                icon = { Icon(Icons.Default.ShoppingCart, "") },
                                label = { Text("Carrinho") },
                                selected = false,
                                onClick = {
                                    if(usuarioLogado != null) navController.navigate("carrinho")
                                    else navController.navigate("cadastro")
                                }
                            )
                            BottomNavigationItem(
                                icon = { Icon(Icons.Default.Info, "") },
                                label = { Text("Sobre") },
                                selected = false,
                                onClick = { navController.navigate("sobre") }
                            )
                            if (usuarioLogado != null) {
                                BottomNavigationItem(
                                    icon = { Icon(Icons.Default.Person, "") },
                                    label = { Text("Perfil") },
                                    selected = false,
                                    onClick = { navController.navigate("cadastro") }
                                )
                                BottomNavigationItem(
                                    icon = { Icon(Icons.Default.ExitToApp, "") },
                                    label = { Text("Sair") },
                                    selected = false,
                                    onClick = {
                                        usuarioLogado = null
                                        carrinho.clear()
                                        navController.navigate("home")
                                    }
                                )
                            }
                        }
                    } else {
                        // Barra simplificada para o Vendedor sair do sistema
                        BottomNavigation {
                            BottomNavigationItem(
                                icon = { Icon(Icons.Default.List, "") },
                                label = { Text("Meus Pedidos") },
                                selected = true,
                                onClick = { navController.navigate("lista_pedidos") }
                            )
                            BottomNavigationItem(
                                icon = { Icon(Icons.Default.ExitToApp, "") },
                                label = { Text("Sair") },
                                selected = false,
                                onClick = {
                                    usuarioLogado = null
                                    navController.navigate("home")
                                }
                            )
                        }
                    }
                }
            ) { p ->
                NavHost(navController, "home", Modifier.padding(p)) {
                    composable("home") {
                        HomeScreen(
                            estaLogado = usuarioLogado != null,
                            onLoginClick = { navController.navigate("cadastro") },
                            onAdicionarAoCarrinho = { prod ->
                                if (usuarioLogado == null) {
                                    navController.navigate("cadastro")
                                } else {
                                    val item = carrinho.find { it.id == prod.id }
                                    if (item != null) {
                                        val idx = carrinho.indexOf(item)
                                        carrinho[idx] = item.copy(quantidade = item.quantidade + 1)
                                    } else {
                                        carrinho.add(ItemCarrinho(prod.id, prod.nome, prod.preco, 1))
                                    }
                                }
                            }
                        )
                    }

                    composable("cadastro") {
                        RegisterScreen(navController, usuarioLogado) { user ->
                            usuarioLogado = user
                            // Lógica de redirecionamento automática baseada no tipo de usuário
                            if (user.tipo == "vendedor") {
                                navController.navigate("lista_pedidos")
                            } else {
                                navController.navigate("home")
                            }
                        }
                    }

                    composable("carrinho") {
                        CartScreen(
                            carrinho = carrinho,
                            onAtualizarQtd = { item, op ->
                                val idx = carrinho.indexOf(item)
                                if (idx != -1 && item.quantidade + op > 0)
                                    carrinho[idx] = item.copy(quantidade = item.quantidade + op)
                            },
                            onRemover = { carrinho.remove(it) },
                            onFinalizar = {
                                // O código da CartScreen agora salva no PedidoRepository antes de chamar onFinalizar
                                carrinho.clear()
                                navController.navigate("home")
                            },
                            onVoltar = { navController.popBackStack() }
                        )
                    }

                    composable("sobre") {
                        InfoScreens(onVoltar = { navController.popBackStack() })
                    }

                    // Esta rota chama a tela que criamos (OrdersScreen)
                    composable("lista_pedidos") {
                        OrdersScreen()
                    }
                }
            }
        }
    }
}