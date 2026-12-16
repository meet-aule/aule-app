plugins {
    id("com.android.application") version "9.5.3" apply false
    // AGP 9 compiles Kotlin itself (built-in Kotlin), so there is no
    // org.jetbrains.kotlin.android plugin. Declaring the Compose compiler
    // plugin here also sets the Kotlin Gradle plugin version AGP uses.
    id("org.jetbrains.kotlin.plugin.compose") version "2.5.0" apply false
}
