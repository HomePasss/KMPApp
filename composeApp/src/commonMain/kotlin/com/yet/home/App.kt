package com.yet.home

import androidx.compose.runtime.Composable
import com.yet.home.ui.component.theme.HomeTheme
import com.yet.home.ui.navigation.AppNavigation
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    HomeTheme {
        AppNavigation()
    }
}