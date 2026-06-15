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
        maven { url = uri("https://jitpack.io") }
    }
}

rootProject.name = "InventoryAppMultiMod"

// Core
include(":core:common")
include(":core:designsystem")
include(":core:ui")
include(":core:database")

// Features
include(":feature:business:domain")
include(":feature:business:data")
include(":feature:business:ui")

include(":feature:category:domain")
include(":feature:category:data")
include(":feature:category:ui")

include(":feature:product:domain")
include(":feature:product:data")
include(":feature:product:ui")

include(":feature:movement:domain")
include(":feature:movement:data")
include(":feature:movement:ui")

include(":feature:barcode:domain")
include(":feature:barcode:data")
include(":feature:barcode:ui")

include(":feature:dashboard:domain")
include(":feature:dashboard:data")
include(":feature:dashboard:ui")

include(":feature:statistics:domain")
include(":feature:statistics:data")
include(":feature:statistics:ui")

include(":feature:reports:domain")
include(":feature:reports:data")
include(":feature:reports:ui")

// App
include(":app")
