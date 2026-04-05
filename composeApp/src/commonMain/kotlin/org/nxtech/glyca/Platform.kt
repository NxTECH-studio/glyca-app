package org.nxtech.glyca

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform