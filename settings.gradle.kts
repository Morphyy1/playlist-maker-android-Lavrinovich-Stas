pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
        plugins {
            // Убедитесь, что Kotlin и Compose Compiler ссылаются на правильные версии
            val kotlinVersion = "2.0.21"
            id("org.jetbrains.kotlin.android") version kotlinVersion
            id("org.jetbrains.kotlin.plugin.compose") version kotlinVersion // ✅ ВАЖНО!

        }
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Yandex Compose"
include(":app")
 