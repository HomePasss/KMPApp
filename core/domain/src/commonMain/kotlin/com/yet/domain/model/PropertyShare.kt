package com.yet.domain.model

import kotlinx.datetime.LocalDate



data class PropertyShare(
    val id: String,
    val propertyId: String,
    val propertyTitle: String,
    val ownerId: String,
    val percentage: Double,
    val currentValue: Double,
    val sharePercentage: Double,
    val purchasePrice: Double,
    val purchaseDate: LocalDate
)
