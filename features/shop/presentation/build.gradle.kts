plugins {
    alias(libs.plugins.roastcrumb.android.feature.ui)
}

android {
    namespace = "com.roastcrumb.shop.presentation"
}

dependencies {
    implementation(projects.core.domain)
    implementation(projects.features.auth.domain)
}