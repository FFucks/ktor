package com.ffucks.routes

import com.ffucks.model.Customer
import com.ffucks.repository.CustomerRepository
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.customerRoutes(
    repository: CustomerRepository
) {

    route("/customers") {
        get {
            call.respond(repository.findAll())
        }

        get("/{id}") {
            val id = call.parameters["id"]?.toLong()

            val customer = id?.let {
                    repository.findById(it)
                }

            if (customer == null) {
                call.respond(HttpStatusCode.NotFound)
                return@get
            }
            call.respond(customer)
        }

        post {
            val customer = call.receive<Customer>()

            repository.save(customer)

            call.respond(HttpStatusCode.Created, customer)
        }
    }
}