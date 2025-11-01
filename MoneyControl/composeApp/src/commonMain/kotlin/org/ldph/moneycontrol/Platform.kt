package org.ldph.moneycontrol

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform