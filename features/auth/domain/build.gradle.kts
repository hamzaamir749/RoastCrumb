plugins {
    alias(libs.plugins.roastcrumb.jvm.library)
}
dependencies {
    implementation(projects.core.domain)
    implementation(libs.kotlinx.coroutines.core)
}