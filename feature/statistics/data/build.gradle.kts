plugins {
    id("inventoryappmultimod.android.library")
    id("inventoryappmultimod.android.hilt")
}

android {
    namespace = "com.example.inventoryappmultimod.feature.statistics.data"
}

dependencies {
    implementation(project(":feature:statistics:domain"))
    implementation(project(":feature:movement:domain"))
    implementation(project(":core:database"))
    implementation(project(":core:common"))
}
