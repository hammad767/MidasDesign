package com.midasapps.midasdesign

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform