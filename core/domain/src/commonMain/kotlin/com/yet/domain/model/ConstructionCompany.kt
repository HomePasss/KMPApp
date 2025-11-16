package com.yet.domain.model

data class ConstructionCompany(
    val id: String,
    val name: String,
    val description: String,
    val logoUrl: String?,
    val imageUrl: String?,
    val totalProjects: Int,
    val completedProjects: Int,
    val totalInvestmentAmount: Double,
    val currentInvestmentAmount: Double,
    val minInvestmentAmount: Double,
    val expectedReturn: Double, // в процентах
    val location: String,
    val rating: Double,
    val investorsCount: Int,
    val isActive: Boolean
)

