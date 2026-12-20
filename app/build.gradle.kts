plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.dawoodzai.medical"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.dawoodzai.medical"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
