plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.ksp)
    alias(libs.plugins.detekt)
}

detekt {
    config.setFrom(rootProject.layout.projectDirectory.file("config/detekt/detekt.yml"))
    buildUponDefaultConfig = true
}

android {
    namespace = "com.lumenpearson.lessons.core.standalone"
    compileSdk = 37
    defaultConfig { minSdk = 26 }
    buildFeatures { buildConfig = false }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
    testOptions { unitTests.isIncludeAndroidResources = true }
    sourceSets {
        getByName("test").assets.directories += "$projectDir/schemas"
        getByName("androidTest").assets.directories += "$projectDir/schemas"
    }
}

kotlin {
    compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21) }
}

ksp { arg("room.schemaLocation", "$projectDir/schemas") }

// The upgrade regression reconstructs an old database from this exported schema.
tasks.withType<Test>().configureEach {
    val legacySchema = "schemas/com.lumenpearson.lessons.core.standalone.LocalClassDatabase/1.json"
    inputs.file(layout.projectDirectory.file(legacySchema))
        .withPropertyName("authoredV1Schema")
        .withPathSensitivity(PathSensitivity.RELATIVE)
}

dependencies {
    api(project(":core:model"))
    api(libs.kotlinx.coroutines.android)
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)
    testImplementation(libs.junit)
    testImplementation(libs.robolectric)
    // The migration refusal fixture is part of the shared Android test source set.
    add("kspTest", libs.androidx.room.compiler)
}
