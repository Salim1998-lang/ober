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
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Ober"
include(":app")
include(":core:common")
include(":core:data")
include(":core:domain")
include(":core:network")
include(":core:database")
include(":core:ui")
include(":feature:home")
include(":feature:catalog")
include(":feature:favorites")
include(":feature:cart")
include(":feature:auth")
 