plugins {
  alias(libs.plugins.kotlinMultiplatform)
  alias(libs.plugins.androidKotlinMultiplatformLibrary)
  alias(libs.plugins.jetbrainsCompose)
  alias(libs.plugins.composeCompiler)
}

kotlin {
  jvmToolchain(21)

  android {
    namespace = "com.hostly.sample.designsystem"
    compileSdk {
      version = release(37) {
        minorApiLevel = 1
      }
    }
    minSdk = 26
  }

  jvm()
  iosArm64()
  iosSimulatorArm64()

  sourceSets {
    commonMain.dependencies {
      api(libs.compose.foundation)
      api(libs.compose.runtime)
      api(libs.compose.ui)
    }

    commonTest.dependencies {
      implementation(libs.kotlin.test)
    }

    jvmTest.dependencies {
      implementation(compose.desktop.currentOs)
      implementation(libs.compose.ui.test)
    }
  }
}

tasks.named<Test>("jvmTest") {
  // Run with -Precord to write new screenshot goldens instead of comparing.
  systemProperty("record", providers.gradleProperty("record").isPresent)
}
