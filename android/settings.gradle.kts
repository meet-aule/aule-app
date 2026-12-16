// Maven Central answers GitHub's shared runners with 429 Too Many Requests
// whenever a build downloads many artifacts at once (a new Android Gradle
// plugin, a new Compose BOM). Google's mirror of Maven Central serves the
// same files without that limit; Maven Central stays as the fallback for
// anything the mirror does not have yet.
pluginManagement {
    repositories {
        google()
        maven("https://maven-central.storage-download.googleapis.com/maven2/")
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        maven("https://maven-central.storage-download.googleapis.com/maven2/")
        mavenCentral()
    }
}
rootProject.name = "Aule"
include(":app")
