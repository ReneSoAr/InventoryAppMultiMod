plugins {
    id("inventoryappmultimod.android.library")
    id("inventoryappmultimod.android.compose")
    id("inventoryappmultimod.android.hilt")
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.example.inventoryappmultimod.feature.product.ui"
}

dependencies {
    implementation(project(":feature:product:domain"))
    implementation(project(":feature:category:domain"))
    implementation(project(":feature:category:ui"))
    implementation(project(":feature:barcode:domain"))
    implementation(project(":feature:movement:domain"))
    implementation(project(":core:ui"))
    implementation(project(":core:designsystem"))
    implementation(project(":core:common"))

    implementation(libs.navigation.compose)
    implementation(libs.hilt.navigation.compose)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.coil.compose)

    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.mockk)
    testImplementation(libs.turbine)
}
