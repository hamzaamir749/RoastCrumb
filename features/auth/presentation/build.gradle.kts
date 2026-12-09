plugins {
    alias(libs.plugins.roastcrumb.android.feature.ui)
}

android {
    namespace = "com.roastcrumb.auth.presentation"
}

dependencies {
    implementation(projects.core.domain)
    implementation(projects.features.auth.domain)
}