plugins {
    id("inventoryappmultimod.android.library")
    id("inventoryappmultimod.android.room")
    id("inventoryappmultimod.android.hilt")
}

android {
    namespace = "com.example.inventoryappmultimod.core.database"
}

dependencies {
    implementation(project(":core:common"))
    implementation(libs.androidx.core.ktx)
    implementation(libs.kotlinx.coroutines.core)
}
