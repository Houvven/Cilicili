package com.houvven.cilicili

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform