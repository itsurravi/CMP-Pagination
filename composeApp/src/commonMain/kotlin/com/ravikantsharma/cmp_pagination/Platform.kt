package com.ravikantsharma.cmp_pagination

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform