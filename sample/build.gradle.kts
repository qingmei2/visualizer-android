plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    signingConfigs {
        getByName("debug") {
            keyAlias = "qqqqqq"
            keyPassword = "qqqqqq"
            storeFile = file("debug.jks")
            storePassword = "qqqqqq"
        }
    }

    namespace = "com.paramsen.noise.sample"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.paramsen.noise.sample"
        minSdk = 26
        targetSdk = 36
        versionCode = 11
        versionName = "1.1"

        testInstrumentationRunner = "android.support.test.runner.AndroidJUnitRunner"

    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        viewBinding = true
        buildConfig = true
    }
    flavorDimensions+="sample"
    productFlavors {
        create("prod") {
            signingConfig = signingConfigs.getByName("debug")
            versionNameSuffix = "-prod"
            dimension = "sample"
        }
        create("devel") {
            versionNameSuffix = "-devel"
            dimension = "sample"
        }
    }
}

dependencies {
    implementation(libs.androidx.multidex)
    implementation(libs.rxandroid)
    implementation(libs.exoplayer)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.media3.common.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    api(project(":lib-visualizer-fft"))
    api(project(":lib-visualizer-support-exoplayer"))
}