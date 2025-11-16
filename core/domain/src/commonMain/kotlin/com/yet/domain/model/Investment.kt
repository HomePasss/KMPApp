package com.yet.domain.model

import kotlinx.datetime.LocalDate



data class Investment(
    val id: String,
    val userId: String,
    val propertyId: String,
    val propertyTitle: String,
    val amount: Double,
    val date: String,
    val investedAmount: Double,
    val investmentDate: LocalDate,
    val expectedReturn: Double
)
