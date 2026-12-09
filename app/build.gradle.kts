plugins {
    alias(libs.plugins.roastcrumb.android.application.compose)
    alias(libs.plugins.roastcrumb.android.hilt)

}


android {
    namespace = "com.roastcrumb"

    defaultConfig {
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }


}



dependencies {

    implementation(libs.bundles.coil)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.bundles.compose)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    implementation(libs.bundles.navigation)

    testImplementation(libs.junit)

    implementation(projects.core.data)
    implementation(projects.core.database)
    implementation(projects.core.domain)
    implementation(projects.core.presentation.designsystem)
    implementation(projects.core.presentation.ui)

    implementation(projects.features.auth.data)
    implementation(projects.features.auth.domain)
    implementation(projects.features.auth.presentation)

    implementation(projects.features.shop.data)
    implementation(projects.features.shop.domain)
    implementation(projects.features.shop.presentation)

}