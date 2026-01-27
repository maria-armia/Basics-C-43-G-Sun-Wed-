plugins {    // to develop any thing مكان كلمة ابليكشن احط اى حاجه
    alias(libs.plugins.android.application)
} // project compile

android {
    namespace = "com.example.basicsc43gsunwed"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.basicsc43gsunwed"
        minSdk = 25
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes { // many kinds such release
        release {
            isMinifyEnabled = false  // such compress code
            proguardFiles(  // classes and methods and variables
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}  // android configuration of the project

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
} // codes that needs another code انى لو عاوزة استخدم ليبرارى معينه انيمشن مثلا اخد كودها و احطه هنا