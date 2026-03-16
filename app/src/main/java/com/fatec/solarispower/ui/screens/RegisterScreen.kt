package com.fatec.solarispower.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation // Importe correto aqui
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun RegisterScreen(onCadastroSucesso: () -> Unit) {
    var nome by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var senhaVisivel by remember { mutableStateOf(false) }
    var erroSenha by remember { mutableStateOf("") }

    // Sua lógica de Regex mantida: 1 Maiúscula e 1 Especial
    val senhaValida = remember(senha) {
        val regex = "^(?=.*[A-Z])(?=.*[@$!%*?&]).+$".toRegex()
        regex.containsMatchIn(senha)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Cadastro de Clientes", // Atualizado conforme sua preferência
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(16.dp))

        // Campo Nome
        OutlinedTextField(
            value = nome,
            onValueChange = { nome = it },
            label = { Text("Nome Completo") },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) }
        )

        Spacer(Modifier.height(8.dp))

        // Campo E-mail
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("E-mail") },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        Spacer(Modifier.height(8.dp))

        // Campo Senha (ONDE ESTAVA O ERRO DE SINCRONIZAÇÃO)
        OutlinedTextField(
            value = senha,
            onValueChange = {
                senha = it
                // Validação em tempo real
                val regex = "^(?=.*[A-Z])(?=.*[@$!%*?&]).+$".toRegex()
                erroSenha = if (!regex.containsMatchIn(it) && it.isNotEmpty()) {
                    "Use 1 letra MAIÚSCULA e 1 símbolo (@#$%)"
                } else ""
            },
            label = { Text("Senha") },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
            // AQUI ESTÁ A CORREÇÃO: PasswordVisualTransformation
            visualTransformation = if (senhaVisivel) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { senhaVisivel = !senhaVisivel }) {
                    Icon(
                        imageVector = if (senhaVisivel) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = "Alternar visibilidade"
                    )
                }
            },
            isError = erroSenha.isNotEmpty(),
            supportingText = {
                if (erroSenha.isNotEmpty()) {
                    Text(text = erroSenha, color = MaterialTheme.colorScheme.error)
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
        )

        Spacer(Modifier.height(24.dp))

        // Botão Finalizar
        Button(
            onClick = { onCadastroSucesso() },
            modifier = Modifier.fillMaxWidth(),
            // Habilita apenas se a senha for válida e o nome não estiver vazio
            enabled = senhaValida && nome.isNotEmpty()
        ) {
            Text("Finalizar Cadastro")
        }
    }
}