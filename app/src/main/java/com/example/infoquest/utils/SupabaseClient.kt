package com.example.infoquest.utils

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.storage.Storage
import io.github.jan.supabase.realtime.Realtime

object SupabaseClient {
    val client = createSupabaseClient(
        supabaseUrl = "https://mxyuqiuslbldvitqzjva.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Im14eXVxaXVzbGJsZHZpdHF6anZhIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTc4NzUzODEsImV4cCI6MjA3MzQ1MTM4MX0.G6z5_XUIIuaGvh6FPIzguuLFzOWea_-5fBAQIqJdAas"   // ⚠️ use anon key only
    ) {
        install(Postgrest)
        install(Auth)
        install(Storage)
        install(Realtime)
    }
}
