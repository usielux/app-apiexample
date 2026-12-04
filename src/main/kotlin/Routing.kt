package com.usiel

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.response.respondText
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        get("/despedida") {
            val motivo = call.request.queryParameters["motivo"] ?: "hasta luego"
            call.respondText("Adios, $motivo")
        }
    }
}
