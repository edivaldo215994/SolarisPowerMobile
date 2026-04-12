package com.fatec.solarispower.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.* // Certifique-se de usar Material3 se o seu projeto for novo
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun InfoScreens(onVoltar: () -> Unit) {
    Column(Modifier.padding(16.dp)) {
        // Seção Sobre Nós
        Text("Sobre nós", style = MaterialTheme.typography.headlineMedium)
        Text("A Solaris Power é especialista em energia limpa.")

        Spacer(modifier = Modifier.height(24.dp))

        // Seção Contato
        Text("Contato", style = MaterialTheme.typography.headlineMedium)
        Text("WhatsApp: (13) 99999-9999")

        Spacer(modifier = Modifier.height(24.dp))

        // Botão para voltar (opcional, já que tem o back do Android)
        Button(onClick = onVoltar) {
            Text("Voltar para Vitrine")
        }
    }
}