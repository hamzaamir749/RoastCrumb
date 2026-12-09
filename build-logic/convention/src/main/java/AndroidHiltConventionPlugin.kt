
import androidx.room3.gradle.RoomExtension
import com.roastcrumb.convention.configureKotlinJvm
import com.roastcrumb.convention.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies


class AndroidHiltConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        target.run {
            pluginManager.run {
                apply("com.google.dagger.hilt.android")
                apply("com.google.devtools.ksp")
            }

            dependencies {
                "implementation"(libs.findLibrary("hilt-android").get())
                "implementation"(libs.findLibrary("hilt-navigation-compose").get())
                "ksp"(libs.findLibrary("hilt-compiler").get())
            }
        }
    }
}