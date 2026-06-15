plugins {
    id("inventoryappmultimod.android.library")
    id("inventoryappmultimod.android.compose")
    id("inventoryappmultimod.android.hilt")
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.example.inventoryappmultimod.feature.barcode.ui"
}

dependencies {
    implementation(project(":feature:barcode:domain"))
    implementation(project(":feature:barcode:data"))
    implementation(project(":feature:product:domain"))
    implementation(project(":core:ui"))
    implementation(project(":core:designsystem"))
    implementation(project(":core:common"))

    implementation(libs.navigation.compose)
    implementation(libs.hilt.navigation.compose)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.bundles.camerax)
}
