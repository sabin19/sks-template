plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.compose.compiler)
}

android {
    namespace = "com.sks.template.app"
    val sdkVersion = libs.versions.android.compileSdk.get()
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
        applicationId = "com.sks.template.app"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0.0"
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(projects.shared)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.koin.android)
    implementation(libs.koin.compose)
}
