package com.example

import com.example.Database.DatabaseFactory
import com.example.Repository.ProductDataSource
import com.example.Routing.productRoutes
import com.example.Service.ProductService
import io.ktor.server.application.*
import io.ktor.server.routing.routing

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {

    val database = DatabaseFactory().database
    val dataSource = ProductDataSource(database)
    val productService = ProductService(dataSource)

    routing {
        productRoutes(productService)
    }
}
