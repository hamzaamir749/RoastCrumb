plugins {
    alias(libs.plugins.roastcrumb.android.library)
    alias(libs.plugins.roastcrumb.android.hilt)
}

android {
    namespace = "com.roastcrumb.auth.data"
}

dependencies {
    implementation(libs.kotlinx.coroutines.core)

    implementation(libs.kotlinx.serialization.json)

    implementation(projects.core.domain)
    implementation(projects.features.auth.domain)
    implementation(projects.core.data)
}