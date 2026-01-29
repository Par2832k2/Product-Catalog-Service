package com.example.Repository.DAO

import org.jetbrains.exposed.sql.Table

object Discounts : Table("discounts") {
    val discountId = varchar("discount_id", 50)
    val percent = decimal("percent", 5, 2)

    override val primaryKey = PrimaryKey(discountId)
}