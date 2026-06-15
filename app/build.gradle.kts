plugins {
    id("inventoryappmultimod.android.application")
    id("inventoryappmultimod.android.compose")
    id("inventoryappmultimod.android.hilt")
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.example.inventoryappmultimod"

    defaultConfig {
        applicationId = "com.example.inventoryappmultimod"
    }
}

dependencies {
    // Feature UI
    implementation(project(":feature:business:ui"))
    implementation(project(":feature:category:ui"))
    implementation(project(":feature:product:ui"))
    implementation(project(":feature:movement:ui"))
    implementation(project(":feature:barcode:ui"))
    implementation(project(":feature:dashboard:ui"))
    implementation(project(":feature:statistics:ui"))
    implementation(project(":feature:reports:ui"))

    // Feature Data (required for Hilt bindings)
    implementation(project(":feature:business:data"))
    implementation(project(":feature:category:data"))
    implementation(project(":feature:product:data"))
    implementation(project(":feature:movement:data"))
    implementation(project(":feature:barcode:data"))
    implementation(project(":feature:dashboard:data"))
    implementation(project(":feature:statistics:data"))
    implementation(project(":feature:reports:data"))

    // Core
    implementation(project(":core:common"))
    implementation(project(":core:ui"))
    implementation(project(":core:designsystem"))
    implementation(project(":core:database"))

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.navigation.compose)
    implementation(libs.hilt.navigation.compose)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.work.runtime.ktx)
    implementation(libs.hilt.work)
}
