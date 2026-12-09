plugins {
    alias(libs.plugins.roastcrumb.android.library)
    alias(libs.plugins.roastcrumb.android.hilt)
}

android {
    namespace = "com.roastcrumb.core.data"
}

dependencies {
    implementation(libs.timber)
    implementation(projects.core.domain)
    implementation(projects.core.database)

}