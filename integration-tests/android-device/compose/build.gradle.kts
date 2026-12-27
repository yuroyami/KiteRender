// The device tests of kiterender-pixels-compose, at its minSdk.
plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.compose.compiler)
}

val kiterenderVersion = providers.gradleProperty("kiterenderVersion").get()

android {
    namespace = "io.github.yuroyami.kiterender.devicetest.compose"
    compileSdk { version = release(37) { minorApiLevel = 2 } }
    defaultConfig {
        minSdk = 24
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    testOptions { targetSdk = 37 }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    androidTestImplementation("io.github.yuroyami:kiterender-pixels-compose:$kiterenderVersion")
    androidTestImplementation("io.github.yuroyami:kiterender-pixels-testkit:$kiterenderVersion")
    // The tear test shows a LiveImage with Image in a ComponentActivity.
    androidTestImplementation(libs.compose.foundation)
    androidTestImplementation(libs.androidx.activity.compose)
    androidTestImplementation(libs.kotlin.test)
    androidTestImplementation(libs.androidx.test.core)
    androidTestImplementation(libs.androidx.test.runner)
    androidTestImplementation(libs.androidx.test.ext.junit)
}
