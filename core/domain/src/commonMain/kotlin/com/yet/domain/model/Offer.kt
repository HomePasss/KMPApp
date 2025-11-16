package com.yet.domain.model

import kotlinx.datetime.LocalDateTime



data class Offer(
    val id: String,
    val propertyId: String,
    val buyerId: String,
    val offerAmount: Double,
    val status: OfferStatus,
    val createdAt: LocalDateTime
)
