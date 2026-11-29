plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.prismui.showcase"
    compileSdk { version = release(37) { minorApiLevel = 2 } }
    defaultConfig {
        applicationId = "com.prismui.showcase.compose"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "0.1.3"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures { compose = true }
}

dependencies {
    implementation(project(":prismui"))
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
}
