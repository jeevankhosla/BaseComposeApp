plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.autodemo.basecomposeapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.autodemo.basecomposeapp"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        getByName("debug") {
            buildConfigField(
                "String",
                "BASE_URL",
                "\"https://dev.api.myapp.com/\""
            )
            buildConfigField(
                "String",
                "ENV_NAME",
                "\"DEV\""
            )
            buildConfigField(
                "Boolean",
                "ENABLE_LOGGING",
                "true"
            )
        }

        create("staging") {
            initWith(getByName("debug"))
            matchingFallbacks += listOf("debug")

            buildConfigField(
                "String",
                "BASE_URL",
                "\"https://staging.api.myapp.com/\""
            )
            buildConfigField(
                "String",
                "ENV_NAME",
                "\"STAGING\""
            )
            buildConfigField(
                "Boolean",
                "ENABLE_LOGGING",
                "true"
            )
        }

        getByName("release") {
            buildConfigField(
                "String",
                "BASE_URL",
                "\"https://api.myapp.com/\""
            )
            buildConfigField(
                "String",
                "ENV_NAME",
                "\"PROD\""
            )
            buildConfigField(
                "Boolean",
                "ENABLE_LOGGING",
                "false"
            )

            isMinifyEnabled = true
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
        compose = true
        buildConfig = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)


    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // 🔥 REQUIRED for Icons.Default.*
    implementation(libs.androidx.material.icons.core)
    implementation(libs.androidx.material.icons.extended)


    // Hilt
    implementation(libs.hilt.android)
    implementation(libs.androidx.material3.window.size.class1.android)
    ksp(libs.hilt.compiler)
    implementation(libs.androidx.hilt.navigation.compose)

    // Retrofit
    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.gson)
    implementation(libs.okhttp.logging)

    // Room
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)

    // Navigation
    implementation(libs.androidx.navigation.compose)

    // Serialization
    implementation(libs.kotlinx.serialization.json)
}