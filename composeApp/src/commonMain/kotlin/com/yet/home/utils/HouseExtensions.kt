package com.yet.home.utils

import com.yet.domain.model.House

/**
 * Генерирует стабильный случайный процент доступности на основе id дома
 * Диапазон: 5-30%
 */
fun House.getAvailablePercent(): Int {
    // Используем id как seed для генерации стабильного значения
    val seed = id.toLong()
    val random = kotlin.random.Random(seed)
    return random.nextInt(5, 31) // от 5 до 30 включительно
}

/**
 * Генерирует стабильный случайный процент возврата на основе id дома
 * Диапазон: 5-20%
 */
fun House.getReturnPercent(): Double {
    // Используем id как seed для генерации стабильного значения
    // Используем другой seed (id * 2) чтобы получить разные значения от availablePercent
    val seed = id.toLong() * 2
    val random = kotlin.random.Random(seed)
    return random.nextDouble(5.0, 20.1) // от 5.0 до 20.0 включительно
}

