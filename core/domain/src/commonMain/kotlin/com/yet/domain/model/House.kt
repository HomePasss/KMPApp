package com.yet.domain.model

import kotlinx.datetime.LocalDateTime

data class House(
    val id: Int,
    val name: String,
    val address: String,
    val area: Int? = null,
    val images: List<String>,
    val cost: Double? = null,
    val tokens: Int? = null,
    val type: String? = null,
    // Дополнительные поля из старых моделей
    val description: String? = null,
    val status: PropertyStatus? = null,
    val listingType: ListingType? = null,
    val propertyType: PropertyType? = null,
    val listedAt: LocalDateTime? = null,
    val agentId: String? = null
)
