package com.fatec.merge_skills_kmp.routes

import com.fatec.merge_skills_kmp.domain.models.LessonProgress
import com.fatec.merge_skills_kmp.domain.models.QuestionAttempt
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.call
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.route

fun Route.progressRoutes(supabase: SupabaseClient) {
    route("/api/lesson-progress") {
        get {
            try {
                val progress = supabase.postgrest["lesson_progress"].select().decodeList<LessonProgress>()
                call.respond(progress)
            } catch (e: Exception) {
                call.respond(
                    HttpStatusCode.InternalServerError,
                    mapOf("error" to (e.message ?: "Erro ao buscar progresso das lições"))
                )
            }
        }
    }

    route("/api/question-attempts") {
        get {
            try {
                val attempts = supabase.postgrest["question_attempts"].select().decodeList<QuestionAttempt>()
                call.respond(attempts)
            } catch (e: Exception) {
                call.respond(
                    HttpStatusCode.InternalServerError,
                    mapOf("error" to (e.message ?: "Erro ao buscar tentativas das questões"))
                )
            }
        }
    }
}

