package com.fatec.solarispower.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AboutScreen() {
    Column(Modifier.padding(16.dp)) {
        Text("Sobre nós", style = MaterialTheme.typography.headlineMedium)
        Text("A Solaris Power é especialista em energia limpa.")
    }
}

@Composable
fun ContactScreen() {
    Column(Modifier.padding(16.dp)) {
        Text("Contato", style = MaterialTheme.typography.headlineMedium)
        Text("WhatsApp: (13) 99999-9999")
    }
}