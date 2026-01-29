package com.example.Repository.DAO

import org.jetbrains.exposed.sql.ReferenceOption
import org.jetbrains.exposed.sql.Table

object ProductDiscounts : Table("product_discounts") {
    val productId = varchar("product_id", 50)
        .references(Products.id, onDelete = ReferenceOption.CASCADE)

    val discountId = varchar("discount_id", 50)
        .references(Discounts.discountId, onDelete = ReferenceOption.CASCADE)

    override val primaryKey = PrimaryKey(productId, discountId)
}