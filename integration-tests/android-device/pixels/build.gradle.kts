// The device tests of kiterender-pixels and kiterender-pixels-testkit, at the minSdk of kiterender-pixels.
plugins {
    alias(libs.plugins.android.library)
}

val kiterenderVersion = providers.gradleProperty("kiterenderVersion").get()

android {
    namespace = "io.github.yuroyami.kiterender.devicetest"
    compileSdk { version = release(37) { minorApiLevel = 2 } }
    defaultConfig {
        minSdk = 21
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    testOptions { targetSdk = 37 }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    androidTestImplementation("io.github.yuroyami:kiterender-pixels:$kiterenderVersion")
    androidTestImplementation("io.github.yuroyami:kiterender-pixels-testkit:$kiterenderVersion")
    androidTestImplementation(libs.kotlin.test)
    androidTestImplementation(libs.androidx.test.core)
    androidTestImplementation(libs.androidx.test.runner)
    androidTestImplementation(libs.androidx.test.ext.junit)
}
