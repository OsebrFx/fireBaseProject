plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    // Plugin dyali Firebase - khaso يكون hna f app module
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.firebaseproject"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.firebaseproject"
        minSdk = 24  // Android 7.0
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    // AndroidX Dependencies
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // Firebase BOM - هادي كتحكم f versions dyali Firebase
    implementation(platform("com.google.firebase:firebase-bom:32.7.0"))

    // Firebase Cloud Messaging - هادا لي غادي نستعملوه للإشعارات
    implementation("com.google.firebase:firebase-messaging-ktx")

    // Firebase Analytics (اختياري ولكن ينصح به)
    implementation("com.google.firebase:firebase-analytics-ktx")

    // Testing Dependencies
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}
