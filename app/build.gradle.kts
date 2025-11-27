plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.pocket"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.pocket"
        minSdk = 28
        targetSdk = 36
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)

    //RETROFIT sirve para consumir el api

    implementation("com.squareup.retrofit2:retrofit:2.9.0")

    //Libreria de Json para parsear el JSON
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

 //COROUTINES LIBERIA PARA MANEJAR LAS LLAMADAS DE RED DE FORMA ASINCRONA
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")


    //ViewModel y LiveData para arquitectura MMVVM y gestionar el estado de la aplicacion

    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.10.0")
    implementation("androidx.lifecycle:lifecyle-livedata-ktx:2.10.0")
    implementation("androidx.activity:activity-ktx:1.12.0")

    //LIBRERIA COIL PARA MANEJO DE IMAGENES POR URL

    implementation("io.coil-kt:coil:2.4.0")

    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)



}