plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    kotlin("kapt")
    id("dagger.hilt.android.plugin")
}

android {
    namespace = "com.reto.tecnico.networking"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        minSdk = 21

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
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
    kotlinOptions {
        jvmTarget = "11"
    }
    flavorDimensions.add("type")

    productFlavors {
        create("dev") {
        }
        create("qa") {
        }
        create("prod") {
        }
    }
}

dependencies {
    implementation(project(":core:common"))
    implementation(project(":core:domain"))

    implementation(libs.coroutines.android)
    implementation(libs.javaxInject)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    debugImplementation(libs.chuckerteam.debug)
    //releaseImplementation(libs.chuckerteam.release)
    implementation(libs.squareupRetrofit)
    implementation(libs.squareupRetrofitGson)
    implementation(libs.squareupOkhttpLoggingInterceptor)
    implementation(libs.squareupOkhttp)


    implementation(libs.daggerHilt)
    kapt(libs.daggerHiltCompiler)
}