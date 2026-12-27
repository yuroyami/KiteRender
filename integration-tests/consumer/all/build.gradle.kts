// Uses each published module except the JNI libraries, on the JVM, Android, iOS and wasmJs.
@file:OptIn(org.jetbrains.kotlin.gradle.ExperimentalWasmDsl::class)

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kmp.library)
}

val kiterenderVersion = providers.gradleProperty("kiterenderVersion").get()

kotlin {
    jvm()
    android {
        namespace = "io.github.yuroyami.kiterender.consumer"
        compileSdk { version = release(37) { minorApiLevel = 2 } }
        minSdk = 24
    }
    iosArm64()
    wasmJs { browser() }

    // kiterender-pixels-skia has every platform here except Android.
    applyDefaultHierarchyTemplate {
        common {
            group("skiko") {
                withJvm()
                withIos()
                withWasmJs()
            }
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation("io.github.yuroyami:kiterender-pixels-compose:$kiterenderVersion")
            implementation("io.github.yuroyami:kiterender-pixels-testkit:$kiterenderVersion")
            implementation("io.github.yuroyami:kiterender-surface-compose:$kiterenderVersion")
            implementation("io.github.yuroyami:kiterender-surface-pixels:$kiterenderVersion")
            implementation("io.github.yuroyami:kiterender-vector:$kiterenderVersion")
        }
        getByName("skikoMain").dependencies {
            implementation("io.github.yuroyami:kiterender-pixels-skia:$kiterenderVersion")
        }
        wasmJsMain.dependencies {
            implementation("io.github.yuroyami:kiterender-pixels-browser:$kiterenderVersion")
        }
    }
}
