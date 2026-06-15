plugins {
    id("inventoryappmultimod.android.library")
    id("inventoryappmultimod.android.hilt")
}

android {
    namespace = "com.example.inventoryappmultimod.feature.business.data"
}

dependencies {
    implementation(project(":feature:business:domain"))
    implementation(project(":core:database"))
    implementation(project(":core:common"))
}
