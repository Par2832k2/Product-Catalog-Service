package com.example.Repository

import com.example.Repository.DAO.CountryVAT
import com.example.Repository.DAO.Discounts
import com.example.Repository.DAO.ProductDiscounts
import com.example.Repository.DAO.Products
import org.jetbrains.exposed.exceptions.ExposedSQLException
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction
import kotlin.collections.map

class ProductDataSource(private val database: Database) {

    init {
        transaction(database) {
            SchemaUtils.create(
                Products,
                Discounts,
                ProductDiscounts,
                CountryVAT
            )
        }
    }

    fun getProductsByCountry(country: String): List<ResultRow> =
        transaction(database) {
            Products
                .selectAll()
                .where { Products.country eq country }
                .toList()
        }

    fun getDiscountPercents(productId: String): List<Double> =
        transaction(database) {
            (Discounts innerJoin ProductDiscounts)
                .selectAll()
                .where { ProductDiscounts.productId eq productId }
                .map { it[Discounts.percent].toDouble() }
        }

    fun getVatPercent(country: String): Double =
        transaction(database) {
            CountryVAT
                .selectAll()
                .where { CountryVAT.country eq country }
                .single()[CountryVAT.vatPercent]
                .toDouble()
        }

    fun applyDiscount(productId: String, discountId: String): Boolean =
        transaction(database) {
            try {
                ProductDiscounts.insert {
                    it[ProductDiscounts.productId] = productId
                    it[ProductDiscounts.discountId] = discountId
                }
                true
            } catch (e: ExposedSQLException) {
                false
            }
        }
}
