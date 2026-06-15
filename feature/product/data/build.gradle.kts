plugins {
    id("inventoryappmultimod.android.library")
    id("inventoryappmultimod.android.hilt")
}

android {
    namespace = "com.example.inventoryappmultimod.feature.product.data"
}

dependencies {
    implementation(project(":feature:product:domain"))
    implementation(project(":feature:category:domain"))
    implementation(project(":feature:category:data"))
    implementation(project(":core:database"))
    implementation(project(":core:common"))

    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.mockk)
}
