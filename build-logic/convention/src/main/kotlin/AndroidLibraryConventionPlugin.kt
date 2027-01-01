import com.android.build.api.dsl.LibraryExtension
import dev.bonki.bonkigram.buildlogic.BonkiGramAndroid
import dev.bonki.bonkigram.buildlogic.configureKotlinAndroid
import dev.bonki.bonkigram.buildlogic.bonkigramNamespace
import dev.bonki.bonkigram.buildlogic.registerIconSourcesCheck
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure

class AndroidLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            apply(plugin = "com.android.library")
            apply(plugin = "bonkigram.android.lint")
            apply(plugin = "bonkigram.detekt")
            apply(plugin = "bonkigram.ktlint")

            extensions.configure<LibraryExtension> {
                configureKotlinAndroid(this)
                namespace = bonkigramNamespace
                testOptions.targetSdk = BonkiGramAndroid.TARGET_SDK
                lint.targetSdk = BonkiGramAndroid.TARGET_SDK
            }
            // Icons are Material Symbols at optical size 24, with one stroke weight (docs/DESIGN_SYSTEM.md §8).
            registerIconSourcesCheck()
        }
    }
}
