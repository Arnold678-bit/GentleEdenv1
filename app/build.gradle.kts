import org.gradle.kotlin.dsl.implementation // This import is actually not needed here as 'implementation' is a configuration

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.gentleeden"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.gentleeden"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false // Standard setting for release builds, can be true for optimization
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true // Enables Jetpack Compose
    }
}

dependencies {
    // Core AndroidX libraries
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose) // For Activity integration with Compose

    // Jetpack Compose
    implementation(platform(libs.androidx.compose.bom)) // Compose Bill of Materials for version alignment
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview) // For Composable previews in Android Studio
    implementation(libs.androidx.compose.material3.material3) // Material Design 3 components
    implementation(libs.androidx.material.icons.extended) // Extended set of Material Icons
    implementation(libs.androidx.foundation) // Core foundation layout and drawing primitives
    implementation(libs.androidx.media3.exoplayer)
    implementation( libs.androidx.media3.exoplayer)
    implementation( libs.androidx.media3.ui)
    implementation (libs.androidx.media3.common)

    // Navigation
    implementation(libs.androidx.navigation.compose) // Jetpack Navigation for Compose

    // Firebase
    implementation(platform(libs.firebase.bom)) // Firebase Bill of Materials
    implementation(libs.firebase.auth) // Firebase Authentication
    implementation(libs.play.services.auth) // Google Sign-In (often used with Firebase Auth)
    implementation(libs.androidx.material3)
    implementation(libs.coil.compose.vlatestversion)

    // Image Loading
    implementation(libs.coil.compose) // Coil for image loading in Compose

    // Accompanist Pager (Consider migrating to androidx.compose.foundation.pager if possible, as Accompanist is largely deprecated)
    implementation(libs.accompanist.pager.v0280)
    implementation(libs.accompanist.pager.indicators.v0280)

    // Testing
    testImplementation(libs.junit) // JUnit for unit tests
    androidTestImplementation(libs.androidx.junit) // AndroidX Test library for JUnit
    androidTestImplementation(libs.androidx.espresso.core) // Espresso for UI tests
    androidTestImplementation(platform(libs.androidx.compose.bom)) // Compose BOM for testing libraries
    androidTestImplementation(libs.androidx.ui.test.junit4) // Compose UI testing

    // Debugging
    debugImplementation(libs.androidx.ui.tooling) // Additional tooling for Compose (e.g., Layout Inspector)
    debugImplementation(libs.androidx.ui.test.manifest) // Test manifest utilities
}

