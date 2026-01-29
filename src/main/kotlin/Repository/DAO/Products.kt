package com.example.Repository.DAO

import org.jetbrains.exposed.sql.Table

object Products : Table("products") {
    val id = varchar("id", 50)
    val name = varchar("name", 255)
    val basePrice = decimal("base_price", 10, 2)
    val country = varchar("country", 100)

    override val primaryKey = PrimaryKey(id)
}
