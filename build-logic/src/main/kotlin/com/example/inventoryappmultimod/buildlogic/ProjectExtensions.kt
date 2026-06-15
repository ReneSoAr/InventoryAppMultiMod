package com.example.inventoryappmultimod.buildlogic

import com.android.build.api.dsl.CommonExtension
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.findByType
import org.gradle.kotlin.dsl.getByType

val Project.libs: VersionCatalog
    get() = extensions.getByType<VersionCatalogsExtension>().named("libs")

fun Project.android(action: CommonExtension<*, *, *, *, *, *>.() -> Unit) {
    extensions.findByType<CommonExtension<*, *, *, *, *, *>>()?.apply(action)
}
