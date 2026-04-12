package com.fatec.solarispower.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.fatec.solarispower.model.Usuario

@Composable
fun RegisterScreen(navController: NavController, usuarioLogado: Usuario?, onSucesso: (Usuario) -> Unit) {
    var isLogin by remember { mutableStateOf(usuarioLogado == null) }
    var tabIndex by remember { mutableStateOf(if (usuarioLogado?.tipo == "vendedor") 1 else 0) }

    // Estados dos campos
    var nome by remember { mutableStateOf(usuarioLogado?.nome ?: "") }
    var iden by remember { mutableStateOf(usuarioLogado?.identificador ?: "") }
    var email by remember { mutableStateOf(usuarioLogado?.email ?: "") }
    var tel by remember { mutableStateOf(usuarioLogado?.telefone ?: "") }
    var senha by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        TabRow(selectedTabIndex = if (isLogin) 0 else tabIndex + 1) {
            Tab(selected = isLogin, onClick = { isLogin = true }, text = { Text("Entrar") })
            Tab(selected = !isLogin && tabIndex == 0, onClick = { isLogin = false; tabIndex = 0 }, text = { Text("Cliente") })
            Tab(selected = !isLogin && tabIndex == 1, onClick = { isLogin = false; tabIndex = 1 }, text = { Text("Vendedor") })
        }

        Column(Modifier.padding(20.dp)) {
            Text(if(isLogin) "Acesse sua conta" else "Novo Cadastro", style = MaterialTheme.typography.h5)
            Spacer(Modifier.height(10.dp))

            if (!isLogin) {
                OutlinedTextField(value = nome, onValueChange = { nome = it }, label = { Text("Nome Completo / Razão Social") }, modifier = Modifier.fillMaxWidth())
            }

            OutlinedTextField(
                value = iden,
                onValueChange = { if (it.length <= if(tabIndex == 1) 14 else 11) iden = it },
                label = { Text(if(tabIndex == 1) "CNPJ (14 números)" else "CPF (11 números)") },
                modifier = Modifier.fillMaxWidth()
            )

            if (!isLogin) {
                OutlinedTextField(value = tel, onValueChange = { if(it.length <= 11) tel = it }, label = { Text("Contato / Telefone") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("E-mail") }, modifier = Modifier.fillMaxWidth())
            }

            OutlinedTextField(value = senha, onValueChange = { senha = it }, label = { Text("Senha") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())

            Button(
                onClick = {
                    val tipo = if(tabIndex == 1) "vendedor" else "cliente"
                    onSucesso(Usuario(nome, iden, email, tel, senha, tipo))
                },
                modifier = Modifier.fillMaxWidth().padding(top = 20.dp),
                enabled = iden.isNotEmpty() && senha.isNotEmpty()
            ) {
                Text(if(usuarioLogado != null) "ATUALIZAR MEUS DADOS" else if(isLogin) "ENTRAR" else "CONFIRMAR CADASTRO")
            }

            Text("Dica: Use botões abaixo para navegar entre as telas.", style = MaterialTheme.typography.caption, color = Color.Gray)
        }
    }
}