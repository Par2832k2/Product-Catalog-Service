package com.example.Routing

import com.example.DTO.ApplyDiscountRequest
import com.example.DTO.ProductResponse
import com.example.Repository.ApplyDiscountResult
import com.example.Service.ProductService
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.productRoutes(productService: ProductService) {

    route("/products") {

        get {
            val country = call.request.queryParameters["country"]
                ?: return@get call.respond(
                    HttpStatusCode.BadRequest,
                    "Query parameter 'country' is required"
                )

            val products = productService.getProducts(country)

            call.respond(
                HttpStatusCode.OK,
                products.map {
                    ProductResponse(
                        id = it.id,
                        name = it.name,
                        basePrice = it.basePrice,
                        finalPrice = it.finalPrice
                    )
                }
            )
        }

        put("/{id}/discount") {
            val productId = call.parameters["id"]
                ?: return@put call.respond(
                    HttpStatusCode.BadRequest,
                    "Product id is required"
                )

            val request = call.receive<ApplyDiscountRequest>()

            when (
                productService.applyDiscount(productId, request.discountId)
            ) {
                ApplyDiscountResult.APPLIED ->
                    call.respond(HttpStatusCode.OK)

                ApplyDiscountResult.ALREADY_APPLIED ->
                    call.respond(HttpStatusCode.OK)
            }
        }
    }
}

