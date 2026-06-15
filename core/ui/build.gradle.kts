plugins {
    id("inventoryappmultimod.android.library")
    id("inventoryappmultimod.android.compose")
    id("inventoryappmultimod.android.hilt")
}

android {
    namespace = "com.example.inventoryappmultimod.core.ui"
}

dependencies {
    implementation(project(":core:designsystem"))

    implementation(libs.coil.compose)
    implementation(libs.androidx.core.ktx)
}
