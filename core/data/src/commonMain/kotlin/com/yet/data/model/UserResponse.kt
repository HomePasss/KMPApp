package com.yet.data.model

import kotlinx.serialization.Serializable

@Serializable
data class UserResponse(
    val id: Int? = null,
    val wallet: String? = null,
    val name: String? = null,
    val surname: String? = null
)

