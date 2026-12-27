// The device tests of the Android client of kiterender-surface-pixels.
// They use internal code of the module, so this module compiles its sources directly.
// Those sources use expect and actual, so this is a multiplatform module with one Android target.
// It reads kiterender-pixels and its test kit from the local Maven repository.
plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
}

val kiterenderVersion = providers.gradleProperty("kiterenderVersion").get()

kotlin {
    android {
        namespace = "io.github.yuroyami.kiterender.devicetest.surfacepixels"
        compileSdk { version = release(37) { minorApiLevel = 2 } }
        // PixelCopy from a Surface needs API 24.
        minSdk = 24
        withDeviceTestBuilder { sourceSetTreeName = "test" }.configure {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
    }
    compilerOptions { freeCompilerArgs.add("-Xexpect-actual-classes") }
    sourceSets {
        commonMain {
            kotlin.srcDirs("../../../kiterender-surface/src", "../../../kiterender-surface-pixels/src")
            dependencies {
                implementation("io.github.yuroyami:kiterender-pixels:$kiterenderVersion")
                implementation(libs.atomicfu)
            }
        }
        androidMain {
            kotlin.srcDirs(
                "../../../kiterender-surface/src@android",
                "../../../kiterender-surface/src@jvmAndAndroid",
                "../../../kiterender-surface-pixels/src@android",
            )
        }
        // The common tests of the module run on the device too.
        commonTest {
            kotlin.srcDir("../../../kiterender-surface-pixels/test")
            dependencies {
                implementation(libs.kotlin.test)
                implementation("io.github.yuroyami:kiterender-pixels-testkit:$kiterenderVersion")
            }
        }
        getByName("androidDeviceTest").dependencies {
            implementation(libs.androidx.activity)
            // Maps kotlin.test.Test of the shared tests to JUnit 4.
            implementation(libs.kotlin.test.junit)
            implementation(libs.androidx.test.core)
            implementation(libs.androidx.test.runner)
            implementation(libs.androidx.test.ext.junit)
        }
    }
}
