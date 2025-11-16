package com.yet.home

import androidx.compose.ui.window.ComposeUIViewController
import com.yet.home.di.initKoin

fun MainViewController() = ComposeUIViewController {
    initKoin()
    App()
}