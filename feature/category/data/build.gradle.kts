plugins {
    id("inventoryappmultimod.android.library")
    id("inventoryappmultimod.android.hilt")
}

android {
    namespace = "com.example.inventoryappmultimod.feature.category.data"
}

dependencies {
    implementation(project(":feature:category:domain"))
    implementation(project(":core:database"))
    implementation(project(":core:common"))
}
