plugins {
    id("inventoryappmultimod.android.library")
    id("inventoryappmultimod.android.hilt")
}

android {
    namespace = "com.example.inventoryappmultimod.feature.dashboard.data"
}

dependencies {
    implementation(project(":feature:dashboard:domain"))
    implementation(project(":feature:product:domain"))
    implementation(project(":feature:movement:domain"))
    implementation(project(":core:database"))
    implementation(project(":core:common"))
}
