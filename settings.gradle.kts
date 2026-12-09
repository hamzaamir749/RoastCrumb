rootProject.name = "RoastCrumb"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    includeBuild("build-logic")
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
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
    }
}




include(":app")
include(":core:domain")
include(":core:data")
include(":core:database")
include(":features:auth:data")
include(":features:auth:domain")
include(":features:auth:presentation")
include(":core:presentation:designsystem")
include(":core:presentation:ui")
include(":features:shop:domain")
include(":features:shop:data")
include(":features:shop:presentation")
