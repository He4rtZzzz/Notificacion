plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.tuempresa.notificacion"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.tuempresa.notificacion"
        minSdk = 26 // Android 8.0
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true
    }


    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    // Compose - El "pincel" para crear interfaces bonitas
    implementation("androidx.compose.ui:ui:1.6.0")
    implementation("androidx.compose.material3:material3:1.2.0")

    implementation("androidx.activity:activity-compose:1.8.2")

    // Core - El "cerebro" de nuestra app
    implementation("androidx.core:core-ktx:1.12.0")
}