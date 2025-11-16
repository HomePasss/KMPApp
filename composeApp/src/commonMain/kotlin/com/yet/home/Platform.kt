package com.yet.home

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform