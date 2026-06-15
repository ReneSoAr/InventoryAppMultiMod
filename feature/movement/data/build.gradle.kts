plugins {
    id("inventoryappmultimod.android.library")
    id("inventoryappmultimod.android.hilt")
}

android {
    namespace = "com.example.inventoryappmultimod.feature.movement.data"
}

dependencies {
    implementation(project(":feature:movement:domain"))
    implementation(project(":feature:product:domain"))
    implementation(project(":core:database"))
    implementation(project(":core:common"))

    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.mockk)
}
