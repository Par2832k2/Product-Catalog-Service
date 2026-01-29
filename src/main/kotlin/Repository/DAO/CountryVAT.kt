package com.example.Repository.DAO

import org.jetbrains.exposed.sql.Table

object CountryVAT : Table("country_vat") {
    val country = varchar("country", 100)
    val vatPercent = decimal("vat_percent", 5, 2)

    override val primaryKey = PrimaryKey(country)
}