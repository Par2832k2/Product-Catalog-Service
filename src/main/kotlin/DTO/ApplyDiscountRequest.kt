package com.example.DTO

import kotlinx.serialization.Serializable

@Serializable
data class ApplyDiscountRequest(
    val discountId: String
)
