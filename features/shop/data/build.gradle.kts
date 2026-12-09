plugins {
    alias(libs.plugins.roastcrumb.android.library)
    alias(libs.plugins.roastcrumb.android.hilt)
}

android {
    namespace = "com.roastcrumb.shop.data"
}

dependencies {
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.serialization.json)

    implementation(projects.core.domain)
    implementation(projects.core.database)
    implementation(projects.features.shop.domain)
}
