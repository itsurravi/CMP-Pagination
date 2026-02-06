package com.ravikantsharma.cmp_pagination.data

import kotlinx.serialization.Serializable

@Serializable
data class ProductResponseDto(
    val products: List<ProductDto>,
    val total: Long
)

@Serializable
data class ProductDto(
    val id: Long,
    val title: String,
    val price: Double
)