import io.appmetrica.analytics.gradle.agp8.appmetrica
import io.appmetrica.analytics.gradle.common.tasks.UploadTask
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.application")
    id("io.appmetrica.analytics")
}

android {
    namespace = "io.appmetrica.analytics.gradle.plugin.sample.agp9"
    compileSdk = 36
    buildToolsVersion = "36.0.0"

    defaultConfig {
        applicationId = "io.appmetrica.analytics.gradle.plugin.sample.agp9"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        debug {}
        release {
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
            appmetrica {
                postApiKey.set("agp9-release-key")
            }
        }
    }

    flavorDimensions += listOf("first", "second")
    productFlavors {
        create("firstOne") {
            dimension = "first"
        }
        create("firstTwo") {
            dimension = "first"
            appmetrica {
                enable.set(false)
            }
        }
        create("secondOne") {
            dimension = "second"
        }
        create("secondTwo") {
            dimension = "second"
            appmetrica {
                enable.set(true)
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    ndkVersion = "21.1.6352462"
    externalNativeBuild {
        cmake {
            path = file("src/main/cpp/CMakeLists.txt")
            version = "3.10.2"
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_11)
    }
}

appmetrica {
    enable.set(true)
    offline.set(true)
    variants {
        create("firstTwoSecondTwoRelease") {
            postApiKey.set("otherApiKey")
        }
    }
    ndk {
        enable.set(true)
    }
}

tasks.withType<UploadTask>().configureEach {
    when (name) {
        "uploadFirstOneSecondOneReleaseAppMetricaMapping" -> doFirst {
            check((this as UploadTask).postApiKey.get() == "agp9-release-key") {
                "Expected the build type POST API key for release mapping upload"
            }
        }
        "uploadFirstTwoSecondTwoDebugAppMetricaNdkSymbols" -> doFirst {
            check((this as UploadTask).postApiKey.get().isEmpty()) {
                "Expected the default POST API key for debug NDK symbols upload"
            }
        }
    }
}

dependencies {
    implementation("io.appmetrica.analytics:analytics:8.2.0")
}
