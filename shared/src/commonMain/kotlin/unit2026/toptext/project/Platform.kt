package unit2026.toptext.project

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform