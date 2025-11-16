package com.yet.home.utils

import kotlin.math.roundToLong

fun formatTwoDecimalCommon(value: Double): String {
    // Умножаем на 100, округляем до ближайшего целого, чтобы отсечь лишние знаки
    val rounded = (value * 100).roundToLong()
    
    // Получаем целую часть
    val integerPart = rounded / 100
    
    // Получаем дробную часть
    val fractionalPart = rounded % 100
    
    // Для отрицательных чисел `rounded % 100` тоже будет отрицательным, берем по модулю
    val positiveFractionalPart = kotlin.math.abs(fractionalPart)

    // Форматируем дробную часть, чтобы она всегда имела 2 цифры (например, 5 -> "05")
    val fractionalString = positiveFractionalPart.toString().padStart(2, '0')

    return "$integerPart.$fractionalString"
}

fun formatNumberWithSpaces(value: Long): String {
    return value.toString().reversed().chunked(3).joinToString(" ").reversed()
}

fun formatCurrencyRubles(value: Double): String {
    val rounded = value.roundToLong()
    val formatted = formatNumberWithSpaces(rounded)
    return "$$formatted"
}

fun formatCurrencyRublesCompact(value: Double): String {
    val rounded = value.roundToLong()
    return "$$rounded"
}