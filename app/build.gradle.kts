plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.floatingmangaai"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.floatingmangaai"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.appcompat:appcompat:1.7.0")

    // อ่านข้อความภาษาญี่ปุ่นและภาษาอังกฤษ
    implementation("com.google.mlkit:text-recognition-japanese:16.0.1")
    implementation("com.google.mlkit:text-recognition:16.0.1")

    // ระบบแปลภาษา
    implementation("com.google.mlkit:translate:17.0.3")
}
