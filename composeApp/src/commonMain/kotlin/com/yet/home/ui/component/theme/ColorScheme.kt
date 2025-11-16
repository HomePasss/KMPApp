package com.yet.home.ui.component.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Пастельно-зеленая цветовая палитра
private val primaryLight = Color(0xFF2E7D32) // Темно-зеленый для primary
private val onPrimaryLight = Color(0xFFFFFFFF) // Белый текст на primary
private val primaryContainerLight = Color(0xFFACF2A8) // Светло-зеленый контейнер
private val onPrimaryContainerLight = Color(0xFF002200) // Темно-зеленый текст на контейнере

private val secondaryLight = Color(0xFF526350) // Серо-зеленый secondary
private val onSecondaryLight = Color(0xFFFFFFFF) // Белый текст на secondary
private val secondaryContainerLight = Color(0xFFD5E8D0) // Светло-серо-зеленый контейнер
private val onSecondaryContainerLight = Color(0xFF111F0F) // Темный текст на secondary контейнере

private val tertiaryLight = Color(0xFF39656C) // Серо-бирюзовый tertiary
private val onTertiaryLight = Color(0xFFFFFFFF) // Белый текст на tertiary
private val tertiaryContainerLight = Color(0xFFBCEBF2) // Светло-бирюзовый контейнер
private val onTertiaryContainerLight = Color(0xFF001F23) // Темный текст на tertiary контейнере

private val errorLight = Color(0xFFBA1A1A) // Красный для ошибок
private val onErrorLight = Color(0xFFFFFFFF) // Белый текст на error
private val errorContainerLight = Color(0xFFFFDAD6) // Светло-красный контейнер
private val onErrorContainerLight = Color(0xFF410002) // Темный текст на error контейнере

private val backgroundLight = Color(0xFFFCFDF7) // Очень светло-зеленый фон
private val onBackgroundLight = Color(0xFF1A1C19) // Темный текст на фоне
private val surfaceLight = Color(0xFFFCFDF7) // Светлая поверхность
private val onSurfaceLight = Color(0xFF1A1C19) // Темный текст на поверхности
private val surfaceVariantLight = Color(0xFFDEE5D9) // Серо-зеленый вариант поверхности
private val onSurfaceVariantLight = Color(0xFF424940) // Темный текст на surface variant

private val outlineLight = Color(0xFF717970) // Серый контур
private val outlineVariantLight = Color(0xFFC1C9BE) // Светло-серый вариант контура
private val scrimLight = Color(0xFF000000) // Черный scrim
private val inverseSurfaceLight = Color(0xFF2F312E) // Инвертированная поверхность
private val inverseOnSurfaceLight = Color(0xFFF0F1EC) // Светлый текст на инвертированной поверхности
private val inversePrimaryLight = Color(0xFF90D690) // Светло-зеленый инвертированный primary

// Темная тема
private val primaryDark = Color(0xFF90D690) // Светло-зеленый primary для темной темы
private val onPrimaryDark = Color(0xFF003A00) // Темно-зеленый текст на primary
private val primaryContainerDark = Color(0xFF0F5200) // Темно-зеленый контейнер
private val onPrimaryContainerDark = Color(0xFFACF2A8) // Светло-зеленый текст на контейнере

private val secondaryDark = Color(0xFFB9CCB5) // Светло-серо-зеленый secondary
private val onSecondaryDark = Color(0xFF253423) // Темный текст на secondary
private val secondaryContainerDark = Color(0xFF3B4B39) // Темно-серо-зеленый контейнер
private val onSecondaryContainerDark = Color(0xFFD5E8D0) // Светлый текст на secondary контейнере

private val tertiaryDark = Color(0xFFA0CFD5) // Светло-бирюзовый tertiary
private val onTertiaryDark = Color(0xFF00363B) // Темный текст на tertiary
private val tertiaryContainerDark = Color(0xFF1E4E53) // Темно-бирюзовый контейнер
private val onTertiaryContainerDark = Color(0xFFBCEBF2) // Светлый текст на tertiary контейнере

private val errorDark = Color(0xFFFFB4AB) // Светло-красный error
private val onErrorDark = Color(0xFF690005) // Темный текст на error
private val errorContainerDark = Color(0xFF93000A) // Темно-красный контейнер
private val onErrorContainerDark = Color(0xFFFFDAD6) // Светлый текст на error контейнере

private val backgroundDark = Color(0xFF0F1410) // Темно-зеленый фон
private val onBackgroundDark = Color(0xFFE1E3DD) // Светлый текст на фоне
private val surfaceDark = Color(0xFF0F1410) // Темная поверхность
private val onSurfaceDark = Color(0xFFE1E3DD) // Светлый текст на поверхности
private val surfaceVariantDark = Color(0xFF424940) // Темно-серо-зеленый вариант поверхности
private val onSurfaceVariantDark = Color(0xFFC1C9BE) // Светлый текст на surface variant

private val outlineDark = Color(0xFF8B9389) // Светло-серый контур
private val outlineVariantDark = Color(0xFF424940) // Темный вариант контура
private val scrimDark = Color(0xFF000000) // Черный scrim
private val inverseSurfaceDark = Color(0xFFE1E3DD) // Инвертированная поверхность
private val inverseOnSurfaceDark = Color(0xFF2F312E) // Темный текст на инвертированной поверхности
private val inversePrimaryDark = Color(0xFF2E7D32) // Темно-зеленый инвертированный primary

// Светлая цветовая схема
val LightColorScheme = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    secondaryContainer = secondaryContainerLight,
    onSecondaryContainer = onSecondaryContainerLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    onTertiaryContainer = onTertiaryContainerLight,
    error = errorLight,
    onError = onErrorLight,
    errorContainer = errorContainerLight,
    onErrorContainer = onErrorContainerLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
    outline = outlineLight,
    outlineVariant = outlineVariantLight,
    scrim = scrimLight,
    inverseSurface = inverseSurfaceLight,
    inverseOnSurface = inverseOnSurfaceLight,
    inversePrimary = inversePrimaryLight,
)

// Темная цветовая схема
val DarkColorScheme = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    secondaryContainer = secondaryContainerDark,
    onSecondaryContainer = onSecondaryContainerDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    tertiaryContainer = tertiaryContainerDark,
    onTertiaryContainer = onTertiaryContainerDark,
    error = errorDark,
    onError = onErrorDark,
    errorContainer = errorContainerDark,
    onErrorContainer = onErrorContainerDark,
    background = backgroundDark,
    onBackground = onBackgroundDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark,
    surfaceVariant = surfaceVariantDark,
    onSurfaceVariant = onSurfaceVariantDark,
    outline = outlineDark,
    outlineVariant = outlineVariantDark,
    scrim = scrimDark,
    inverseSurface = inverseSurfaceDark,
    inverseOnSurface = inverseOnSurfaceDark,
    inversePrimary = inversePrimaryDark,
)
