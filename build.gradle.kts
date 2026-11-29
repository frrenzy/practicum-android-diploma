// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    id("convention.detekt")
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.parcelize) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.compose.compiler) apply false
}
