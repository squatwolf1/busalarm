plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

val buildNumber = (System.getenv("BUILD_NUMBER") ?: "1").toInt()

android {
    namespace = "com.squatwolf.dotgongbang"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.squatwolf.dotgongbang"
        minSdk = 29
        targetSdk = 35
        versionCode = buildNumber
        versionName = "1.0.$buildNumber"
    }

    // 개인용 앱이라 서명 키를 저장소에 둔다. 키가 같아야 덮어 설치된다.
    signingConfigs {
        create("app") {
            storeFile = file("signing.keystore")
            storePassword = "dotgongbang123"
            keyAlias = "dotgongbang"
            keyPassword = "dotgongbang123"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("app")
        }
        debug {
            signingConfig = signingConfigs.getByName("app")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.16.0")
    implementation("androidx.activity:activity-ktx:1.10.1")
    implementation("androidx.webkit:webkit:1.13.0")
}
