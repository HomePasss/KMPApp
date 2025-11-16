package com.yet.home.ui.navigation

import androidx.compose.runtime.Composable

@Composable
fun AppNavigation() {
    // Always show main navigation, authentication check will be handled in profile screen
    MainNavigation()
}
