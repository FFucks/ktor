package com.ffucks.repository

import com.ffucks.model.Customer

class CustomerRepository {

    private val customers = mutableMapOf<Long, Customer>()

    init {
        customers[1] = Customer(1, "Fabio", "fabio_geiss@hotmail.com")
    }

    fun findAll(): List<Customer> =
        customers.values.toList()

    fun findById(id: Long): Customer? =
        customers[id]

    fun save(customer: Customer) {
        customers[customer.id] = customer
    }
}