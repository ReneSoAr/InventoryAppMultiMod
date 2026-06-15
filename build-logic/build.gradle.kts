plugins {
    `kotlin-dsl`
}

group = "com.example.inventoryappmultimod.buildlogic"

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.kotlin.compose.gradlePlugin)
    compileOnly(libs.ksp.gradlePlugin)
    compileOnly(libs.hilt.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "inventoryappmultimod.android.application"
            implementationClass = "com.example.inventoryappmultimod.buildlogic.AndroidApplicationConventionPlugin"
        }
        register("androidLibrary") {
            id = "inventoryappmultimod.android.library"
            implementationClass = "com.example.inventoryappmultimod.buildlogic.AndroidLibraryConventionPlugin"
        }
        register("androidCompose") {
            id = "inventoryappmultimod.android.compose"
            implementationClass = "com.example.inventoryappmultimod.buildlogic.AndroidComposeConventionPlugin"
        }
        register("androidHilt") {
            id = "inventoryappmultimod.android.hilt"
            implementationClass = "com.example.inventoryappmultimod.buildlogic.AndroidHiltConventionPlugin"
        }
        register("androidRoom") {
            id = "inventoryappmultimod.android.room"
            implementationClass = "com.example.inventoryappmultimod.buildlogic.AndroidRoomConventionPlugin"
        }
        register("jvmLibrary") {
            id = "inventoryappmultimod.jvm.library"
            implementationClass = "com.example.inventoryappmultimod.buildlogic.KotlinJvmConventionPlugin"
        }
    }
}
