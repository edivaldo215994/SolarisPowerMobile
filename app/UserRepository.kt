package com.fatec.solarispower

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys

class UserRepository(context: Context) {
    // Cria ou recupera a chave mestre para criptografia AES-256
    private val masterKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC)

    // Inicializa o storage criptografado
    private val sharedPreferences = EncryptedSharedPreferences.create(
        "dados_vendas_solaris",
        masterKeyAlias,
        context,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    fun saveUser(nome: String, email: String, cpf: String, senha: String) {
        sharedPreferences.edit().apply {
            putString("vendedor_nome", nome)
            putString("vendedor_email", email)
            putString("vendedor_cpf", cpf)
            putString("vendedor_senha", senha)
            apply()
        }
    }
}