import java.util.Properties
import kotlin.apply

plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "me.velc.mwcm"
    compileSdk {
        version = release(37) {
            minorApiLevel = 0
        }
    }

    defaultConfig {
        applicationId = "me.velc.mwcar"
        minSdk = 19
        versionCode = 7
        versionName = "1.1.1"

        base.archivesName = "MWCM-$versionName"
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    val signingFile = project.file("signing.properties")
    if (signingFile.exists()) {
        signingConfigs {
            create("release") {
                val props = Properties().apply { signingFile.inputStream().use { load(it) } }
                storeFile = file(props["storeFile"] as String)
                storePassword = props["storePassword"] as String
                keyAlias = props["keyAlias"] as String
                keyPassword = props["keyPassword"] as String
            }
        }

        buildTypes {
            release {
                signingConfig = signingConfigs["release"]
            }
        }
    }
}

dependencies {
    compileOnly(libs.xposed)
    implementation(libs.gson)
}