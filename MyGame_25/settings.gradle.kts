pluginManagement {
    repositories {
        google()
        gradlePluginPortal()
        mavenCentral()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven {
            url = uri("https://github.com/iboxdb/teadb/raw/repository")
        }
    }
}
rootProject.name = "MyGame"
include(":app")
include(":platform-desktop")

val playAssets = findProject(":platform-android") != null &&
    providers.gradleProperty("jmePlayAssets").map { it.toBooleanStrict() }.getOrElse(false)
if (findProject(":platform-desktop") != null || playAssets) {
    include(":game-assets")
    if (playAssets) project(":game-assets").buildFileName = "play.gradle.kts"
}
