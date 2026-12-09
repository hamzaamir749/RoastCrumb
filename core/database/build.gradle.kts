plugins {
    alias(libs.plugins.roastcrumb.android.library)
    alias(libs.plugins.roastcrumb.android.room)
    alias(libs.plugins.roastcrumb.android.hilt)
}

android {
    namespace = "com.roastcrumb.core.database"
}

dependencies {
    implementation(projects.core.domain)
}



