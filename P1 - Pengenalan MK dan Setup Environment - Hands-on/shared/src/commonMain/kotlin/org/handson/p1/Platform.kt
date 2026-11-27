package org.handson.p1

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform