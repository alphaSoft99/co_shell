plugins {
    id("com.android.application")
    id("dagger.hilt.android.plugin")
    id("com.google.devtools.ksp")
    id("kotlin-kapt")
    kotlin("android")
    id("com.google.gms.google-services")
    id("kotlin-parcelize")
}


android {
    namespace = "com.example.myapplication.android"
    compileSdk = 34
    defaultConfig {
        applicationId = "alpha.soft.coshell"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.4.7"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    implementation(project(":shared"))
    implementation("androidx.compose.ui:ui:1.5.0")
    implementation("androidx.compose.ui:ui-tooling:1.5.0")
    implementation("androidx.compose.ui:ui-tooling-preview:1.5.0")
    implementation("androidx.compose.foundation:foundation:1.5.0")
    implementation("androidx.compose.material:material:1.5.0")
    implementation("androidx.activity:activity-compose:1.7.2")
    implementation("androidx.compose.material:material-icons-extended")
    //Hilt
    implementation("com.google.dagger:hilt-android:2.44")
    implementation("com.google.firebase:firebase-firestore-ktx:24.7.0")
    kapt("com.google.dagger:hilt-android-compiler:2.44")
    //Hilt Navigation Compose
    implementation("androidx.hilt:hilt-navigation-compose:1.1.0-alpha01")

    implementation(platform("com.google.firebase:firebase-bom:32.2.2"))
    implementation("com.google.firebase:firebase-auth-ktx")
    //Play Services Auth
    implementation("com.google.android.gms:play-services-auth:20.5.0")
    //Accompanist
    implementation("androidx.navigation:navigation-compose:2.7.0")
    //Coil
    implementation("io.coil-kt:coil-compose:2.3.0")
    implementation("com.facebook.android:facebook-android-sdk:14.1.0")

    implementation("com.google.accompanist:accompanist-flowlayout:0.30.1")
    implementation("io.github.dokar3:sheets-m3:0.4.9")
    implementation("androidx.compose.material3:material3:1.1.1")
    implementation("androidx.compose.material3:material3-window-size-class:1.1.1")
}