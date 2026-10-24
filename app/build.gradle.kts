plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "dev.fornax.youthtubemusic"
    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "dev.fornax.youthtubemusic"
        minSdk = 29
        targetSdk = 37
        versionCode = libs.versions.ytm.versionCode.get().toInt()
        versionName = libs.versions.ytm.versionName.get()
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("debug")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }



}

base {
    archivesName = "YouTubeMusic-${android.defaultConfig.versionName}-${android.defaultConfig.versionCode}"
}



dependencies {
    // Netzwerk & Extractor
    implementation(libs.newpipe.extractor)
    implementation(libs.squareup.okhttp)

    // AndroidX Core & Lifecycle
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.activity.compose)

    // Datastore & Media3
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.androidx.media3.exoplayer)
    implementation(libs.androidx.media3.ui)
    implementation(libs.androidx.media3.session)

    // --- COMPOSE CORE ---
    implementation(enforcedPlatform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.extended)

    // --- UNIT TESTS ---
    testImplementation(libs.junit)

    // --- ANDROID UI TESTS (Instrumented) ---
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // WICHTIG: Hier die BOM für die Tests hinzufügen, damit 'ui-test-junit4' aufgelöst werden kann!
    //androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)

    // --- DEBUG & TOOLING ---
    debugImplementation(libs.androidx.compose.ui.tooling) // Von 'implementation' nach 'debugImplementation' verschoben
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
