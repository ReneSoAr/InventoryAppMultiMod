plugins {
    id("inventoryappmultimod.android.library")
    id("inventoryappmultimod.android.hilt")
}

android {
    namespace = "com.example.inventoryappmultimod.feature.reports.data"
}

dependencies {
    implementation(project(":feature:reports:domain"))
    implementation(project(":feature:product:domain"))
    implementation(project(":feature:movement:domain"))
    implementation(project(":core:database"))
    implementation(project(":core:common"))

    implementation(libs.bundles.poi)
}
