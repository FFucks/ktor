package com.ffucks

import com.ffucks.repository.CustomerRepository
import com.ffucks.routes.customerRoutes
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.routing.*

fun main() {
    embeddedServer(Netty, port = 8080) {

        install(ContentNegotiation) {
            json()
        }

        val repository = CustomerRepository()

        routing {
            customerRoutes(repository)
        }

    }.start(wait = true)
}