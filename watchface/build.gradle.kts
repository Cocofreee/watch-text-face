plugins {
    alias(libs.plugins.android.application)
}

android {
    enableKotlin = false
    namespace = "com.fernando.textface"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.fernando.textface"
        minSdk = 36
        targetSdk = 37
        versionCode = 8
        versionName = "1.4.0-panda.3"
    }

    buildTypes {
        debug {
            isMinifyEnabled = true
        }
        release {
            // TODO: add your own signingConfig here for Play releases.
            isMinifyEnabled = true
            // Never strip WFF resources.
            isShrinkResources = false
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}
