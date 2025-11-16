package com.yet.data.api

import com.yet.data.model.HouseDTO
import com.yet.data.model.UserResponse
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.Query
import de.jensklingenberg.ktorfit.http.Path

interface HouseApi {

    @GET("houses")
    suspend fun getHouses(
        @Query("n") count: Int = 10
    ): List<HouseDTO>

    @GET("user_houses")
    suspend fun getUserHouses(
        @Query("user_id") userId: Int,
        @Query("n") count: Int = 10
    ): List<HouseDTO>

    @GET("user/{user_id}")
    suspend fun getUser(
        @Path("user_id") userId: Int
    ): UserResponse
}

