package com.fatec.merge_skills_kmp

import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.serializer.KotlinXSerializer
import io.github.jan.supabase.storage.Storage
import kotlinx.serialization.json.Json

fun createAppSupabaseClient(
    supabaseUrl: String,
    supabaseKey: String
): SupabaseClient {
    return createSupabaseClient(
        supabaseUrl = supabaseUrl,
        supabaseKey = supabaseKey
    ) {
        install(Postgrest)   // Acesso ao banco (queries, inserts, etc.)
        install(Auth)        // Autenticação (login, register, JWT)
        install(Storage)     // Armazenamento de arquivos (fotos, docs)

        defaultSerializer = KotlinXSerializer(Json {
            ignoreUnknownKeys = true  // Ignora campos extra do JSON
            prettyPrint = true        // JSON formatado nos logs
            isLenient = true          // Aceita JSON "relaxado"
        })
    }
}
