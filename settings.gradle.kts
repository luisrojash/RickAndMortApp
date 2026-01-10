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

rootProject.name = "RickAndMortApp"
include(":app")
include(":core")
include(":features")
include(":features:character")
include(":features:characterdetail")
include(":core:designsystem")
include(":core:navigation")
include(":core:common")
include(":core:domain")
include(":core:networking")
include(":features:character:presentation")
include(":features:character:domain")
include(":features:character:infrastructure")
include(":features:characterdetail:presentation")
include(":features:characterdetail:domain")
include(":features:characterdetail:infrastructure")
