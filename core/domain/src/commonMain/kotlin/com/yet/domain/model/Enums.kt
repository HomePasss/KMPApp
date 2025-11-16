package com.yet.domain.model

enum class UserRole {
    BUYER, SELLER, INVESTOR, AGENT
}

enum class PropertyType {
    APARTMENT, HOUSE
}

enum class PropertyStatus {
    FOR_SALE, SOLD, FRACTIONAL_AVAILABLE
}

enum class ListingType {
    WHOLE, FRACTIONAL
}

enum class OfferStatus {
    PENDING, ACCEPTED, REJECTED
}
