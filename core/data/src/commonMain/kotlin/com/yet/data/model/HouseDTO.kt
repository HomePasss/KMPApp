package com.yet.data.model

import kotlinx.serialization.Serializable

@Serializable
data class HouseDTO(
    val id: Int,
    val name: String,
    val address: String,
    val area: Int? = null,
    val images: List<String>,
    val cost: Double? = null,
    val tokens: Int? = null,
    val type: String? = null
)

