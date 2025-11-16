package com.yet.data.mapper

import com.yet.data.model.HouseDTO
import com.yet.domain.model.House
import com.yet.domain.model.ListingType
import com.yet.domain.model.PropertyStatus
import com.yet.domain.model.PropertyType

/**
 * Функция расширения для преобразования HouseDTO в доменную модель House
 */
fun HouseDTO.toHouse(): House {
    // Маппим тип недвижимости
    val propertyType = when (type?.uppercase()) {
        "APARTMENT", "APARTAMENT" -> PropertyType.APARTMENT
        "HOUSE" -> PropertyType.HOUSE
        else -> null
    }
    
    // Определяем тип листинга на основе наличия tokens
    val listingType = if (tokens != null && tokens > 0) {
        ListingType.FRACTIONAL
    } else {
        ListingType.WHOLE
    }
    
    // Маппим статус (по умолчанию FOR_SALE, так как в API нет статуса)
    val status = PropertyStatus.FOR_SALE
    
    return House(
        id = id,
        name = name,
        address = address,
        area = area,
        images = images,
        cost = cost,
        tokens = tokens,
        type = type,
        description = name, // Используем name как description
        status = status,
        listingType = listingType,
        propertyType = propertyType,
        listedAt = null, // В API нет даты листинга
        agentId = null // В API нет agentId
    )
}

/**
 * Функция расширения для преобразования списка HouseDTO в список House
 */
fun List<HouseDTO>.toHouse(): List<House> = map { it.toHouse() }

