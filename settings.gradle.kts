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

rootProject.name = "TaskManager"
include(":app")
include(":core")
include(":data")
include(":features")
include(":services")
include(":core:design")
include(":core:domain")
include(":core:utils")
include(":data:local")
include(":data:remote")
include(":data:repository")
include(":features:tasks")
include(":features:task-detail")
include(":features:settings")
include(":services:sync-service")
