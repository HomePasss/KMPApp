package com.yet.home.ui.navigation

import kotlinx.serialization.Serializable

/**
 * Типобезопасные маршруты навигации с использованием Kotlin Serialization
 */
@Serializable
sealed class NavDestination {
    @Serializable
    data object Home : NavDestination()
    
    @Serializable
    data object Search : NavDestination()
    
    @Serializable
    data object Investments : NavDestination()
    
    @Serializable
    data object Profile : NavDestination()
    @Serializable
    data class PropertyDetails(
        val listingId: String
    ) : NavDestination()
    
    @Serializable
    data class Invest(
        val listingId: String
    ) : NavDestination()
    @Serializable
    data class InvestmentSuccess(
        val listingId: String,
        val sharePercentage: Float,
        val investmentAmount: Double,
        val propertyTitle: String
    ) : NavDestination()
    
    @Serializable
    data class ConstructionCompanyDetails(
        val companyId: String
    ) : NavDestination()
    
    @Serializable
    data class InvestInCompany(
        val companyId: String
    ) : NavDestination()
}

