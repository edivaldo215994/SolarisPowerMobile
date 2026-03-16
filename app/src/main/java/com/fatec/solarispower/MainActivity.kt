package com.fatec.solarispower

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*
import com.fatec.solarispower.model.ItemCarrinho
import com.fatec.solarispower.ui.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            // mutableStateListOf é excelente, mas precisa de substituição de objeto para disparar a UI
            val carrinho = remember { mutableStateListOf<ItemCarrinho>() }
            var estaLogado by remember { mutableStateOf(false) }

            Scaffold(
                bottomBar = {
                    NavigationBar {
                        val navBackStackEntry by navController.currentBackStackEntryAsState()
                        val currentRoute = navBackStackEntry?.destination?.route

                        NavigationBarItem(
                            icon = { Icon(Icons.Default.Home, "Vitrine") },
                            label = { Text("Vitrine") },
                            selected = currentRoute == "home",
                            onClick = { navController.navigate("home") }
                        )
                        NavigationBarItem(
                            icon = { Icon(Icons.Default.Info, "Sobre") },
                            label = { Text("Sobre") },
                            selected = currentRoute == "sobre",
                            onClick = { navController.navigate("sobre") }
                        )
                        NavigationBarItem(
                            icon = { Icon(Icons.Default.ContactSupport, "Contatos") },
                            label = { Text("Contatos") },
                            selected = currentRoute == "contato",
                            onClick = { navController.navigate("contato") }
                        )
                        NavigationBarItem(
                            icon = { Icon(Icons.Default.ShoppingCart, "Carrinho") },
                            label = { Text("Carrinho") },
                            selected = currentRoute == "carrinho",
                            onClick = {
                                if (estaLogado) navController.navigate("carrinho")
                                else navController.navigate("cadastro")
                            }
                        )
                    }
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = "home",
                    modifier = Modifier.padding(innerPadding)
                ) {
                    composable("home") {
                        HomeScreen(
                            estaLogado = estaLogado,
                            onLoginClick = {
                                if (estaLogado) estaLogado = false
                                else navController.navigate("cadastro")
                            },
                            onAdicionarAoCarrinho = { produto ->
                                if (estaLogado) {
                                    val index = carrinho.indexOfFirst { it.produto.id == produto.id }

                                    if (index != -1) {
                                        // LOGICA DE ATUALIZAÇÃO EM TEMPO REAL:
                                        // Criamos uma cópia do item com a nova quantidade e substituímos na lista.
                                        // Isso garante que o Compose perceba a mudança imediatamente.
                                        val itemExistente = carrinho[index]
                                        carrinho[index] = itemExistente.copy(quantidade = itemExistente.quantidade + 1)
                                    } else {
                                        carrinho.add(ItemCarrinho(produto, 1))
                                    }
                                    navController.navigate("carrinho")
                                } else {
                                    navController.navigate("cadastro")
                                }
                            }
                        )
                    }

                    composable("cadastro") {
                        RegisterScreen(onCadastroSucesso = {
                            estaLogado = true
                            navController.navigate("home")
                        })
                    }

                    composable("carrinho") {
                        CartScreen(carrinho) {
                            carrinho.clear()
                            navController.navigate("home")
                        }
                    }

                    composable("sobre") { AboutScreen() }
                    composable("contato") { ContactScreen() }
                }
            }
        }
    }
}