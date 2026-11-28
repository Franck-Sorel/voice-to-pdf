import java.io.FileInputStream
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
}

fun loadKeystoreProps(): Properties? {
    // Never commit keystore.properties; it's gitignored (see .gitignore).
    val rootFile = rootProject.file("keystore.properties")
    return if (rootFile.exists()) {
        Properties().apply { load(FileInputStream(rootFile)) }
    } else {
        null
    }
}

val ksProps: Properties? = loadKeystoreProps()

// Version is injected at release time from the git tag (release.yml):
//   ./gradlew assembleRelease -PversionName=1.2.3 -PversionCode=10203
// Local builds fall back to these defaults.
val releaseVersionName: String =
    providers.gradleProperty("versionName").getOrElse("0.1.0")
val releaseVersionCode: Int =
    providers.gradleProperty("versionCode").map(String::toInt).getOrElse(1)

android {
    namespace = "com.sttapp"
    // The pinned 2026-stable dependencies require a newer compileSdk than 36.
    // AGP 9.5 supports up to 37; keep in sync with the toolchain action.
    // Compose BOM 2026.11.01 (androidx.compose 1.13.0) requires compileSdk 37.1+.
    compileSdk {
        version = release(37) { minorApiLevel = 2 }
    }

    // Pinned to AGP 9.5's default NDK so CI/local builds are reproducible.
    ndkVersion = "28.2.13676358"

    defaultConfig {
        applicationId = "com.sttapp"
        minSdk = 26
        targetSdk = 37
        versionCode = releaseVersionCode
        versionName = releaseVersionName

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables.useSupportLibrary = true

        // Target the common modern ABIs only — keeps APK size minimal.
        // arm64-v8a covers essentially all 4 GB student devices in the market.
        ndk {
            abiFilters += "arm64-v8a"
        }
    }

    signingConfigs {
        if (ksProps != null) {
            create("release") {
                // keystore.properties must use absolute paths for storeFile.
                storeFile = file(ksProps.getProperty("storeFile"))
                storePassword = ksProps.getProperty("storePassword")
                keyAlias = ksProps.getProperty("keyAlias")
                keyPassword = ksProps.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
            if (ksProps != null) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
    }

    lint {
        // Reliability gate. warningsAsErrors is intentionally OFF for now so
        // pre-existing scaffold warnings don't block CI; hard lint ERRORS still
        // abort the build (abortOnError). Re-enable warningsAsErrors once the
        // code is warning-clean.
        warningsAsErrors = false
        abortOnError = true
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
        jniLibs {
            // false = .so shipped uncompressed & page-aligned (faster load).
            // Leave as the default; do not flip to save a few MB.
            useLegacyPackaging = false
        }
    }

    // Native STT runtime (whisper.cpp). Only enabled when the pinned submodule
    // is present (app/src/main/cpp/whisper.cpp), so the base app still builds
    // without the NDK/submodule. Requires CMake + NDK in the SDK.
    if (file("src/main/cpp/whisper.cpp").exists()) {
        externalNativeBuild {
            cmake {
                path = file("src/main/cpp/CMakeLists.txt")
            }
        }
    }
}

ksp {
    arg("room.schemaLocation", "$projectDir/schemas")
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.extended)
    debugImplementation(libs.androidx.compose.ui.tooling)

    implementation(libs.androidx.navigation.compose)

    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)

    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    implementation(libs.androidx.hilt.navigation.compose)

    implementation(libs.kotlinx.coroutines.android)

    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)

    androidTestImplementation(libs.androidx.test.ext.junit)
    androidTestImplementation(libs.androidx.test.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
