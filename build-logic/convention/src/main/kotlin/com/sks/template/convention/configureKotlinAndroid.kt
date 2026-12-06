package com.sks.template.convention

import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Project

internal fun Project.configureKotlinAndroid(
    extension: LibraryExtension
) {
    extension.apply {
        val moduleName = path.split(":").drop(1).joinToString(".")
        namespace = if (moduleName.isNotEmpty()) "com.sks.template.$moduleName" else "com.sks.template"

        val sdkVersion = libs.findVersion("android-compileSdk").get().requiredVersion
        val sdkParts = sdkVersion.split(".")
        val major = sdkParts[0].toInt()
        val minor = if (sdkParts.size > 1) sdkParts[1].toInt() else null
        compileSdk {
            version = if (minor != null) {
                release(major) {
                    minorApiLevel = minor
                }
            } else {
                release(major)
            }
        }
        defaultConfig {
            minSdk = libs.findVersion("android-minSdk").get().requiredVersion.toInt()
        }
        testOptions {
            unitTests {
                isIncludeAndroidResources = true
            }
        }
        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_21
            targetCompatibility = JavaVersion.VERSION_21
        }
        packaging {
            resources {
                excludes += "/META-INF/{AL2.0,LGPL2.1}"
            }
        }
    }
}
