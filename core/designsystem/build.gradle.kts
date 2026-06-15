plugins {
    id("inventoryappmultimod.android.library")
    id("inventoryappmultimod.android.compose")
}

android {
    namespace = "com.example.inventoryappmultimod.core.designsystem"
}

dependencies {
    implementation(libs.androidx.core.ktx)
}
