plugins {
    id("inventoryappmultimod.android.library")
    id("inventoryappmultimod.android.compose")
    id("inventoryappmultimod.android.hilt")
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.example.inventoryappmultimod.feature.statistics.ui"
}

dependencies {
    implementation(project(":feature:statistics:domain"))
    implementation(project(":feature:movement:domain"))
    implementation(project(":core:ui"))
    implementation(project(":core:designsystem"))
    implementation(project(":core:common"))

    implementation(libs.navigation.compose)
    implementation(libs.hilt.navigation.compose)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.ycharts)
}
