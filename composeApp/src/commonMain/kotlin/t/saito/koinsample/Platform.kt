package t.saito.koinsample

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform