package com.example.Service

import com.example.DTO.ProductPrice
import com.example.Repository.ApplyDiscountResult
import com.example.Repository.DAO.Products
import com.example.Repository.ProductDataSource

class ProductService(
    private val productDataSource: ProductDataSource
) {

    fun getProducts(country: String): List<ProductPrice> {
        val vat = productDataSource.getVatPercent(country)

        return productDataSource.getProductsByCountry(country).map { row ->
            val productId = row[Products.id]
            val basePrice = row[Products.basePrice].toDouble()

            val totalDiscount = productDataSource
                .getDiscountPercents(productId)
                .sum()

            val finalPrice =
                basePrice *
                        (1 - totalDiscount / 100) *
                        (1 + vat / 100)

            ProductPrice(
                id = productId,
                name = row[Products.name],
                basePrice = basePrice,
                finalPrice = finalPrice
            )
        }
    }

    fun applyDiscount(
        productId: String,
        discountId: String
    ): ApplyDiscountResult =
        if (productDataSource.applyDiscount(productId, discountId))
            ApplyDiscountResult.APPLIED
        else
            ApplyDiscountResult.ALREADY_APPLIED


}
