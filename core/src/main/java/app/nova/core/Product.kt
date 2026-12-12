package app.nova.core

enum class NovaProduct(val displayName: String, val packageFamily: String) {
    VIDEO("Nova Video", "youtube"),
    MUSIC("Nova Music", "youtube-music")
}

data class CompatibilityReport(
    val appVersion: String,
    val supported: Boolean,
    val notes: List<String> = emptyList()
)
