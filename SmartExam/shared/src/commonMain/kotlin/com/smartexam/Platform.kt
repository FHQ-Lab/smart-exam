package com.smartexam

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
