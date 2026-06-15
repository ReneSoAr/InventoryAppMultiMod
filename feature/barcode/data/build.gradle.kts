plugins {
    id("inventoryappmultimod.android.library")
    id("inventoryappmultimod.android.hilt")
}

android {
    namespace = "com.example.inventoryappmultimod.feature.barcode.data"
}

dependencies {
    implementation(project(":feature:barcode:domain"))
    implementation(project(":feature:product:domain"))
    implementation(project(":core:database"))
    implementation(project(":core:common"))

    implementation(libs.bundles.camerax)
    implementation(libs.mlkit.barcode.scanning)
}
