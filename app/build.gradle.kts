import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlinAndroid)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.google.ksp)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.kotlin.parcelize)
    alias(libs.plugins.googleServices)
//    id("dagger.hilt.android.plugin")
}
apply(from = "signing-tasks.gradle.kts")

val keystoreProperties = Properties().apply {
//    val file = File(rootProject.projectDir.parent, "key.properties")
    val file = rootProject.file("key.properties")

    if (file.exists()) {
        file.inputStream().use { load(it) }
    }
}

android {
    namespace = "com.parikshapro.library"
    compileSdk = 36

//    composeOptions {
//        kotlinCompilerExtensionVersion = "1.5.15"
//    }
    lint {
        disable.add("NullSafeMutableLiveData")
    }

    defaultConfig {
        applicationId = "com.parikshapro.library"
        minSdk = 24
        targetSdk = 36
        versionCode = 65
        versionName = "1.0.65"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        buildConfigField(
            "boolean", "DEBUG_OVERALL",
            "true"
        )

        buildConfigField(
            "String", "API_BASE_URL",
            "\"https://bk.parikshapro.com/\""
        )

        buildConfigField(
            "String", "PAYMENT_API_BASE_URL",
            "\"https://node-bk.parikshapro.com/\""
        )

        buildConfigField(
            "String", "PHONEPE_CLIENT_ID",
            "\"M23TBCQ3JF0UZ\""
        )

        buildConfigField(
            "String", "PHONEPE_CLIENT_SECRET",
            "\"bbdff7f5-ef13-4cf9-aec3-7c65a04f2e7c\""
        )

        buildConfigField(
            "int", "PHONEPE_CLIENT_VERSION",
            "1"
        )

        buildConfigField(
            "String", "PHOTO_BASE_URL",
            "\"https://d2xayaqdeuvii7.cloudfront.net/\""
        )
    }

    signingConfigs {

        create("release") {

            keyAlias = keystoreProperties.getProperty("keyAlias")
            keyPassword = keystoreProperties.getProperty("keyPassword")
            storeFile = if (keystoreProperties.getProperty("storeFile") != null) rootProject.file(
                keystoreProperties.getProperty("storeFile")
            ) else null
            storePassword = keystoreProperties.getProperty("storePassword")
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            buildConfigField(
                "boolean", "DEBUG_OVERALL",
                "false"
            )
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("release")
        }
    }



    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
//        isCoreLibraryDesugaringEnabled  = true
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    lint {
        checkReleaseBuilds = false
        abortOnError = false
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.ui.text.google.fonts)
    implementation(libs.androidx.core.splashscreen)

    implementation(libs.play.services.auth)
    implementation(libs.play.services.identity)
    // adaptive
    implementation(libs.androidx.material3.adaptive.navigation.suite)


//    navigation
    implementation(libs.androidx.navigation.compose)


    // hilt
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)

    implementation(libs.androidx.hilt.navigation.compose)

    implementation(libs.jakewharton.timber)

    // retrofit & moshi
    implementation(libs.retrofit)
    implementation(libs.retrofit.moshi)
    implementation(libs.moshi)
    implementation(libs.moshi.kotlin)
    ksp(libs.moshi.kotlin.codegen)

    // okhttp
    implementation(libs.okhttp.logging)

    // Datastore
    implementation(libs.datastore.preferences)


    // Paging
    implementation(libs.paging.runtime)
    implementation(libs.paging.compose)


    // event
    implementation(libs.compose.state.events)

    // coil
    implementation(libs.coil3.compose)
    implementation(libs.coil3.okhttp)

    // firebase
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.analytics)
    implementation(libs.firebase.auth)

    // Play Services Auth (resolves BeginSignInRequest crash)
//    implementation(libs.play.services.auth)
//    implementation(libs.play.services.identity)


// Add Play Services BOM so all com.google.android.gms libs are aligned
//    implementation(platform(libs.play.services.bom))
    // credentials
    implementation(libs.androidx.credentials)
    // Android 13 and below.
    implementation(libs.androidx.credentials.play.services)
    implementation(libs.google.identity)
    implementation(libs.androidx.exifinterface)
    implementation(libs.compressor)

    // phonepay

    implementation(libs.intentsdk)

    // browser
    implementation(libs.androidx.browser)


//    ksp("com.google.dagger:hilt-compiler:2.40.5")
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}

/*

tasks.register("checkApkSignature") {
    group = "verification"
    description = "Verifies the APK signature using apksigner"

    doLast {
        val sdkDir = android.sdkDirectory
        val compileSdk = android.compileSdk
        val buildToolsDir = File(sdkDir, "build-tools")

        val expectedVersion = "$compileSdk.0.0"
        val expectedDir = File(buildToolsDir, expectedVersion)

        // Function to find apksigner(.bat) file in a given directory
        fun findApkSigner(dir: File): File? {
            val bat = File(dir, "apksigner.bat")
            val unix = File(dir, "apksigner")
            return when {
                bat.exists() -> bat
                unix.exists() -> unix
                else -> null
            }
        }

        // Try to use apksigner from compileSdk version
        val expectedApkSigner = findApkSigner(expectedDir)

        // Fallback to latest available apksigner
        val fallbackSigner = buildToolsDir.listFiles()
            ?.filter { it.isDirectory }
            ?.mapNotNull { dir -> findApkSigner(dir)?.let { dir.name to it } }
            ?.maxByOrNull { it.first }

        val selectedApkSigner = expectedApkSigner ?: fallbackSigner?.second
        ?: throw GradleException("No valid apksigner (.bat or binary) found in build-tools directory")

        if (expectedApkSigner == null && fallbackSigner != null) {
            logger.warn("Build-tools $expectedVersion not found. Falling back to ${fallbackSigner.first}")
        }

        exec {
            commandLine(
                selectedApkSigner.absolutePath,
                "verify",
                "--verbose",
                "--print-certs",
                "${buildDir}/outputs/apk/release/app-release.apk"
            )
        }
    }
}*/
