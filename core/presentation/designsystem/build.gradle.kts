plugins {
    alias(libs.plugins.roastcrumb.android.library.compose)
}

android {
    namespace = "com.roastcrumb.core.presentation.designsystem"
}
dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    debugImplementation(libs.androidx.compose.ui.tooling)
    api(libs.androidx.compose.material3)

    implementation(libs.androidx.core.ktx)


}