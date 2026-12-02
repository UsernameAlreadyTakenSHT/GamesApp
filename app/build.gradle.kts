plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "io.github.usernamealreadytakensht.games"
    compileSdk {
        // Compose 1.13 (BOM 2026.11) needs the 37.1 APIs.
        version = release(37) { minorApiLevel = 1 }
    }

    defaultConfig {
        applicationId = "io.github.usernamealreadytakensht.games"
        minSdk = 29
        targetSdk = 37
        versionCode = 18
        versionName = "0.6.1"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    // Release signing: the keystore and its passwords live outside the repo, in the user's
    // ~/.gradle/gradle.properties (GAMES_RELEASE_*). Without them the release APK is unsigned.
    val releaseStore = project.findProperty("GAMES_RELEASE_STORE_FILE") as String?
    signingConfigs {
        if (releaseStore != null) {
            create("release") {
                storeFile = file(releaseStore)
                storePassword = project.findProperty("GAMES_RELEASE_STORE_PASSWORD") as String?
                keyAlias = project.findProperty("GAMES_RELEASE_KEY_ALIAS") as String?
                keyPassword = project.findProperty("GAMES_RELEASE_KEY_PASSWORD") as String?
            }
        }
    }

    buildTypes {
        debug {
            // `-PappIdSuffix=.foo` installs a side-by-side debug build (parallel work-streams on one emulator).
            applicationIdSuffix = (project.findProperty("appIdSuffix") as String?)?.takeIf { it.isNotBlank() }
        }
        release {
            // R8: shrinks the code (~24 MB of dex) and strips Log.d/v; rules in src/main/keepRules.
            optimization {
                enable = true
            }
            if (releaseStore != null) signingConfig = signingConfigs.getByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
    androidResources {
        // Lc0 networks (.lc0 = gzipped protobuf) are already compressed; keep them stored as-is so
        // they can be sized and streamed. They are not named .gz because AGP would un-gzip them.
        noCompress.add("lc0")
        noCompress.add("onnx")
        // .nnue nets are left compressed (~40-60% smaller): they are copied out to filesDir anyway.
    }
    splits {
        // One APK per ABI: the engines weigh ~280 MB per architecture, so a universal APK
        // would be twice that. Android Studio picks the right split for the target device.
        abi {
            isEnable = true
            reset()
            include("arm64-v8a", "x86_64")
            isUniversalApk = false
        }
    }
    packaging {
        // Extract libstockfish.so to disk (nativeLibraryDir) so it can be run as a process.
        jniLibs {
            useLegacyPackaging = true
        }
    }
    sourceSets {
        getByName("main") {
            // OpenTafl's engine core (Java), copied by opentafl/build.sh, plus our stubs for the
            // few desktop-UI classes it references. It referees and plays hnefatafl in-process.
            java.directories.addAll(listOf("../opentafl/java", "../opentafl/stubs"))
            // R8 keep rules (ONNX Runtime, OpenTafl, Log stripping).
            keepRules.directories.add("src/main/keepRules")
        }
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.chesslib)
    implementation(libs.onnxruntime.android)
    testImplementation(libs.junit)
    testImplementation(libs.json) // real org.json (android.jar only has stubs)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}