// Depends on kiterender-pixels-testkit alone and uses the types of kiterender-pixels, so it compiles
// only when the testkit exports kiterender-pixels.
@file:OptIn(org.jetbrains.kotlin.gradle.ExperimentalWasmDsl::class)

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kmp.library)
}

val kiterenderVersion = providers.gradleProperty("kiterenderVersion").get()

kotlin {
    jvm()
    android {
        namespace = "io.github.yuroyami.kiterender.consumer.testkit"
        compileSdk { version = release(37) { minorApiLevel = 2 } }
        minSdk = 21
    }
    iosArm64()
    wasmJs { browser() }

    sourceSets {
        commonMain.dependencies {
            implementation("io.github.yuroyami:kiterender-pixels-testkit:$kiterenderVersion")
        }
    }
}
